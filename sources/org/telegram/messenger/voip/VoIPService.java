package org.telegram.messenger.voip;

import android.app.Activity;
import android.app.KeyguardManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Icon;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.media.AudioAttributes;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaPlayer;
import android.media.MediaRouter;
import android.media.RingtoneManager;
import android.media.SoundPool;
import android.media.audiofx.AcousticEchoCanceler;
import android.media.audiofx.NoiseSuppressor;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.Vibrator;
import android.provider.Settings;
import android.telecom.CallAudioState;
import android.telecom.Connection;
import android.telecom.DisconnectCause;
import android.telecom.PhoneAccount;
import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import android.telephony.TelephonyManager;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.util.LruCache;
import android.view.KeyEvent;
import android.widget.RemoteViews;
import android.widget.Toast;
import j$.util.Map;
import j$.util.Objects;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.Instance;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.VoIPFeedbackActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class VoIPService extends Service implements SensorEventListener, AudioManager.OnAudioFocusChangeListener, ax7, VoIPServiceState {
    public static final String ACTION_HEADSET_PLUG = "android.intent.action.HEADSET_PLUG";
    public static final int AUDIO_ROUTE_BLUETOOTH = 2;
    public static final int AUDIO_ROUTE_EARPIECE = 0;
    public static final int AUDIO_ROUTE_SPEAKER = 1;
    public static final int CALL_MIN_LAYER = 65;
    public static final int CAPTURE_DEVICE_CAMERA = 0;
    public static final int CAPTURE_DEVICE_SCREEN = 1;
    public static final int DISCARD_REASON_CONVERT = 5;
    public static final int DISCARD_REASON_DISCONNECT = 2;
    public static final int DISCARD_REASON_HANGUP = 1;
    public static final int DISCARD_REASON_LINE_BUSY = 4;
    public static final int DISCARD_REASON_MISSED = 3;
    private static final int ID_INCOMING_CALL_NOTIFICATION = 202;
    public static final int ID_INCOMING_CALL_PRENOTIFICATION = 203;
    private static final int ID_ONGOING_CALL_NOTIFICATION = 201;
    private static final int MAX_PENDING_SIGNALING_DATA = 256;
    private static final int PROXIMITY_SCREEN_OFF_WAKE_LOCK = 32;
    public static final int QUALITY_FULL = 2;
    public static final int QUALITY_MEDIUM = 1;
    public static final int QUALITY_SMALL = 0;
    private static final long RTMP_STREAM_OUTPUT = Long.MIN_VALUE;
    public static final int STATE_BUSY = 17;
    public static final int STATE_CREATING = 6;
    public static final int STATE_ENDED = 11;
    public static final int STATE_ESTABLISHED = 3;
    public static final int STATE_EXCHANGING_KEYS = 12;
    public static final int STATE_FAILED = 4;
    public static final int STATE_HANGING_UP = 10;
    public static final int STATE_RECONNECTING = 5;
    public static final int STATE_REQUESTING = 14;
    public static final int STATE_RINGING = 16;
    public static final int STATE_WAITING = 13;
    public static final int STATE_WAITING_INCOMING = 15;
    public static final int STATE_WAIT_INIT = 1;
    public static final int STATE_WAIT_INIT_ACK = 2;
    public static NativeInstance.AudioLevelsCallback audioLevelsCallback;
    public static olc callIShouldHavePutIntoIntent;
    private static Runnable setModeRunnable;
    private static VoIPService sharedInstance;
    private byte[] a_or_b;
    private boolean audioConfigured;
    private AudioDeviceCallback audioDeviceCallback;
    private byte[] authKey;
    private boolean bluetoothScoActive;
    private boolean bluetoothScoConnecting;
    private boolean broadcastListenerRejoining;
    private y11 broadcastListenerSession;
    private BluetoothAdapter btAdapter;
    private int callDiscardReason;
    private int callReqId;
    private long callStartTime;
    private bxb chat;
    private int checkRequestId;
    private int classGuid;
    private AudioManager.OnCommunicationDeviceChangedListener communicationDeviceListener;
    public ConferenceCall conference;
    private Runnable connectingSoundRunnable;
    public long convertingFromCallWithUserId;
    private NativeInstance convertingVoip;
    private PowerManager.WakeLock cpuWakelock;
    private boolean createGroupCall;
    public String currentBluetoothDeviceName;
    public boolean currentGroupModeStreaming;
    private Runnable delayedStartOutgoingCall;
    private boolean didDeleteConnectionServiceContact;
    private boolean endCallAfterRequest;
    boolean fetchingBluetoothDeviceName;
    private boolean forceRating;
    private int foregroundId;
    private Notification foregroundNotification;
    private boolean foregroundStarted;
    private byte[] g_a;
    private byte[] g_a_hash;
    private boolean gotMediaProjection;
    public oe2 groupCall;
    private volatile CountDownLatch groupCallBottomSheetLatch;
    private g8c groupCallPeer;
    private boolean hasAudioFocus;
    public boolean hasFewPeers;
    private boolean instantAccept;
    private long[] inviteUsers;
    private HashSet<Long> inviteUsersToConference;
    private boolean inviteUsersToConferenceVideo;
    private boolean isBtHeadsetConnected;
    private volatile boolean isCallEnded;
    private boolean isHeadsetPlugged;
    private boolean isOutgoing;
    private boolean isPrivateScreencast;
    private boolean isProximityNear;
    public boolean isRtmpStream;
    private boolean isVideoAvailable;
    private y6c joinConference;
    private r3c joinConferenceCall;
    private String joinHash;
    private long keyFingerprint;
    private String lastError;
    private int lastForegroundType;
    private r3c lastGroupCallUpdate;
    private String lastLogFilePath;
    private NetworkInfo lastNetInfo;
    private SensorEvent lastSensorEvent;
    private long lastTypingTimeSend;
    private Boolean mHasEarpiece;
    private boolean micMute;
    public boolean micSwitching;
    private Boolean muteOnStart;
    private d0c myParams;
    private boolean needPlayEndSound;
    private boolean needRateCall;
    private boolean needSendDebugLog;
    private boolean needSwitchToBluetoothAfterScoActivates;
    private boolean notificationsDisabled;
    private Runnable onDestroyRunnable;
    private boolean playedConnectedSound;
    private boolean playingSound;
    private Instance.TrafficStats prevTrafficStats;
    public olc privateCall;
    private PowerManager.WakeLock proximityWakelock;
    private boolean reconnectScreenCapture;
    private MediaPlayer ringtonePlayer;
    private p1a rtmpStreamPlayer;
    private boolean rtmpStreamPlayerStarted;
    private boolean rtmpStreamRejoining;
    private q1a rtmpStreamVideoSinks;
    private int scheduleDate;
    private Runnable shortPollRunnable;
    private int signalBarCount;
    private NativeInstance signalingTarget;
    private long signalingTargetCallId;
    private SoundPool soundPool;
    private int spAllowTalkId;
    private int spBusyId;
    private int spConnectingId;
    private int spEndId;
    private int spFailedID;
    private int spPlayId;
    private int spRingbackID;
    private int spStartRecordId;
    private int spVoiceChatConnecting;
    private int spVoiceChatEndId;
    private int spVoiceChatStartId;
    private boolean speakerphoneStateToSet;
    private boolean startedRinging;
    private boolean switchingAccount;
    private boolean switchingCamera;
    private boolean switchingStream;
    private Runnable switchingStreamTimeoutRunnable;
    private CallConnection systemCallConnection;
    private Runnable timeoutRunnable;
    private boolean unmutedByHold;
    private Runnable updateNotificationRunnable;
    private k2d user;
    private Vibrator vibrator;
    public boolean videoCall;
    private boolean wasConnected;
    private boolean wasEstablished;
    public static final boolean USE_CONNECTION_SERVICE = isDeviceCompatibleWithConnectionServiceAPI();
    private static final Object sync = new Object();
    private int currentAccount = -1;
    private int currentState = 0;
    private boolean isFrontFaceCamera = true;
    private int previousAudioOutput = -1;
    private ArrayList<StateListener> stateListeners = new ArrayList<>();
    private int remoteVideoState = 0;
    private int[] mySource = new int[2];
    private NativeInstance[] tgVoip = new NativeInstance[2];
    private final Object signalingLock = new Object();
    private final ArrayList<nzc> pendingSignalingData = new ArrayList<>();
    private long[] captureDevice = new long[2];
    private int[] videoState = {0, 0};
    private int remoteAudioState = 1;
    private int audioRouteToSet = 2;
    public final SharedUIParams sharedUIParams = new SharedUIParams();
    private ArrayList<olc> pendingUpdates = new ArrayList<>();
    private Runnable afterSoundRunnable = new 1();
    private BluetoothProfile.ServiceListener serviceListener = new BluetoothProfile.ServiceListener() { // from class: org.telegram.messenger.voip.VoIPService.2
        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceConnected(int i, BluetoothProfile bluetoothProfile) {
            try {
                if (Build.VERSION.SDK_INT < 31) {
                    Iterator<BluetoothDevice> it = bluetoothProfile.getConnectedDevices().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        BluetoothDevice next = it.next();
                        if (bluetoothProfile.getConnectionState(next) == 2) {
                            VoIPService.this.currentBluetoothDeviceName = next.getName();
                            break;
                        }
                    }
                }
                BluetoothAdapter.getDefaultAdapter().closeProfileProxy(i, bluetoothProfile);
                VoIPService.this.fetchingBluetoothDeviceName = false;
            } catch (Throwable th) {
                ug4.g(th, true);
            }
        }

        @Override // android.bluetooth.BluetoothProfile.ServiceListener
        public void onServiceDisconnected(int i) {
        }
    };
    private BroadcastReceiver receiver = new BroadcastReceiver() { // from class: org.telegram.messenger.voip.VoIPService.3
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int i = 0;
            if (VoIPService.ACTION_HEADSET_PLUG.equals(intent.getAction())) {
                VoIPService.this.isHeadsetPlugged = intent.getIntExtra("state", 0) == 1;
                if (VoIPService.this.isHeadsetPlugged && VoIPService.this.proximityWakelock != null && VoIPService.this.proximityWakelock.isHeld()) {
                    VoIPService.this.proximityWakelock.release();
                }
                if (VoIPService.this.isHeadsetPlugged) {
                    VoipAudioManager voipAudioManager = VoipAudioManager.get();
                    if (voipAudioManager.isSpeakerphoneOn()) {
                        VoIPService.this.previousAudioOutput = 0;
                    } else {
                        boolean isBluetoothOn = voipAudioManager.isBluetoothOn();
                        VoIPService voIPService = VoIPService.this;
                        if (isBluetoothOn) {
                            voIPService.previousAudioOutput = 2;
                        } else {
                            voIPService.previousAudioOutput = 1;
                        }
                    }
                    VoIPService.this.setAudioOutput(1);
                } else if (VoIPService.this.previousAudioOutput >= 0) {
                    VoIPService voIPService2 = VoIPService.this;
                    voIPService2.setAudioOutput(voIPService2.previousAudioOutput);
                    VoIPService.this.previousAudioOutput = -1;
                }
                VoIPService.this.isProximityNear = false;
                VoIPService.this.updateOutputGainControlState();
                return;
            }
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                VoIPService.this.updateNetworkType();
                return;
            }
            if ("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED".equals(intent.getAction())) {
                if (z21.a) {
                    ug4.d("bt headset state = " + intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0));
                }
                VoIPService.this.updateBluetoothHeadsetState(intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0) == 2);
                return;
            }
            if (!"android.media.ACTION_SCO_AUDIO_STATE_UPDATED".equals(intent.getAction())) {
                if ("android.intent.action.PHONE_STATE".equals(intent.getAction())) {
                    if (TelephonyManager.EXTRA_STATE_OFFHOOK.equals(intent.getStringExtra("state"))) {
                        VoIPService.this.hangUp();
                        return;
                    }
                    return;
                }
                if (!"android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
                    if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                        while (i < VoIPService.this.stateListeners.size()) {
                            ((StateListener) VoIPService.this.stateListeners.get(i)).onScreenOnChange(true);
                            i++;
                        }
                        return;
                    } else {
                        if ("android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                            for (int i2 = 0; i2 < VoIPService.this.stateListeners.size(); i2++) {
                                ((StateListener) VoIPService.this.stateListeners.get(i2)).onScreenOnChange(false);
                            }
                            return;
                        }
                        return;
                    }
                }
                if (VoIPService.this.currentState != 15 || VoIPService.this.user == null) {
                    return;
                }
                int ringerMode = ((AudioManager) VoIPService.this.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).getRingerMode();
                VoIPService voIPService3 = VoIPService.this;
                if (ringerMode == 0) {
                    voIPService3.stopRinging();
                    return;
                } else {
                    if (voIPService3.ringtonePlayer == null) {
                        VoIPService voIPService4 = VoIPService.this;
                        voIPService4.startRingtoneAndVibration(voIPService4.user.id);
                        return;
                    }
                    return;
                }
            }
            int intExtra = intent.getIntExtra("android.media.extra.SCO_AUDIO_STATE", 0);
            if (z21.a) {
                ug4.d("Bluetooth SCO state updated: " + intExtra);
            }
            if (intExtra == 0 && VoIPService.this.isBtHeadsetConnected && (Build.VERSION.SDK_INT < 31 ? !(VoIPService.this.btAdapter.isEnabled() && gyh.d("android.permission.BLUETOOTH_CONNECT") && VoIPService.this.btAdapter.getProfileConnectionState(1) == 2) : VoipAudioManager.get().findBluetoothDevice() == null)) {
                VoIPService.this.updateBluetoothHeadsetState(false);
                return;
            }
            VoIPService.this.bluetoothScoConnecting = intExtra == 2;
            VoIPService.this.bluetoothScoActive = intExtra == 1;
            if (VoIPService.this.bluetoothScoActive) {
                VoIPService.this.fetchBluetoothDeviceName();
                if (VoIPService.this.needSwitchToBluetoothAfterScoActivates) {
                    VoIPService.this.needSwitchToBluetoothAfterScoActivates = false;
                    VoipAudioManager voipAudioManager2 = VoipAudioManager.get();
                    voipAudioManager2.setSpeakerphoneOn(false);
                    voipAudioManager2.setBluetoothOn(true);
                }
            }
            ArrayList arrayList = VoIPService.this.stateListeners;
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((StateListener) obj).onAudioSettingsChanged();
            }
        }
    };
    private final HashMap<String, u3c> waitingFrameParticipant = new HashMap<>();
    private final LruCache<String, ProxyVideoSink> proxyVideoSinkLruCache = new LruCache<String, ProxyVideoSink>(6) { // from class: org.telegram.messenger.voip.VoIPService.4
        @Override // android.util.LruCache
        public void entryRemoved(boolean z, String str, ProxyVideoSink proxyVideoSink, ProxyVideoSink proxyVideoSink2) {
            super.entryRemoved(z, (boolean) str, proxyVideoSink, proxyVideoSink2);
            VoIPService.this.removeIncomingVideoOutput(proxyVideoSink);
        }
    };
    private ProxyVideoSink[] localSink = new ProxyVideoSink[2];
    private ProxyVideoSink[] remoteSink = new ProxyVideoSink[2];
    private ProxyVideoSink[] currentBackgroundSink = new ProxyVideoSink[2];
    private String[] currentBackgroundEndpointId = new String[2];
    private HashMap<String, ProxyVideoSink> remoteSinks = new HashMap<>();
    private final HashMap<String, Integer> broadcastVideoCeilings = new HashMap<>();
    private final Runnable destroyConvertingRunnable = new zmf(this, 0);

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    class 1 implements Runnable {
        public 1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0() {
            VoIPService.this.soundPool.release();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$run$1(AudioManager audioManager) {
            synchronized (VoIPService.sync) {
                if (VoIPService.setModeRunnable == null) {
                    return;
                }
                VoIPService.setModeRunnable = null;
                try {
                    audioManager.setMode(0);
                } catch (SecurityException e) {
                    if (z21.a) {
                        ug4.e("Error setting audio more to normal", e);
                    }
                }
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            AudioManager audioManager = (AudioManager) VoIPService.this.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            audioManager.abandonAudioFocus(VoIPService.this);
            audioManager.unregisterMediaButtonEventReceiver(new ComponentName(VoIPService.this, (Class<?>) VoIPMediaButtonReceiver.class));
            if (VoIPService.this.audioDeviceCallback != null) {
                audioManager.unregisterAudioDeviceCallback(VoIPService.this.audioDeviceCallback);
            }
            if (VoIPService.this.communicationDeviceListener != null) {
                audioManager.removeOnCommunicationDeviceChangedListener(VoIPService.this.communicationDeviceListener);
                VoIPService.this.communicationDeviceListener = null;
            }
            byte b = 0;
            if (!VoIPService.USE_CONNECTION_SERVICE && VoIPService.sharedInstance == null) {
                if (VoIPService.this.isBtHeadsetConnected) {
                    voipAudioManager.stopBluetooth();
                    voipAudioManager.setBluetoothOn(false);
                    VoIPService.this.bluetoothScoActive = false;
                    VoIPService.this.bluetoothScoConnecting = false;
                }
                voipAudioManager.setSpeakerphoneOn(false);
            }
            Utilities.e.b(new e(this, b));
            js3 js3Var = Utilities.e;
            e eVar = new e(audioManager, (byte) 1);
            VoIPService.setModeRunnable = eVar;
            js3Var.b(eVar);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    class 10 implements Runnable {
        public 10() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$run$0() {
            if (VoIPService.this.spPlayId == 0) {
                VoIPService voIPService = VoIPService.this;
                voIPService.spPlayId = voIPService.soundPool.play(VoIPService.this.spConnectingId, 1.0f, 1.0f, 0, -1, 1.0f);
            }
            if (VoIPService.this.spPlayId == 0) {
                nm.i3(this, 100L);
            } else {
                VoIPService.this.connectingSoundRunnable = null;
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            if (VoIPService.sharedInstance == null) {
                return;
            }
            Utilities.e.b(new e(this, (byte) 2));
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    class 5 implements VideoSink {
        final /* synthetic */ String val$endpointId;
        final /* synthetic */ boolean val$screencast;

        public 5(String str, boolean z) {
            this.val$endpointId = str;
            this.val$screencast = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFrame$0(String str, VideoSink videoSink, boolean z) {
            u3c u3cVar = (u3c) VoIPService.this.waitingFrameParticipant.remove(str);
            ProxyVideoSink proxyVideoSink = (ProxyVideoSink) VoIPService.this.remoteSinks.get(str);
            if (proxyVideoSink != null && proxyVideoSink.target == videoSink && proxyVideoSink.hasExtras()) {
                proxyVideoSink.setTarget(null);
            } else if (proxyVideoSink != null && proxyVideoSink.target == videoSink) {
                VoIPService.this.proxyVideoSinkLruCache.put(str, proxyVideoSink);
                VoIPService.this.remoteSinks.remove(str);
                proxyVideoSink.setTarget(null);
            }
            if (u3cVar != null) {
                if (z) {
                    u3cVar.hasPresentationFrame = 2;
                } else {
                    u3cVar.hasCameraFrame = 2;
                }
            }
            oe2 oe2Var = VoIPService.this.groupCall;
            if (oe2Var != null) {
                oe2Var.D();
            }
        }

        @Override // org.webrtc.VideoSink
        public void onFrame(VideoFrame videoFrame) {
            if (videoFrame == null || videoFrame.getBuffer().getHeight() == 0 || videoFrame.getBuffer().getWidth() == 0) {
                return;
            }
            final String str = this.val$endpointId;
            final boolean z = this.val$screencast;
            nm.h3(new Runnable() { // from class: org.telegram.messenger.voip.f
                @Override // java.lang.Runnable
                public final void run() {
                    VoIPService.5.this.lambda$onFrame$0(str, this, z);
                }
            });
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    class 6 implements j1a {
        final /* synthetic */ oe2 val$call;

        public 6(oe2 oe2Var) {
            this.val$call = oe2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRejoinRequested$1(oe2 oe2Var) {
            VoIPService voIPService = VoIPService.this;
            if (voIPService.groupCall == oe2Var) {
                voIPService.rtmpStreamRejoining = true;
                VoIPService.this.createGroupInstance(0, false, true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStreamChannels$0(oe2 oe2Var, ArrayList arrayList) {
            if (VoIPService.this.groupCall != oe2Var || oe2Var.B || arrayList.isEmpty()) {
                return;
            }
            oe2Var.g(arrayList);
            oe2Var.B = true;
        }

        @Override // j1a
        public void onRejoinRequested() {
            final oe2 oe2Var = this.val$call;
            nm.h3(new Runnable() { // from class: org.telegram.messenger.voip.g
                @Override // java.lang.Runnable
                public final void run() {
                    VoIPService.6.this.lambda$onRejoinRequested$1(oe2Var);
                }
            });
        }

        @Override // j1a
        public void onStreamChannels(final ArrayList<z3c> arrayList) {
            final oe2 oe2Var = this.val$call;
            nm.h3(new Runnable() { // from class: org.telegram.messenger.voip.h
                @Override // java.lang.Runnable
                public final void run() {
                    VoIPService.6.this.lambda$onStreamChannels$0(oe2Var, arrayList);
                }
            });
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public class CallConnection extends Connection {
        public CallConnection() {
            setConnectionProperties(128);
            setAudioModeIsVoip(true);
        }

        @Override // android.telecom.Connection
        public void onAnswer() {
            VoIPService.this.acceptIncomingCallFromNotification();
        }

        @Override // android.telecom.Connection
        public void onCallAudioStateChanged(CallAudioState callAudioState) {
            if (z21.a) {
                ug4.b("ConnectionService call audio state changed: " + callAudioState);
            }
            ArrayList arrayList = VoIPService.this.stateListeners;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((StateListener) obj).onAudioSettingsChanged();
            }
        }

        @Override // android.telecom.Connection
        public void onCallEvent(String str, Bundle bundle) {
            super.onCallEvent(str, bundle);
            if (z21.a) {
                ug4.b("ConnectionService onCallEvent " + str);
            }
        }

        @Override // android.telecom.Connection
        public void onDisconnect() {
            if (z21.a) {
                ug4.b("ConnectionService onDisconnect");
            }
            setDisconnected(new DisconnectCause(2));
            destroy();
            VoIPService.this.systemCallConnection = null;
            VoIPService.this.hangUp();
        }

        @Override // android.telecom.Connection
        public void onReject() {
            VoIPService.this.needPlayEndSound = false;
            VoIPService.this.declineIncomingCall(1, null);
        }

        @Override // android.telecom.Connection
        public void onShowIncomingCallUi() {
            VoIPService.this.startRinging();
        }

        @Override // android.telecom.Connection
        public void onSilence() {
            if (z21.a) {
                ug4.b("onSlience");
            }
            VoIPService.this.stopRinging();
        }

        @Override // android.telecom.Connection
        public void onStateChanged(int i) {
            super.onStateChanged(i);
            if (z21.a) {
                ug4.b("ConnectionService onStateChanged " + Connection.stateToString(i));
            }
            if (i == 4) {
                jx2.r(VoIPService.this.currentAccount).h();
                VoIPService.this.didDeleteConnectionServiceContact = true;
            }
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class ProxyVideoSink implements VideoSink {
        private VideoSink background;
        private final ArrayList<VideoSink> extras = new ArrayList<>(1);
        private long nativeInstance;
        private VideoSink target;

        private static void setParentSink(VideoSink videoSink, VideoSink videoSink2) {
            if (videoSink instanceof ble) {
                ((ble) videoSink).setParentSink(videoSink2);
            }
        }

        public synchronized void addExtra(VideoSink videoSink) {
            if (!this.extras.contains(videoSink)) {
                this.extras.add(videoSink);
            }
        }

        public synchronized boolean hasExtras() {
            return !this.extras.isEmpty();
        }

        public synchronized boolean isUnused() {
            boolean z;
            if (this.target == null && this.background == null) {
                z = this.extras.isEmpty();
            }
            return z;
        }

        @Override // org.webrtc.VideoSink
        public synchronized void onFrame(VideoFrame videoFrame) {
            VideoSink videoSink = this.target;
            if (videoSink != null) {
                videoSink.onFrame(videoFrame);
            }
            VideoSink videoSink2 = this.background;
            if (videoSink2 != null) {
                videoSink2.onFrame(videoFrame);
            }
            for (int i = 0; i < this.extras.size(); i++) {
                this.extras.get(i).onFrame(videoFrame);
            }
        }

        public synchronized void removeBackground(VideoSink videoSink) {
            if (this.background == videoSink) {
                this.background = null;
            }
        }

        public synchronized void removeExtra(VideoSink videoSink) {
            this.extras.remove(videoSink);
        }

        public synchronized void removeTarget(VideoSink videoSink) {
            if (this.target == videoSink) {
                this.target = null;
            }
        }

        public synchronized void setBackground(VideoSink videoSink) {
            VideoSink videoSink2 = this.background;
            if (videoSink2 != null) {
                setParentSink(videoSink2, null);
            }
            this.background = videoSink;
            if (videoSink != null) {
                setParentSink(videoSink, this);
            }
        }

        public synchronized void setTarget(VideoSink videoSink) {
            VideoSink videoSink2 = this.target;
            if (videoSink2 != videoSink) {
                if (videoSink2 != null) {
                    setParentSink(videoSink2, null);
                }
                this.target = videoSink;
                if (videoSink != null) {
                    setParentSink(videoSink, this);
                }
            }
        }

        public synchronized void swap() {
            VideoSink videoSink;
            if (this.target != null && (videoSink = this.background) != null) {
                this.target = videoSink;
                this.background = null;
            }
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class RequestedParticipant {
        public int audioSsrc;
        public u3c participant;
        public long userId;

        public RequestedParticipant(u3c u3cVar, int i) {
            this.participant = u3cVar;
            this.audioSsrc = i;
            this.userId = u3cVar == null ? 0L : gj3.n(u3cVar.peer);
        }
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public static class SharedUIParams {
        public boolean cameraAlertWasShowed;
        public boolean tapToVideoTooltipWasShowed;
        public boolean wasVideoCall;
    }

    /* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
    public interface StateListener {
        void onAudioSettingsChanged();

        void onCameraFirstFrameAvailable();

        void onCameraSwitch(boolean z);

        void onMediaStateUpdated(int i, int i2);

        void onScreenOnChange(boolean z);

        void onSignalBarsCountChanged(int i);

        void onStateChanged(int i);

        void onVideoAvailableChange(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void acceptIncomingCallFromNotification() {
        showNotification();
        if (checkSelfPermission("android.permission.RECORD_AUDIO") != 0 || (this.privateCall.video && checkSelfPermission("android.permission.CAMERA") != 0)) {
            try {
                PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) VoIPPermissionActivity.class).addFlags(TLObject.FLAG_28), 1107296256).send();
                return;
            } catch (Exception e) {
                if (z21.a) {
                    ug4.e("Error starting permission activity", e);
                    return;
                }
                return;
            }
        }
        acceptIncomingCall();
        try {
            PendingIntent.getActivity(this, 0, new Intent(this, getUIActivityClass()).setAction("voip"), 33554432).send();
        } catch (Exception e2) {
            if (z21.a) {
                ug4.e("Error starting incall activity", e2);
            }
        }
    }

    private void acknowledgeCall(boolean z) {
        olc olcVar = this.privateCall;
        if (olcVar == null) {
            if (z21.a) {
                ug4.l("Call is null, wtf");
            }
            stopSelf();
            return;
        }
        if (olcVar instanceof ylc) {
            if (z21.a) {
                ug4.l("Call " + this.privateCall.id + " was discarded before the service started, stopping");
            }
            stopSelf();
            return;
        }
        if (n6i.b() && !n6i.a() && ((KeyguardManager) getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            if (z21.a) {
                ug4.d("MIUI: no permission to show when locked but the screen is locked. ¯\\_(ツ)_/¯");
            }
            stopSelf();
            return;
        }
        ibe ibeVar = new ibe();
        u8c u8cVar = new u8c();
        ibeVar.peer = u8cVar;
        olc olcVar2 = this.privateCall;
        u8cVar.id = olcVar2.id;
        u8cVar.access_hash = olcVar2.access_hash;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(ibeVar, new la1(this, z, (byte) 12), 65536);
    }

    private PhoneAccountHandle addAccountToTelecomManager() {
        TelecomManager telecomManager = (TelecomManager) getSystemService("telecom");
        k2d f = t9f.h(this.currentAccount).f();
        PhoneAccountHandle phoneAccountHandle = new PhoneAccountHandle(new ComponentName(this, (Class<?>) TelegramConnectionService.class), String.valueOf(f.id));
        telecomManager.registerPhoneAccount(new PhoneAccount.Builder(phoneAccountHandle, jx2.m(0, f.first_name, f.last_name)).setCapabilities(2048).setIcon(Icon.createWithResource(this, R.drawable.ic_launcher_dr)).setHighlightColor(-13851168).addSupportedUriScheme("sip").build());
        return phoneAccountHandle;
    }

    private long addIncomingVideoOutput(String str, v3c v3cVar, ProxyVideoSink proxyVideoSink, long j) {
        if ("unified".equals(str) && isRtmpStreamCall() && getRtmpStreamPlayer() != null) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.rtmpStreamVideoSinks.a;
            if (proxyVideoSink == null || copyOnWriteArrayList.contains(proxyVideoSink)) {
                return RTMP_STREAM_OUTPUT;
            }
            copyOnWriteArrayList.add(proxyVideoSink);
            return RTMP_STREAM_OUTPUT;
        }
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance == null) {
            return 0L;
        }
        long addIncomingVideoOutput = nativeInstance.addIncomingVideoOutput(1, str, createSsrcGroups(v3cVar), proxyVideoSink, j);
        nm.h3(new emf(this, (byte) 17));
        return addIncomingVideoOutput;
    }

    private void attachSignalingTarget(NativeInstance nativeInstance, long j) {
        synchronized (this.signalingLock) {
            this.signalingTarget = nativeInstance;
            this.signalingTargetCallId = j;
            int size = this.pendingSignalingData.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                nzc nzcVar = this.pendingSignalingData.get(i2);
                if (nzcVar.phone_call_id == j) {
                    nativeInstance.onSignalingDataReceive(nzcVar.data);
                    i++;
                }
            }
            if (z21.a && !this.pendingSignalingData.isEmpty()) {
                ug4.b("delivered " + i + " of " + this.pendingSignalingData.size() + " signaling packets received before the call instance existed");
            }
            this.pendingSignalingData.clear();
        }
    }

    private void broadcastUnknownParticipants(long j, int[] iArr) {
        if (this.groupCall == null || this.tgVoip[0] == null) {
            return;
        }
        long selfId = getSelfId();
        int length = iArr.length;
        ArrayList arrayList = null;
        for (int i = 0; i < length; i++) {
            u3c u3cVar = (u3c) this.groupCall.p.get(iArr[i]);
            if (u3cVar == null && (u3cVar = (u3c) this.groupCall.q.get(iArr[i])) == null) {
                u3cVar = (u3c) this.groupCall.r.get(iArr[i]);
            }
            if (u3cVar != null && dc7.G1(u3cVar.peer) != selfId && u3cVar.source != 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(new RequestedParticipant(u3cVar, iArr[i]));
            }
        }
        if (arrayList != null) {
            this.tgVoip[0].onMediaDescriptionAvailable(j, (RequestedParticipant[]) arrayList.toArray(new RequestedParticipant[0]));
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                RequestedParticipant requestedParticipant = (RequestedParticipant) arrayList.get(i2);
                boolean z = requestedParticipant.participant.muted_by_you;
                NativeInstance[] nativeInstanceArr = this.tgVoip;
                if (z) {
                    nativeInstanceArr[0].setVolume(requestedParticipant.audioSsrc, 0.0d);
                } else {
                    nativeInstanceArr[0].setVolume(requestedParticipant.audioSsrc, qe2.H(r0) / 10000.0d);
                }
            }
        }
    }

    private void callEnded() {
        if (z21.a) {
            ug4.b("Call " + getCallID() + " ended");
        }
        this.isCallEnded = true;
        if (this.groupCall != null && (!this.playedConnectedSound || this.onDestroyRunnable != null)) {
            this.needPlayEndSound = false;
        }
        nm.h3(new emf(this, (byte) 10));
        Utilities.e.b(new emf(this, (byte) 11));
        Runnable runnable = this.connectingSoundRunnable;
        if (runnable != null) {
            nm.r(runnable);
            this.connectingSoundRunnable = null;
        }
        int i = 700;
        if (this.needPlayEndSound) {
            this.playingSound = true;
            if (this.groupCall == null) {
                Utilities.e.b(new emf(this, (byte) 12));
            } else {
                Utilities.e.c(new emf(this, (byte) 14), 100L);
                i = 500;
            }
            nm.i3(this.afterSoundRunnable, i);
        }
        Runnable runnable2 = this.timeoutRunnable;
        if (runnable2 != null) {
            nm.r(runnable2);
            this.timeoutRunnable = null;
        }
        endConnectionServiceCall(this.needPlayEndSound ? i : 0L);
        stopSelf();
    }

    private void callFailed(String str) {
        CallConnection callConnection;
        if (this.privateCall != null) {
            if (z21.a) {
                ug4.b("Discarding failed call");
            }
            qae qaeVar = new qae();
            u8c u8cVar = new u8c();
            qaeVar.peer = u8cVar;
            olc olcVar = this.privateCall;
            u8cVar.access_hash = olcVar.access_hash;
            u8cVar.id = olcVar.id;
            qaeVar.duration = (int) (getCallDuration() / 1000);
            byte b = 0;
            NativeInstance nativeInstance = this.tgVoip[0];
            qaeVar.connection_id = nativeInstance != null ? nativeInstance.getPreferredRelayId() : 0L;
            qaeVar.reason = new rlc(b);
            ug4.d("discardCall " + qaeVar.reason);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(qaeVar, new bg1((byte) 15));
        }
        try {
            throw new Exception("Call " + getCallID() + " failed with error: " + str);
        } catch (Exception e) {
            ug4.g(e, true);
            this.lastError = str;
            nm.h3(new emf(this, (byte) 7));
            if (TextUtils.equals(str, Instance.ERROR_LOCALIZED) && this.soundPool != null) {
                this.playingSound = true;
                Utilities.e.b(new emf(this, (byte) 8));
                nm.i3(this.afterSoundRunnable, 1000L);
            }
            if (USE_CONNECTION_SERVICE && (callConnection = this.systemCallConnection) != null) {
                callConnection.setDisconnected(new DisconnectCause(1));
                this.systemCallConnection.destroy();
                this.systemCallConnection = null;
            }
            stopSelf();
        }
    }

    private void cancelGroupCheckShortPoll() {
        int[] iArr = this.mySource;
        if (iArr[1] == 0 && iArr[0] == 0) {
            if (this.checkRequestId != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.checkRequestId, false);
                this.checkRequestId = 0;
            }
            Runnable runnable = this.shortPollRunnable;
            if (runnable != null) {
                nm.r(runnable);
                this.shortPollRunnable = null;
            }
        }
    }

    private void checkIsNear(boolean z) {
        if (z != this.isProximityNear) {
            if (z21.a) {
                ug4.b("proximity " + z);
            }
            this.isProximityNear = z;
            try {
                PowerManager.WakeLock wakeLock = this.proximityWakelock;
                if (z) {
                    wakeLock.acquire();
                } else {
                    wakeLock.release(1);
                }
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkUpdateBluetoothHeadset() {
        BluetoothAdapter bluetoothAdapter;
        boolean z;
        if (USE_CONNECTION_SERVICE || (bluetoothAdapter = this.btAdapter) == null || !bluetoothAdapter.isEnabled()) {
            return;
        }
        try {
            MediaRouter mediaRouter = (MediaRouter) getSystemService("media_router");
            AudioManager audioManager = (AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            int i = Build.VERSION.SDK_INT;
            int i2 = 0;
            if (i >= 31) {
                AudioDeviceInfo findBluetoothDevice = VoipAudioManager.get().findBluetoothDevice();
                if (findBluetoothDevice != null) {
                    this.currentBluetoothDeviceName = findBluetoothDevice.getProductName().toString();
                    z = true;
                } else {
                    z = false;
                }
                updateBluetoothHeadsetState(z);
                ArrayList<StateListener> arrayList = this.stateListeners;
                int size = arrayList.size();
                while (i2 < size) {
                    StateListener stateListener = arrayList.get(i2);
                    i2++;
                    stateListener.onAudioSettingsChanged();
                }
                return;
            }
            if (i < 24) {
                updateBluetoothHeadsetState(this.btAdapter.getProfileConnectionState(1) == 2);
                ArrayList<StateListener> arrayList2 = this.stateListeners;
                int size2 = arrayList2.size();
                while (i2 < size2) {
                    StateListener stateListener2 = arrayList2.get(i2);
                    i2++;
                    stateListener2.onAudioSettingsChanged();
                }
                return;
            }
            MediaRouter.RouteInfo selectedRoute = mediaRouter.getSelectedRoute(1);
            if (!gyh.d("android.permission.BLUETOOTH_CONNECT") || selectedRoute.getDeviceType() != 3) {
                updateBluetoothHeadsetState(audioManager.isBluetoothA2dpOn());
                return;
            }
            updateBluetoothHeadsetState(this.btAdapter.getProfileConnectionState(1) == 2);
            ArrayList<StateListener> arrayList3 = this.stateListeners;
            int size3 = arrayList3.size();
            while (i2 < size3) {
                StateListener stateListener3 = arrayList3.get(i2);
                i2++;
                stateListener3.onAudioSettingsChanged();
            }
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    public static int compareLibraryVersions(String str, String str2) {
        String[] split = str == null ? new String[0] : str.split("\\.");
        String[] split2 = str2 == null ? new String[0] : str2.split("\\.");
        int max = Math.max(split.length, split2.length);
        int i = 0;
        while (i < max) {
            int intValue = i < split.length ? Utilities.A(split[i]).intValue() : 0;
            int intValue2 = i < split2.length ? Utilities.A(split2[i]).intValue() : 0;
            if (intValue != intValue2) {
                return Integer.compare(intValue, intValue2);
            }
            i++;
        }
        return 0;
    }

    private void configureDeviceForCall() {
        if (z21.a) {
            h50.q(this.audioRouteToSet, new StringBuilder("configureDeviceForCall, route to set = "));
        }
        byte b = 1;
        CallAudioDevice.setPlayoutUsage(hasRtmpStream() ? 1 : 2);
        this.needPlayEndSound = true;
        AudioManager audioManager = (AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        if (!USE_CONNECTION_SERVICE) {
            Utilities.e.b(new ymf(this, audioManager, b));
        }
        SensorManager sensorManager = (SensorManager) getSystemService("sensor");
        Sensor defaultSensor = sensorManager.getDefaultSensor(8);
        if (defaultSensor != null) {
            try {
                this.proximityWakelock = ((PowerManager) getSystemService("power")).newWakeLock(32, "telegram-voip-prx");
                sensorManager.registerListener(this, defaultSensor, 3);
            } catch (Exception e) {
                if (z21.a) {
                    ug4.e("Error initializing proximity sensor", e);
                }
            }
        }
    }

    private int convertDataSavingMode(int i) {
        return i != 3 ? i : org.telegram.messenger.a.s() ? 1 : 0;
    }

    public static String convertStreamToString(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                bufferedReader.close();
                return sb.toString();
            }
            sb.append(readLine);
            sb.append("\n");
        }
    }

    private void createFirstGroupInstance() {
        if (isRtmpStreamCall()) {
            createGroupInstance(0, false, true);
        } else {
            OpusDred.whenReadyForGroupCall(this.currentAccount, new emf(this, (byte) 24));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createGroupInstance(int i, boolean z, boolean z2) {
        boolean z3;
        String valueOf;
        r3c r3cVar;
        if (z) {
            this.mySource[i] = 0;
            if (i == 0) {
                this.switchingAccount = z;
            }
        }
        cancelGroupCheckShortPoll();
        if (i == 0) {
            this.wasConnected = false;
            if (this.tgVoip[i] == null && isRtmpStreamCall()) {
                int nextInt = (Utilities.b.nextInt() & ConnectionsManager.DEFAULT_DATACENTER_ID) | 1;
                startGroupCall(nextInt, sh4.p(nextInt, "{\"fingerprints\": [], \"ufrag\": \"\", \"pwd\": \"\", \"ssrc\": ", ", \"ssrc-groups\": []}"), true);
                return;
            }
        } else if (!this.wasConnected) {
            this.reconnectScreenCapture = true;
            return;
        }
        if (this.tgVoip[i] == null) {
            oe2 oe2Var = this.groupCall;
            if (oe2Var != null) {
                valueOf = String.valueOf(oe2Var.b.id);
            } else {
                y6c y6cVar = this.joinConference;
                valueOf = y6cVar instanceof b7c ? y6cVar.slug : y6cVar instanceof z6c ? String.valueOf(y6cVar.id) : "0";
            }
            boolean[] zArr = {z2};
            boolean z4 = z21.a;
            String d = ulf.d("voip_" + i + "_" + valueOf);
            NativeInstance[] nativeInstanceArr = this.tgVoip;
            long j = this.captureDevice[i];
            boolean z5 = i == 1;
            boolean z6 = i == 0 && apa.E0;
            tg tgVar = new tg((Object) this, i, (Object) zArr, (byte) 21);
            xmf xmfVar = new xmf(this, i);
            xmf xmfVar2 = new xmf(this, i);
            boolean z7 = this.conference != null;
            oe2 oe2Var2 = this.groupCall;
            nativeInstanceArr[i] = NativeInstance.makeGroup(d, j, z5, z6, tgVar, xmfVar, xmfVar2, z7, (oe2Var2 == null || (r3cVar = oe2Var2.b) == null || !r3cVar.rtmp_stream) ? CallAudioDevice.getMode(this.currentAccount) : CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.currentAccount), i == 1 ? OpusDred.GroupSettings.NONE : OpusDred.forGroupCall(this.currentAccount));
            this.tgVoip[i].setOnStateUpdatedListener(new xmf(this, i));
            if (i == 0) {
                this.tgVoip[i].setBroadcastStateCallback(new omf(this));
            }
            z3 = true;
        } else {
            z3 = false;
        }
        this.tgVoip[i].resetGroupInstance(!z3, false);
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall != null && conferenceCall.getCallId() != -1) {
            this.tgVoip[i].setConferenceCallId(this.conference.getCallId());
        }
        if (i == 0) {
            dispatchStateChanged(1);
        }
    }

    private NativeInstance.SsrcGroup[] createSsrcGroups(v3c v3cVar) {
        if (v3cVar.source_groups.isEmpty()) {
            return null;
        }
        int size = v3cVar.source_groups.size();
        NativeInstance.SsrcGroup[] ssrcGroupArr = new NativeInstance.SsrcGroup[size];
        for (int i = 0; i < size; i++) {
            ssrcGroupArr[i] = new NativeInstance.SsrcGroup();
            w3c w3cVar = v3cVar.source_groups.get(i);
            NativeInstance.SsrcGroup ssrcGroup = ssrcGroupArr[i];
            ssrcGroup.semantics = w3cVar.semantics;
            ssrcGroup.ssrcs = new int[w3cVar.sources.size()];
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    iArr[i2] = w3cVar.sources.get(i2).intValue();
                    i2++;
                }
            }
        }
        return ssrcGroupArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void destroyConverting() {
        nm.r(this.destroyConvertingRunnable);
        if (this.convertingVoip != null) {
            ug4.e("destroyConverting!!", new Exception());
            this.callStartTime = 0L;
            ubb c = ubb.c(this.currentAccount);
            int statsNetworkType = getStatsNetworkType();
            int callDuration = ((int) (getCallDuration() / 1000)) % 5;
            int[] iArr = c.n;
            iArr[statsNetworkType] = iArr[statsNetworkType] + callDuration;
            c.m();
            onTgVoipPreStop();
            Instance.FinalState stop = this.convertingVoip.stop();
            updateTrafficStats(this.convertingVoip, stop.trafficStats);
            onTgVoipStop(stop);
            Instance.destroyInstance();
            this.convertingVoip = null;
            for (int i = 0; i < this.stateListeners.size(); i++) {
                this.stateListeners.get(i).onStateChanged(getCallState());
            }
            NativeInstance nativeInstance = this.tgVoip[0];
            if (nativeInstance != null) {
                nativeInstance.setMuteMicrophone(this.micMute);
            }
        }
    }

    private void detachSignalingTarget() {
        synchronized (this.signalingLock) {
            this.signalingTarget = null;
            this.signalingTargetCallId = 0L;
            this.pendingSignalingData.clear();
        }
    }

    private void dispatchStateChanged(int i) {
        CallConnection callConnection;
        if (z21.a) {
            ug4.b("== Call " + getCallID() + " state changed to " + i + " ==");
        }
        this.currentState = i;
        if (i == 3) {
            destroyConverting();
        }
        if (USE_CONNECTION_SERVICE && i == 3 && (callConnection = this.systemCallConnection) != null) {
            callConnection.setActive();
        }
        for (int i2 = 0; i2 < this.stateListeners.size(); i2++) {
            this.stateListeners.get(i2).onStateChanged(i);
        }
    }

    private void endConnectionServiceCall(long j) {
        if (USE_CONNECTION_SERVICE) {
            emf emfVar = new emf(this, (byte) 0);
            if (j > 0) {
                nm.i3(emfVar, j);
            } else {
                emfVar.run();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fetchBluetoothDeviceName() {
        if (this.fetchingBluetoothDeviceName) {
            return;
        }
        try {
            this.currentBluetoothDeviceName = null;
            this.fetchingBluetoothDeviceName = true;
            BluetoothAdapter.getDefaultAdapter().getProfileProxy(this, this.serviceListener, 1);
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    private NetworkInfo getActiveNetworkInfo() {
        return ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
    }

    private static int getCurrentForegroundType(ContextWrapper contextWrapper, boolean z) {
        if (Build.VERSION.SDK_INT < 29) {
            return ex7.C3;
        }
        int i = contextWrapper.checkSelfPermission("android.permission.CAMERA") == 0 ? 64 : 0;
        if (contextWrapper.checkSelfPermission("android.permission.RECORD_AUDIO") == 0) {
            i |= 128;
        }
        if (z) {
            i |= 32;
        }
        return i | 2;
    }

    private String[] getEmoji() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.authKey);
            byteArrayOutputStream.write(this.g_a);
        } catch (IOException unused) {
        }
        return EncryptionKeyEmojifier.emojifyForCall(Utilities.o(byteArrayOutputStream.size(), byteArrayOutputStream.toByteArray(), 0));
    }

    private int getNetworkType() {
        NetworkInfo activeNetworkInfo = getActiveNetworkInfo();
        this.lastNetInfo = activeNetworkInfo;
        if (activeNetworkInfo == null) {
            return 0;
        }
        int type = activeNetworkInfo.getType();
        if (type != 0) {
            if (type != 1) {
                return type == 9 ? 7 : 0;
            }
            return 6;
        }
        switch (activeNetworkInfo.getSubtype()) {
            case 1:
                return 1;
            case 2:
            case 7:
                return 2;
            case 3:
            case 5:
                return 3;
            case 4:
            case 11:
            case 14:
            default:
                return 11;
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 15:
                return 4;
            case 13:
                return 5;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bitmap getRoundAvatarBitmap(Context context, int i, TLObject tLObject) {
        TLRPC.ChatPhoto chatPhoto;
        Bitmap bitmap = null;
        try {
        } catch (Throwable th) {
            ug4.g(th, true);
        }
        if (!(tLObject instanceof k2d)) {
            bxb bxbVar = (bxb) tLObject;
            if (bxbVar != null && (chatPhoto = bxbVar.photo) != null && chatPhoto.photo_small != null) {
                BitmapDrawable y = zt5.z().y(bxbVar.photo.photo_small);
                if (y != null) {
                    bitmap = y.getBitmap().copy(Bitmap.Config.ARGB_8888, true);
                } else {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inMutable = true;
                        pg4.I(i);
                        bitmap = BitmapFactory.decodeFile(pg4.M(bxbVar.photo.photo_small, null, true, true).toString(), options);
                    } catch (Throwable th2) {
                        ug4.g(th2, true);
                    }
                }
            }
            if (bitmap == null) {
            }
            Canvas canvas = new Canvas(bitmap);
            Path path = new Path();
            path.addCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, Path.Direction.CW);
            path.toggleInverseFillType();
            Paint paint = new Paint(1);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
            canvas.drawPath(path, paint);
            return bitmap;
        }
        k2d k2dVar = (k2d) tLObject;
        TLRPC.UserProfilePhoto userProfilePhoto = k2dVar.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            BitmapDrawable y2 = zt5.z().y(k2dVar.photo.photo_small);
            if (y2 != null) {
                bitmap = y2.getBitmap().copy(Bitmap.Config.ARGB_8888, true);
            } else {
                try {
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inMutable = true;
                    pg4.I(i);
                    bitmap = BitmapFactory.decodeFile(pg4.M(k2dVar.photo.photo_small, null, true, true).toString(), options2);
                } catch (Throwable th3) {
                    ug4.g(th3, true);
                }
            }
        }
        if (bitmap == null) {
            yle.Q(context);
            sd0 sd0Var = tLObject instanceof k2d ? new sd0(0, (k2d) tLObject) : new sd0((bxb) tLObject);
            bitmap = Bitmap.createBitmap(nm.M(42.0f), nm.M(42.0f), Bitmap.Config.ARGB_8888);
            sd0Var.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
            sd0Var.draw(new Canvas(bitmap));
        }
        Canvas canvas2 = new Canvas(bitmap);
        Path path2 = new Path();
        path2.addCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, Path.Direction.CW);
        path2.toggleInverseFillType();
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas2.drawPath(path2, paint2);
        return bitmap;
        ug4.g(th, true);
        if (bitmap == null) {
        }
        Canvas canvas22 = new Canvas(bitmap);
        Path path22 = new Path();
        path22.addCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, Path.Direction.CW);
        path22.toggleInverseFillType();
        Paint paint22 = new Paint(1);
        paint22.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas22.drawPath(path22, paint22);
        return bitmap;
    }

    private p1a getRtmpStreamPlayer() {
        if (this.rtmpStreamPlayer == null && isRtmpStreamCall()) {
            oe2 oe2Var = this.groupCall;
            p1a p1aVar = new p1a(this.currentAccount, oe2Var.h(oe2Var.a), getStreamDatacenterId(), new 6(oe2Var));
            this.rtmpStreamPlayer = p1aVar;
            p1aVar.k(org.telegram.messenger.a.o());
            q1a q1aVar = new q1a();
            this.rtmpStreamVideoSinks = q1aVar;
            this.rtmpStreamPlayer.l(q1aVar, null);
        }
        return this.rtmpStreamPlayer;
    }

    public static VoIPService getSharedInstance() {
        return sharedInstance;
    }

    public static VoIPServiceState getSharedState() {
        VoIPService voIPService = sharedInstance;
        if (voIPService != null) {
            return voIPService;
        }
        VoIPGroupNotification.State state = VoIPGroupNotification.currentState;
        if (state != null) {
            return state;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return VoIPPreNotificationService.getState();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getStatsNetworkType() {
        NetworkInfo networkInfo = this.lastNetInfo;
        if (networkInfo == null || networkInfo.getType() != 0) {
            return 1;
        }
        return this.lastNetInfo.isRoaming() ? 2 : 0;
    }

    private int getStreamDatacenterId() {
        r3c r3cVar;
        int i;
        oe2 oe2Var = this.groupCall;
        return (oe2Var == null || (r3cVar = oe2Var.b) == null || (r3cVar.flags & 16) == 0 || (i = r3cVar.stream_dc_id) == 0) ? ConnectionsManager.DEFAULT_DATACENTER_ID : i;
    }

    public static String getStringFromFile(String str) {
        FileInputStream fileInputStream = new FileInputStream(new File(str));
        String convertStreamToString = convertStreamToString(fileInputStream);
        fileInputStream.close();
        return convertStreamToString;
    }

    private Class<? extends Activity> getUIActivityClass() {
        return LaunchActivity.class;
    }

    public static boolean hasRtmpStream() {
        return (getSharedInstance() == null || getSharedInstance().groupCall == null || !getSharedInstance().groupCall.b.rtmp_stream) ? false : true;
    }

    private void initializeAccountRelatedThings() {
        updateServerConfig();
        ex7.f(this.currentAccount).a(this, ex7.J2);
        ConnectionsManager.getInstance(this.currentAccount).setAppPaused(false, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0357  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void initiateActualEncryptedCall() {
        SharedPreferences sharedPreferences;
        HashSet hashSet;
        int i;
        boolean z;
        boolean z2;
        Runnable runnable = this.timeoutRunnable;
        if (runnable != null) {
            nm.r(runnable);
            this.timeoutRunnable = null;
        }
        try {
            if (z21.a) {
                ug4.b("InitCall: keyID=" + this.keyFingerprint);
            }
            sharedPreferences = mk7.w1(this.currentAccount).c4;
            Set<String> stringSet = sharedPreferences.getStringSet("calls_access_hashes", null);
            hashSet = stringSet != null ? new HashSet(stringSet) : new HashSet();
            hashSet.add(this.privateCall.id + " " + this.privateCall.access_hash + " " + System.currentTimeMillis());
        } catch (Exception e) {
            if (z21.a) {
            }
            callFailed();
            return;
        }
        while (true) {
            i = 2;
            if (hashSet.size() <= 20) {
                break;
            }
            Iterator it = hashSet.iterator();
            long j = Long.MAX_VALUE;
            String str = null;
            while (it.hasNext()) {
                String str2 = (String) it.next();
                String[] split = str2.split(" ");
                if (split.length < 2) {
                    it.remove();
                } else {
                    try {
                        long parseLong = Long.parseLong(split[2]);
                        if (parseLong < j) {
                            str = str2;
                            j = parseLong;
                        }
                    } catch (Exception unused) {
                        it.remove();
                    }
                }
            }
            if (str != null) {
                hashSet.remove(str);
            }
            if (z21.a) {
                ug4.e("error starting call", e);
            }
            callFailed();
            return;
        }
        sharedPreferences.edit().putStringSet("calls_access_hashes", hashSet).apply();
        int i2 = 0;
        try {
            z = AcousticEchoCanceler.isAvailable();
        } catch (Exception unused2) {
            z = false;
        }
        try {
            z2 = NoiseSuppressor.isAvailable();
        } catch (Exception unused3) {
            z2 = false;
        }
        SharedPreferences g1 = mk7.g1();
        mk7 w1 = mk7.w1(this.currentAccount);
        double d = w1.g3 / 1000.0d;
        double d2 = w1.h3 / 1000.0d;
        int convertDataSavingMode = convertDataSavingMode(g1.getInt("VoipDataSaving", ulf.c()));
        Instance.ServerConfig globalServerConfig = Instance.getGlobalServerConfig();
        boolean z3 = (z && globalServerConfig.useSystemAec) ? false : true;
        boolean z4 = (z2 && globalServerConfig.useSystemNs) ? false : true;
        boolean z5 = z21.a;
        String d3 = ulf.d("voip" + this.privateCall.id);
        String e2 = ulf.e("" + this.privateCall.id);
        olc olcVar = this.privateCall;
        boolean z6 = olcVar.p2p_allowed;
        boolean z7 = globalServerConfig.enableStunMarking;
        int i3 = olcVar.protocol.max_layer;
        d0c d0cVar = olcVar.custom_parameters;
        Instance.Config config = new Instance.Config(d, d2, convertDataSavingMode, z6, z3, z4, true, false, z7, d3, e2, i3, d0cVar != null ? d0cVar.data : "");
        this.lastLogFilePath = d3;
        String absolutePath = new File(org.telegram.messenger.a.b.getCacheDir(), "voip_persistent_state.json").getAbsolutePath();
        boolean z8 = g1.getBoolean("dbg_force_tcp_in_calls", false);
        int i4 = z8 ? 3 : 2;
        int size = this.privateCall.connections.size();
        Instance.Endpoint[] endpointArr = new Instance.Endpoint[size];
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        while (i5 < size) {
            dmc dmcVar = this.privateCall.connections.get(i5);
            int i6 = i;
            int i7 = i2;
            boolean z9 = z8;
            endpointArr[i5] = new Instance.Endpoint(dmcVar instanceof fmc, dmcVar.id, dmcVar.ip, dmcVar.ipv6, dmcVar.port, i4, dmcVar.peer_tag, dmcVar.turn, dmcVar.stun, dmcVar.username, dmcVar.password, dmcVar.tcp);
            if (dmcVar instanceof emc) {
                arrayList.add(Long.valueOf(((emc) dmcVar).id));
            }
            i5++;
            i = i6;
            z8 = z9;
            i2 = i7;
        }
        boolean z10 = z8;
        int i8 = i2;
        int i9 = i;
        if (!arrayList.isEmpty()) {
            Collections.sort(arrayList);
            HashMap hashMap = new HashMap();
            int i10 = i8;
            while (i10 < arrayList.size()) {
                Long l = (Long) arrayList.get(i10);
                i10++;
                hashMap.put(l, Integer.valueOf(i10));
            }
            for (int i11 = i8; i11 < size; i11++) {
                Instance.Endpoint endpoint = endpointArr[i11];
                endpoint.reflectorId = ((Integer) Map.-EL.getOrDefault(hashMap, Long.valueOf(endpoint.id), Integer.valueOf(i8))).intValue();
            }
        }
        if (z10) {
            nm.h3(new emf(this, (byte) 18));
        }
        Instance.EncryptionKey encryptionKey = new Instance.EncryptionKey(this.authKey, this.isOutgoing);
        boolean z11 = compareLibraryVersions(this.privateCall.protocol.library_versions.get(i8), "2.7.7") >= 0;
        long j2 = this.captureDevice[0];
        if (j2 != 0 && !z11) {
            NativeInstance.destroyVideoCapturer(j2);
            this.captureDevice[0] = 0;
            this.videoState[0] = 0;
        }
        if (!this.isOutgoing) {
            if (this.videoCall && checkSelfPermission("android.permission.CAMERA") == 0) {
                this.captureDevice[0] = NativeInstance.createVideoCapturer(this.localSink[0], this.isFrontFaceCamera ? 1 : 0);
                this.videoState[0] = i9;
            } else {
                this.videoState[0] = 0;
            }
        }
        NativeInstance.setOwnAudioLevelMeter(true);
        this.tgVoip[0] = Instance.makeInstance(this.privateCall.protocol.library_versions.get(0), config, absolutePath, endpointArr, null, getNetworkType(), encryptionKey, this.remoteSink[0], this.captureDevice[0], new omf(this), CallAudioDevice.getMode(this.currentAccount), OpusDred.weightsForPrivateCall(this.currentAccount));
        this.tgVoip[0].setOnStateUpdatedListener(new omf(this));
        this.tgVoip[0].setOnSignalBarsUpdatedListener(new omf(this));
        this.tgVoip[0].setOnSignalDataListener(new omf(this));
        this.tgVoip[0].setOnRemoteMediaStateUpdatedListener(new omf(this));
        this.tgVoip[0].setMuteMicrophone(this.micMute);
        attachSignalingTarget(this.tgVoip[0], this.privateCall.id);
        if (z11 != this.isVideoAvailable) {
            this.isVideoAvailable = z11;
            for (int i12 = 0; i12 < this.stateListeners.size(); i12++) {
                this.stateListeners.get(i12).onVideoAvailableChange(this.isVideoAvailable);
            }
        }
        nm.i3(new Runnable() { // from class: org.telegram.messenger.voip.VoIPService.9
            @Override // java.lang.Runnable
            public void run() {
                if (VoIPService.this.tgVoip[0] != null) {
                    VoIPService voIPService = VoIPService.this;
                    voIPService.updateTrafficStats(voIPService.tgVoip[0], null);
                    nm.i3(this, 5000L);
                }
            }
        }, 5000L);
    }

    public static boolean isAnyKindOfCallActive() {
        return (getSharedInstance() == null || getSharedInstance().getCallState() == 15) ? false : true;
    }

    private static boolean isDeviceCompatibleWithConnectionServiceAPI() {
        return false;
    }

    private boolean isFinished() {
        int i = this.currentState;
        return i == 11 || i == 4;
    }

    private boolean isRinging() {
        return this.currentState == 15;
    }

    private boolean isRtmpStreamCall() {
        r3c r3cVar;
        oe2 oe2Var = this.groupCall;
        return (oe2Var == null || (r3cVar = oe2Var.b) == null || !r3cVar.rtmp_stream) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$acceptIncomingCall$100(cn7 cn7Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            callFailed();
            return;
        }
        udd uddVar = (udd) tLObject;
        if (tLObject instanceof vdd) {
            byte[] bArr = uddVar.p;
            int i = uddVar.g;
            Pattern pattern = Utilities.a;
            if (!ConnectionsManager.native_isGoodPrime(bArr, i)) {
                if (z21.a) {
                    ug4.d("stopping VoIP service, bad prime");
                }
                callFailed();
                return;
            }
            byte[] bArr2 = uddVar.p;
            cn7Var.K();
            cn7Var.y = bArr2;
            int i2 = uddVar.g;
            cn7Var.K();
            cn7Var.H = i2;
            int i3 = uddVar.version;
            cn7Var.K();
            cn7Var.x = i3;
            cn7 c0 = cn7.c0(this.currentAccount);
            cn7Var.K();
            int i4 = cn7Var.x;
            cn7Var.K();
            int i5 = cn7Var.H;
            cn7Var.K();
            c0.a.b(new kr1((Object) c0, i4, i5, (Object) cn7Var.y, (byte) 10));
        }
        byte[] bArr3 = new byte[256];
        for (int i6 = 0; i6 < 256; i6++) {
            bArr3[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ uddVar.random[i6]);
        }
        if (this.privateCall == null) {
            if (z21.a) {
                ug4.d("call is null");
            }
            callFailed();
            return;
        }
        this.a_or_b = bArr3;
        cn7Var.K();
        BigInteger valueOf = BigInteger.valueOf(cn7Var.H);
        cn7Var.K();
        BigInteger modPow = valueOf.modPow(new BigInteger(1, bArr3), new BigInteger(1, cn7Var.y));
        this.g_a_hash = this.privateCall.g_a_hash;
        byte[] byteArray = modPow.toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr4 = new byte[256];
            System.arraycopy(byteArray, 1, bArr4, 0, 256);
            byteArray = bArr4;
        }
        hae haeVar = new hae();
        haeVar.g_b = byteArray;
        u8c u8cVar = new u8c();
        haeVar.peer = u8cVar;
        olc olcVar = this.privateCall;
        u8cVar.id = olcVar.id;
        u8cVar.access_hash = olcVar.access_hash;
        vlc vlcVar = new vlc();
        haeVar.protocol = vlcVar;
        vlcVar.udp_reflector = true;
        vlcVar.udp_p2p = true;
        vlcVar.min_layer = 65;
        vlcVar.max_layer = Instance.getConnectionMaxLayer();
        Collections.addAll(haeVar.protocol.library_versions, NativeInstance.getAllVersions());
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(haeVar, new mmf(this, (byte) 2), 65536);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$acceptIncomingCall$97() {
        ex7.e().k(ex7.w2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acceptIncomingCall$98(TLRPC.TL_error tL_error, TLObject tLObject) {
        if (tL_error != null) {
            if (z21.a) {
                ug4.d("Error on phone.acceptCall: " + tL_error);
            }
            callFailed();
            return;
        }
        if (z21.a) {
            ug4.l("accept call ok! " + tLObject);
        }
        olc olcVar = ((ojd) tLObject).phone_call;
        this.privateCall = olcVar;
        if (olcVar instanceof ylc) {
            onCallUpdated(olcVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acceptIncomingCall$99(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new kmf(this, tL_error, tLObject, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acknowledgeCall$12(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (sharedInstance != null) {
            if (z21.a) {
                ug4.l("receivedCall response = " + tLObject);
            }
            if (tL_error != null) {
                if (z21.a) {
                    ug4.d("error on receivedCall: " + tL_error);
                }
                stopSelf();
                return;
            }
            if (USE_CONNECTION_SERVICE) {
                jx2 r = jx2.r(this.currentAccount);
                k2d k2dVar = this.user;
                r.g(k2dVar.id, k2dVar.first_name, k2dVar.last_name);
                ((TelecomManager) getSystemService("telecom")).addNewIncomingCall(addAccountToTelecomManager(), y69.i(1, "call_type"));
            }
            if (z) {
                startRinging();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acknowledgeCall$13(boolean z, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new pj7((Object) this, tLObject, (Object) tL_error, z, (byte) 20));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callEnded$120() {
        dispatchStateChanged(11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callEnded$121() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
            this.spPlayId = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callEnded$122() {
        this.soundPool.play(this.spEndId, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callEnded$123() {
        this.soundPool.play(this.spVoiceChatEndId, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$callFailed$111(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (z21.a) {
                ug4.d("error on phone.discardCall: " + tL_error);
                return;
            }
            return;
        }
        if (z21.a) {
            ug4.b("phone.discardCall " + tLObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callFailed$112() {
        dispatchStateChanged(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$callFailed$113() {
        this.soundPool.play(this.spFailedID, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$configureDeviceForCall$107() {
        if (MediaController.x().G()) {
            return;
        }
        MediaController.x().P(MediaController.x().y0, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$configureDeviceForCall$108(AudioManager audioManager) {
        this.hasAudioFocus = audioManager.requestAudioFocus(this, 0, 2) == 1;
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        if (isBluetoothHeadsetConnected() && hasEarpiece()) {
            int i = this.audioRouteToSet;
            if (i == 0) {
                voipAudioManager.setBluetoothOn(false);
                voipAudioManager.setSpeakerphoneOn(false);
            } else if (i == 1) {
                voipAudioManager.setBluetoothOn(false);
                voipAudioManager.setSpeakerphoneOn(true);
            } else if (i == 2) {
                if (this.bluetoothScoActive) {
                    voipAudioManager.setBluetoothOn(true);
                    voipAudioManager.setSpeakerphoneOn(false);
                } else {
                    this.needSwitchToBluetoothAfterScoActivates = true;
                    try {
                        voipAudioManager.startBluetooth();
                    } catch (Throwable th) {
                        ug4.g(th, true);
                    }
                }
            }
        } else {
            boolean isBluetoothHeadsetConnected = isBluetoothHeadsetConnected();
            boolean z = this.speakerphoneStateToSet;
            if (isBluetoothHeadsetConnected) {
                voipAudioManager.setBluetoothOn(z);
            } else {
                voipAudioManager.setSpeakerphoneOn(z);
                if (this.speakerphoneStateToSet) {
                    this.audioRouteToSet = 1;
                } else {
                    this.audioRouteToSet = 0;
                }
                SensorEvent sensorEvent = this.lastSensorEvent;
                if (sensorEvent != null) {
                    onSensorChanged(sensorEvent);
                }
            }
        }
        updateOutputGainControlState();
        this.audioConfigured = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$configureDeviceForCall$109(AudioManager audioManager) {
        try {
        } catch (Exception e) {
            ug4.g(e, true);
        }
        if (!hasRtmpStream()) {
            audioManager.setMode(3);
            nm.h3(new ymf(this, audioManager, (byte) 0));
        } else {
            audioManager.setMode(0);
            VoipAudioManager.get().setBluetoothOn(false);
            nm.h3(new uua((byte) 22));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$convertToConferenceCall$33() {
        startConferenceGroupCall(true, 0, null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createFirstGroupInstance$69() {
        int i;
        if (sharedInstance != this || this.tgVoip[0] != null || (i = this.currentState) == 11 || i == 10) {
            return;
        }
        createGroupInstance(0, false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createGroupInstance$70(int i, boolean[] zArr, int i2, String str) {
        if (i != 0) {
            startScreenCapture(i2, str);
            return;
        }
        if (this.conference != null) {
            startConferenceGroupCall(false, i2, str, !zArr[0]);
        } else {
            startGroupCall(i2, str, true);
        }
        zArr[0] = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$createGroupInstance$72(int i, int[] iArr, float[] fArr, boolean[] zArr) {
        oe2 oe2Var;
        boolean z;
        int i2;
        u3c u3cVar;
        sp6 sp6Var;
        long j;
        long j2;
        boolean z2;
        int i3;
        if (sharedInstance == null || (oe2Var = this.groupCall) == null || i != 0) {
            return;
        }
        o1 o1Var = oe2Var.Q;
        sp6 sp6Var2 = oe2Var.P;
        int currentTime = ConnectionsManager.getInstance(oe2Var.C.a).getCurrentTime();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long uptimeMillis = SystemClock.uptimeMillis();
        int i4 = 1;
        int i5 = 0;
        ex7.f(oe2Var.C.a).k(ex7.C2, Long.valueOf(elapsedRealtime));
        boolean z3 = false;
        boolean z4 = false;
        ArrayList arrayList = null;
        while (true) {
            z = z3;
            if (i5 >= iArr.length) {
                break;
            }
            int i6 = iArr[i5];
            if (i6 == 0) {
                i2 = i5;
                u3cVar = (u3c) oe2Var.d.f(oe2Var.i());
            } else {
                i2 = i5;
                u3cVar = (u3c) oe2Var.p.get(i6);
            }
            if (u3cVar != null) {
                boolean z5 = zArr[i2];
                u3cVar.hasVoice = z5;
                z2 = z4;
                if (z5 || elapsedRealtime - u3cVar.lastVoiceUpdateTime > 500) {
                    u3cVar.hasVoiceDelayed = z5;
                    u3cVar.lastVoiceUpdateTime = elapsedRealtime;
                }
                long G1 = dc7.G1(u3cVar.peer);
                float f = fArr[i2];
                j = elapsedRealtime;
                if (f > 0.1f) {
                    if (zArr[i2] && u3cVar.lastTypingDate + 1 < currentTime) {
                        if (j != u3cVar.lastVisibleDate) {
                            u3cVar.active_date = currentTime;
                        }
                        u3cVar.lastTypingDate = currentTime;
                        z = true;
                    }
                    u3cVar.lastSpeakTime = uptimeMillis;
                    u3cVar.amplitude = f;
                    if (sp6Var2.g(G1, null) == null) {
                        j5 j5Var = oe2Var.C;
                        if (G1 > 0) {
                            k2d b2 = mk7.w1(j5Var.a).b2(Long.valueOf(G1));
                            StringBuilder o = nu8.o(G1, "add to current speaking ", " ");
                            o.append(b2 == null ? null : b2.first_name);
                            Log.d("GroupCall", o.toString());
                            j2 = uptimeMillis;
                        } else {
                            j2 = uptimeMillis;
                            bxb O0 = mk7.w1(j5Var.a).O0(Long.valueOf(-G1));
                            StringBuilder o2 = nu8.o(G1, "add to current speaking ", " ");
                            o2.append(O0 == null ? null : O0.title);
                            Log.d("GroupCall", o2.toString());
                        }
                        sp6Var2.k(G1, u3cVar);
                        z2 = true;
                    } else {
                        j2 = uptimeMillis;
                    }
                    sp6Var = sp6Var2;
                    i3 = currentTime;
                } else {
                    j2 = uptimeMillis;
                    if (j2 - u3cVar.lastSpeakTime < 500 || sp6Var2.g(G1, null) == null) {
                        sp6Var = sp6Var2;
                        i3 = currentTime;
                    } else {
                        sp6Var2.l(G1);
                        j5 j5Var2 = oe2Var.C;
                        if (G1 > 0) {
                            k2d b22 = mk7.w1(j5Var2.a).b2(Long.valueOf(G1));
                            StringBuilder o3 = nu8.o(G1, "remove from speaking ", " ");
                            o3.append(b22 == null ? null : b22.first_name);
                            Log.d("GroupCall", o3.toString());
                            sp6Var = sp6Var2;
                            i3 = currentTime;
                        } else {
                            mk7 w1 = mk7.w1(j5Var2.a);
                            sp6Var = sp6Var2;
                            i3 = currentTime;
                            bxb O02 = w1.O0(Long.valueOf(-G1));
                            StringBuilder o4 = nu8.o(G1, "remove from speaking ", " ");
                            o4.append(O02 == null ? null : O02.title);
                            Log.d("GroupCall", o4.toString());
                        }
                        z2 = true;
                    }
                    u3cVar.amplitude = 0.0f;
                }
            } else {
                sp6Var = sp6Var2;
                j = elapsedRealtime;
                j2 = uptimeMillis;
                z2 = z4;
                i3 = currentTime;
                if (iArr[i2] != 0) {
                    ArrayList arrayList2 = arrayList;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(Long.valueOf(iArr[i2]));
                    arrayList = arrayList2;
                }
            }
            z3 = z;
            z4 = z2;
            i5 = i2 + 1;
            sp6Var2 = sp6Var;
            currentTime = i3;
            elapsedRealtime = j;
            uptimeMillis = j2;
        }
        sp6 sp6Var3 = sp6Var2;
        boolean z6 = z4;
        ArrayList arrayList3 = arrayList;
        if (arrayList3 != null) {
            oe2Var.m(arrayList3, false, null);
        }
        if (z) {
            oe2Var.B();
            ex7.f(oe2Var.C.a).k(ex7.x2, Long.valueOf(oe2Var.c), Long.valueOf(oe2Var.b.id), Boolean.FALSE);
        }
        if (z6) {
            if (sp6Var3.m() > 0) {
                nm.r(o1Var);
                nm.i3(o1Var, 550L);
            }
            ex7.f(oe2Var.C.a).k(ex7.z2, Long.valueOf(oe2Var.c), Long.valueOf(oe2Var.b.id), Boolean.FALSE);
        }
        float f2 = 0.0f;
        boolean z7 = false;
        int i7 = 0;
        while (i7 < iArr.length) {
            if (iArr[i7] == 0) {
                if (this.chat != null && this.lastTypingTimeSend < SystemClock.uptimeMillis() - 5000 && fArr[i7] > 0.1f && zArr[i7]) {
                    this.lastTypingTimeSend = SystemClock.uptimeMillis();
                    k6e k6eVar = new k6e();
                    k6eVar.action = new grc();
                    k6eVar.peer = mk7.o1(this.chat);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(k6eVar, new bg1((byte) 14));
                }
                ex7 e = ex7.e();
                Object[] objArr = new Object[i4];
                objArr[0] = Float.valueOf(fArr[i7]);
                e.k(ex7.W4, objArr);
            } else {
                f2 = Math.max(f2, fArr[i7]);
                z7 = true;
            }
            i7++;
            i4 = 1;
        }
        if (z7) {
            ex7.e().k(ex7.X4, Float.valueOf(f2));
            NativeInstance.AudioLevelsCallback audioLevelsCallback2 = audioLevelsCallback;
            if (audioLevelsCallback2 != null) {
                audioLevelsCallback2.run(iArr, fArr, zArr);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createGroupInstance$73(long j, int[] iArr, ArrayList arrayList) {
        if (sharedInstance == null || this.groupCall == null) {
            return;
        }
        broadcastUnknownParticipants(j, iArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$createGroupInstance$74(int i, long j, int[] iArr) {
        oe2 oe2Var;
        if (sharedInstance == null || (oe2Var = this.groupCall) == null || i != 0) {
            return;
        }
        hu0 hu0Var = new hu0((Object) this, j, (Object) iArr, (byte) 12);
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (oe2Var.p.get(iArr[i2]) == null && oe2Var.q.get(iArr[i2]) == null && oe2Var.r.get(iArr[i2]) == null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(Long.valueOf(iArr[i2]));
            }
        }
        if (arrayList != null) {
            oe2Var.m(arrayList, false, hu0Var);
        } else {
            ((VoIPService) hu0Var.c).lambda$createGroupInstance$73(hu0Var.b, (int[]) hu0Var.d, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createGroupInstance$77(boolean z, boolean z2) {
        nm.h3(new g34(this, z, z2, (byte) 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$declineIncomingCall$101() {
        if (this.currentState == 10) {
            callEnded();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$declineIncomingCall$102(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            if (z21.a) {
                ug4.d("error on phone.discardCall: " + tL_error);
                return;
            }
            return;
        }
        if (tLObject instanceof d2d) {
            mk7.w1(this.currentAccount).d4((d2d) tLObject, false);
        }
        if (z21.a) {
            ug4.b("phone.discardCall " + tLObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$editCallMember$87(int i, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            mk7.w1(j5.a(i).a).d4((y1d) tLObject, false);
        } else if (tL_error != null && "GROUPCALL_VIDEO_TOO_MUCH".equals(tL_error.text)) {
            this.groupCall.t();
        }
        if (runnable != null) {
            nm.h3(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$endConnectionServiceCall$124() {
        CallConnection callConnection = this.systemCallConnection;
        if (callConnection != null) {
            int i = this.callDiscardReason;
            if (i == 1) {
                callConnection.setDisconnected(new DisconnectCause(this.isOutgoing ? 2 : 6));
            } else if (i != 2) {
                if (i == 3) {
                    callConnection.setDisconnected(new DisconnectCause(this.isOutgoing ? 4 : 5));
                } else if (i != 4) {
                    callConnection.setDisconnected(new DisconnectCause(3));
                } else {
                    callConnection.setDisconnected(new DisconnectCause(7));
                }
            } else {
                callConnection.setDisconnected(new DisconnectCause(1));
            }
            this.systemCallConnection.destroy();
            this.systemCallConnection = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getConnectionAndStartCall$103() {
        this.delayedStartOutgoingCall = null;
        startOutgoingCall();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hangUp$4(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject instanceof d2d) {
            mk7.w1(this.currentAccount).d4((d2d) tLObject, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hangUp$5(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject instanceof d2d) {
            mk7.w1(this.currentAccount).d4((d2d) tLObject, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initiateActualEncryptedCall$81() {
        Toast.makeText(this, "This call uses TCP which will degrade its quality.", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initiateActualEncryptedCall$82(int[] iArr, float[] fArr, boolean[] zArr) {
        if (sharedInstance == null || this.privateCall == null) {
            return;
        }
        ex7.e().k(ex7.W4, Float.valueOf(Math.max(fArr[0], NativeInstance.getOwnAudioLevel())));
        ex7.e().k(ex7.X4, Float.valueOf(fArr[1]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initiateActualEncryptedCall$83(int i, int i2) {
        this.remoteAudioState = i;
        this.remoteVideoState = i2;
        checkIsNear();
        for (int i3 = 0; i3 < this.stateListeners.size(); i3++) {
            this.stateListeners.get(i3).onMediaStateUpdated(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initiateActualEncryptedCall$84(int i, int i2) {
        nm.h3(new mu((Object) this, i, i2, (byte) 19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$loadResources$106() {
        SoundPool soundPool = new SoundPool(1, 0, 0);
        this.soundPool = soundPool;
        this.spConnectingId = soundPool.load(this, R.raw.voip_connecting, 1);
        this.spRingbackID = this.soundPool.load(this, R.raw.voip_ringback, 1);
        this.spFailedID = this.soundPool.load(this, R.raw.voip_failed, 1);
        this.spEndId = this.soundPool.load(this, R.raw.voip_end, 1);
        this.spBusyId = this.soundPool.load(this, R.raw.voip_busy, 1);
        this.spVoiceChatEndId = this.soundPool.load(this, R.raw.voicechat_leave, 1);
        this.spVoiceChatStartId = this.soundPool.load(this, R.raw.voicechat_join, 1);
        this.spVoiceChatConnecting = this.soundPool.load(this, R.raw.voicechat_connecting, 1);
        this.spAllowTalkId = this.soundPool.load(this, R.raw.voip_onallowtalk, 1);
        this.spStartRecordId = this.soundPool.load(this, R.raw.voip_recordstart, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBroadcastStateChanged$17(oe2 oe2Var, NativeInstance nativeInstance) {
        if (this.groupCall == oe2Var && this.tgVoip[0] == nativeInstance) {
            this.broadcastListenerRejoining = true;
            createGroupInstance(0, false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBroadcastStateChanged$18(oe2 oe2Var, NativeInstance nativeInstance) {
        nm.h3(new def(this, oe2Var, nativeInstance, (byte) 9));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCallUpdated$19() {
        this.soundPool.play(this.spBusyId, 1.0f, 1.0f, 0, -1, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCallUpdated$20() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
        }
        this.spPlayId = this.soundPool.play(this.spRingbackID, 1.0f, 1.0f, 0, -1, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCallUpdated$21() {
        this.timeoutRunnable = null;
        declineIncomingCall(3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnectionStateChanged$114() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
            this.spPlayId = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnectionStateChanged$115() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
        }
        this.spPlayId = this.soundPool.play(this.groupCall != null ? this.spVoiceChatConnecting : this.spConnectingId, 1.0f, 1.0f, 0, -1, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnectionStateChanged$116(int i) {
        if (this.convertingVoip != null) {
            return;
        }
        if (i == 3 && this.callStartTime == 0) {
            this.callStartTime = SystemClock.elapsedRealtime();
        }
        byte b = 4;
        if (i == 4) {
            callFailed();
            return;
        }
        if (i == 3) {
            Runnable runnable = this.connectingSoundRunnable;
            if (runnable != null) {
                nm.r(runnable);
                this.connectingSoundRunnable = null;
            }
            Utilities.e.b(new zmf(this, b));
            if (this.groupCall == null && !this.wasEstablished) {
                this.wasEstablished = true;
                if (!this.isProximityNear && !this.privateCall.video) {
                    try {
                        LaunchActivity.R().getFragmentView().performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                nm.i3(new Runnable() { // from class: org.telegram.messenger.voip.VoIPService.12
                    @Override // java.lang.Runnable
                    public void run() {
                        if (VoIPService.this.tgVoip[0] != null) {
                            ubb c = ubb.c(VoIPService.this.currentAccount);
                            int statsNetworkType = VoIPService.this.getStatsNetworkType();
                            int[] iArr = c.n;
                            iArr[statsNetworkType] = iArr[statsNetworkType] + 5;
                            c.m();
                            nm.i3(this, 5000L);
                        }
                    }
                }, 5000L);
                boolean z = this.isOutgoing;
                int i2 = this.currentAccount;
                if (z) {
                    ubb.c(i2).i(getStatsNetworkType(), 0, 1);
                } else {
                    ubb.c(i2).g(getStatsNetworkType(), 0, 1);
                }
            }
        }
        byte b2 = 5;
        if (i == 5 && !this.isCallEnded) {
            Utilities.e.b(new zmf(this, b2));
        }
        dispatchStateChanged(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$105(AudioDeviceInfo audioDeviceInfo) {
        int i = 0;
        this.bluetoothScoConnecting = false;
        boolean isBluetoothDevice = VoipAudioManager.isBluetoothDevice(audioDeviceInfo);
        this.bluetoothScoActive = isBluetoothDevice;
        if (isBluetoothDevice) {
            this.needSwitchToBluetoothAfterScoActivates = false;
            this.currentBluetoothDeviceName = audioDeviceInfo.getProductName().toString();
        }
        ArrayList<StateListener> arrayList = this.stateListeners;
        int size = arrayList.size();
        while (i < size) {
            StateListener stateListener = arrayList.get(i);
            i++;
            stateListener.onAudioSettingsChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDestroy$94() {
        ex7.e().k(ex7.E2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onDestroy$95(AudioManager audioManager) {
        synchronized (sync) {
            if (setModeRunnable == null) {
                return;
            }
            setModeRunnable = null;
            try {
                audioManager.setMode(0);
            } catch (SecurityException e) {
                if (z21.a) {
                    ug4.e("Error setting audio more to normal", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDestroy$96() {
        SoundPool soundPool = this.soundPool;
        if (soundPool != null) {
            soundPool.release();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onGroupCallUpdated$16() {
        lambda$createGroupInstance$75(0, 1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onSignalBarCountChanged$119(int i) {
        this.signalBarCount = i;
        for (int i2 = 0; i2 < this.stateListeners.size(); i2++) {
            this.stateListeners.get(i2).onSignalBarsCountChanged(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStartCommand$1(Boolean bool) {
        if (sharedInstance == null || !bool.booleanValue()) {
            return;
        }
        setMicMute(false, false, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStartCommand$2() {
        this.delayedStartOutgoingCall = null;
        startOutgoingCall();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onStartCommand$3() {
        ex7.f(this.currentAccount).k(ex7.V4, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playAllowTalkSound$118() {
        this.soundPool.play(this.spAllowTalkId, 0.5f, 0.5f, 0, 0, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playConnectedSound$85() {
        this.soundPool.play(this.spVoiceChatStartId, 1.0f, 1.0f, 0, 0, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playStartRecordSound$117() {
        this.soundPool.play(this.spStartRecordId, 0.5f, 0.5f, 0, 0, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processAcceptedCall$22(TLRPC.TL_error tL_error, TLObject tLObject) {
        if (tL_error != null) {
            callFailed();
        } else {
            this.privateCall = ((ojd) tLObject).phone_call;
            initiateActualEncryptedCall();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processAcceptedCall$23(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new kmf(this, tL_error, tLObject, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setMicMute$0() {
        if (this.updateNotificationRunnable == null) {
            return;
        }
        this.updateNotificationRunnable = null;
        showNotification(getTitle(), getRoundAvatarBitmap(this, this.currentAccount, this.chat));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setupCaptureDevice$14() {
        this.micSwitching = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$34(TLObject tLObject, j5 j5Var, TLRPC.TL_error tL_error) {
        boolean z = tLObject instanceof y1d;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (!z) {
            if (!(tLObject instanceof ijd)) {
                ex7.f(this.currentAccount).k(ex7.O0, 6, tL_error.text);
                hangUp(0);
                return;
            }
            try {
                this.groupCallBottomSheetLatch.await(800L, timeUnit);
            } catch (InterruptedException e) {
                ug4.g(e, true);
            }
            ijd ijdVar = (ijd) tLObject;
            this.groupCall.v(j5Var, 0L, ijdVar);
            this.groupCall.l(true);
            mk7.w1(this.currentAccount).m4(0L, this.groupCall);
            this.conference.inputGroupCall = new z6c();
            ConferenceCall conferenceCall = this.conference;
            y6c y6cVar = conferenceCall.inputGroupCall;
            r3c r3cVar = ijdVar.call;
            y6cVar.id = r3cVar.id;
            y6cVar.access_hash = r3cVar.access_hash;
            conferenceCall.groupCall = r3cVar;
            startConferenceGroupCall(false, 0, null, false);
            HashSet<Long> hashSet = this.inviteUsersToConference;
            if (hashSet != null) {
                Iterator<Long> it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue = it.next().longValue();
                    oe2 oe2Var = this.groupCall;
                    if (oe2Var != null) {
                        oe2Var.a(longValue);
                    }
                }
            }
            jlf jlfVar = jlf.p1;
            if (jlfVar != null) {
                jlfVar.d();
            }
            og5.O0(LaunchActivity.N1, j5.a(this.currentAccount), null, null, false, null);
            return;
        }
        y1d y1dVar = (y1d) tLObject;
        mk7.w1(this.currentAccount).o4(y1dVar.users, false);
        mk7.w1(this.currentAccount).h4(y1dVar.chats, false);
        ArrayList A0 = mk7.A0(y1dVar, ayc.class);
        int size = A0.size();
        r3c r3cVar2 = null;
        int i = 0;
        while (i < size) {
            Object obj = A0.get(i);
            i++;
            r3cVar2 = ((ayc) obj).call;
        }
        if (r3cVar2 != null) {
            try {
                this.groupCallBottomSheetLatch.await(800L, timeUnit);
            } catch (InterruptedException e2) {
                ug4.g(e2, true);
            }
            this.groupCall.w(j5Var, r3cVar2);
            this.groupCall.l(true);
            mk7.w1(this.currentAccount).m4(0L, this.groupCall);
            this.conference.inputGroupCall = new z6c();
            ConferenceCall conferenceCall2 = this.conference;
            y6c y6cVar2 = conferenceCall2.inputGroupCall;
            y6cVar2.id = r3cVar2.id;
            y6cVar2.access_hash = r3cVar2.access_hash;
            hre.a(conferenceCall2.groupCall, r3cVar2);
            conferenceCall2.groupCall = r3cVar2;
            startConferenceGroupCall(false, 0, null, false);
            HashSet<Long> hashSet2 = this.inviteUsersToConference;
            if (hashSet2 != null) {
                Iterator<Long> it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    long longValue2 = it2.next().longValue();
                    oe2 oe2Var2 = this.groupCall;
                    if (oe2Var2 != null) {
                        oe2Var2.a(longValue2);
                    }
                }
            }
            jlf jlfVar2 = jlf.p1;
            if (jlfVar2 != null) {
                jlfVar2.d();
            }
            og5.O0(LaunchActivity.N1, j5.a(this.currentAccount), null, null, false, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$35(j5 j5Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new tmf((Object) this, (Object) tLObject, (Object) j5Var, (Object) tL_error, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$36(TLObject tLObject, int i, String str, TLRPC.TL_error tL_error) {
        if (!(tLObject instanceof ijd)) {
            if (tL_error != null) {
                ex7.f(this.currentAccount).k(ex7.O0, 6, tL_error.text);
                hangUp(0);
                return;
            }
            return;
        }
        ijd ijdVar = (ijd) tLObject;
        mk7.w1(this.currentAccount).o4(ijdVar.users, false);
        mk7.w1(this.currentAccount).h4(ijdVar.chats, false);
        this.groupCall.v(j5.a(this.currentAccount), 0L, ijdVar);
        ConferenceCall conferenceCall = this.conference;
        conferenceCall.groupCall = ijdVar.call;
        conferenceCall.inputGroupCall = this.joinConference;
        startConferenceGroupCall(false, i, str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$37(int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new wcb((byte) 4, i, (Object) this, (Object) tLObject, (Object) tL_error, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$38() {
        ex7.e().k(ex7.w2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$39(int i) {
        this.mySource[0] = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$40(u3c u3cVar) {
        this.mySource[0] = u3cVar.source;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$41(y1d y1dVar, long j) {
        int i;
        rvc rvcVar = y1dVar.update;
        if (rvcVar instanceof zyc) {
            TLRPC.Message message = ((zyc) rvcVar).message;
            if (message != null && (message.action instanceof yec)) {
                i = message.id;
            }
            i = 0;
        } else if (rvcVar instanceof nyc) {
            i = ((nyc) rvcVar).id;
        } else {
            if (y1dVar.updates != null) {
                for (int i2 = 0; i2 < y1dVar.updates.size(); i2++) {
                    rvc rvcVar2 = y1dVar.updates.get(i2);
                    if (rvcVar2 instanceof zyc) {
                        TLRPC.Message message2 = ((zyc) rvcVar2).message;
                        if (message2 != null && (message2.action instanceof yec)) {
                            i = message2.id;
                            break;
                        }
                    } else {
                        if (rvcVar2 instanceof nyc) {
                            i = ((nyc) rvcVar2).id;
                            break;
                        }
                    }
                }
            }
            i = 0;
        }
        oe2 oe2Var = this.groupCall;
        if (oe2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = oe2Var.k;
        Long valueOf = Long.valueOf(j);
        ne2 ne2Var = new ne2();
        ne2Var.a = i;
        ne2Var.b = true;
        ne2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, ne2Var);
        ex7.f(this.currentAccount).k(ex7.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$42(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        kb6 kb6Var = new kb6(34, this.currentAccount, new x73(), T.getContext(), T);
        kb6Var.p1(null, arrayList, arrayList2, arrayList3, str);
        kb6Var.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$43(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, Runnable runnable) {
        if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            for (int i = 0; i < Math.min(arrayList.size(), vector.objects.size()); i++) {
                if (vector.objects.get(i) instanceof noc) {
                    arrayList2.add(Long.valueOf(((k2d) arrayList.get(i)).id));
                }
            }
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$44(ArrayList arrayList, ArrayList arrayList2, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new lmf(tLObject, arrayList, arrayList2, runnable, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$45(HashSet hashSet, String str) {
        lee leeVar = new lee();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            oe2 oe2Var = this.groupCall;
            if (oe2Var != null) {
                oe2Var.u(longValue);
            }
            arrayList.add(mk7.w1(this.currentAccount).b2(l));
            ArrayList<sbc> arrayList4 = leeVar.id;
            mk7 w1 = mk7.w1(this.currentAccount);
            arrayList4.add(w1.u1(w1.b2(l)));
        }
        nmf nmfVar = new nmf(this, arrayList, arrayList2, arrayList3, str, (byte) 1);
        if (t9f.h(this.currentAccount).p()) {
            nmfVar.run();
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(leeVar, new xve(arrayList, arrayList2, nmfVar, (byte) 4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$46(long j, HashSet hashSet, AtomicInteger atomicInteger, int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        VoIPService voIPService;
        if (tLObject instanceof y1d) {
            y1d y1dVar = (y1d) tLObject;
            mk7.w1(this.currentAccount).d4(y1dVar, false);
            voIPService = this;
            nm.h3(new qmf(voIPService, y1dVar, j, (byte) 1));
        } else {
            voIPService = this;
            if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                hashSet.add(Long.valueOf(j));
            }
        }
        if (atomicInteger.incrementAndGet() != i || hashSet.isEmpty()) {
            return;
        }
        nm.h3(new rmf(voIPService, hashSet, str, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$47(TLObject tLObject, olc olcVar, uae uaeVar) {
        if (tLObject instanceof hjd) {
            hjd hjdVar = (hjd) tLObject;
            Uri parse = Uri.parse(hjdVar.link);
            boolean z = true;
            String str = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
            qae qaeVar = new qae();
            u8c u8cVar = new u8c();
            qaeVar.peer = u8cVar;
            u8cVar.access_hash = olcVar.access_hash;
            u8cVar.id = olcVar.id;
            slc slcVar = new slc();
            qaeVar.reason = slcVar;
            slcVar.slug = str;
            qaeVar.duration = (int) (getCallDuration() / 1000);
            qaeVar.connection_id = 0L;
            qaeVar.video = this.inviteUsersToConferenceVideo;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(qaeVar, null);
            String str2 = hjdVar.link;
            int size = this.inviteUsersToConference.size();
            AtomicInteger atomicInteger = new AtomicInteger(0);
            HashSet hashSet = new HashSet();
            Iterator<Long> it = this.inviteUsersToConference.iterator();
            while (it.hasNext()) {
                Long next = it.next();
                long longValue = next.longValue();
                cbe cbeVar = new cbe();
                mk7 w1 = mk7.w1(this.currentAccount);
                cbeVar.user_id = w1.u1(w1.b2(next));
                cbeVar.call = uaeVar.call;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(cbeVar, new fmf(this, longValue, hashSet, atomicInteger, size, str2, (byte) 0));
                z = z;
            }
            this.privateCall = null;
            ex7 f = ex7.f(this.currentAccount);
            Long valueOf = Long.valueOf(this.groupCall.b.id);
            Object[] objArr = new Object[3];
            objArr[0] = 0L;
            objArr[z ? 1 : 0] = valueOf;
            objArr[2] = Boolean.FALSE;
            f.k(ex7.x2, objArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$48(olc olcVar, uae uaeVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new tmf((Object) this, (Object) tLObject, (Object) olcVar, (Object) uaeVar, (byte) 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$49(y1d y1dVar, long j) {
        int i;
        rvc rvcVar = y1dVar.update;
        if (rvcVar instanceof zyc) {
            TLRPC.Message message = ((zyc) rvcVar).message;
            if (message != null && (message.action instanceof yec)) {
                i = message.id;
            }
            i = 0;
        } else if (rvcVar instanceof nyc) {
            i = ((nyc) rvcVar).id;
        } else {
            if (y1dVar.updates != null) {
                for (int i2 = 0; i2 < y1dVar.updates.size(); i2++) {
                    rvc rvcVar2 = y1dVar.updates.get(i2);
                    if (rvcVar2 instanceof zyc) {
                        TLRPC.Message message2 = ((zyc) rvcVar2).message;
                        if (message2 != null && (message2.action instanceof yec)) {
                            i = message2.id;
                            break;
                        }
                    } else {
                        if (rvcVar2 instanceof nyc) {
                            i = ((nyc) rvcVar2).id;
                            break;
                        }
                    }
                }
            }
            i = 0;
        }
        oe2 oe2Var = this.groupCall;
        if (oe2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = oe2Var.k;
        Long valueOf = Long.valueOf(j);
        ne2 ne2Var = new ne2();
        ne2Var.a = i;
        ne2Var.b = true;
        ne2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, ne2Var);
        ex7.f(this.currentAccount).k(ex7.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$50(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        kb6 kb6Var = new kb6(34, this.currentAccount, new x73(), T.getContext(), T);
        kb6Var.p1(null, arrayList, arrayList2, arrayList3, str);
        kb6Var.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$51(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, Runnable runnable) {
        if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            for (int i = 0; i < Math.min(arrayList.size(), vector.objects.size()); i++) {
                if (vector.objects.get(i) instanceof noc) {
                    arrayList2.add(Long.valueOf(((k2d) arrayList.get(i)).id));
                }
            }
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$52(ArrayList arrayList, ArrayList arrayList2, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new lmf(tLObject, arrayList, arrayList2, runnable, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$53(HashSet hashSet, String str) {
        lee leeVar = new lee();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            oe2 oe2Var = this.groupCall;
            if (oe2Var != null) {
                oe2Var.u(longValue);
            }
            arrayList.add(mk7.w1(this.currentAccount).b2(l));
            ArrayList<sbc> arrayList4 = leeVar.id;
            mk7 w1 = mk7.w1(this.currentAccount);
            arrayList4.add(w1.u1(w1.b2(l)));
        }
        nmf nmfVar = new nmf(this, arrayList, arrayList2, arrayList3, str, (byte) 0);
        if (t9f.h(this.currentAccount).p()) {
            nmfVar.run();
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(leeVar, new xve(arrayList, arrayList2, nmfVar, (byte) 3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$54(long j, HashSet hashSet, AtomicInteger atomicInteger, int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 0;
        if (tLObject instanceof y1d) {
            y1d y1dVar = (y1d) tLObject;
            mk7.w1(this.currentAccount).d4(y1dVar, false);
            nm.h3(new qmf(this, y1dVar, j, (byte) 0));
        } else if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
            hashSet.add(Long.valueOf(j));
        }
        if (atomicInteger.incrementAndGet() != i || hashSet.isEmpty()) {
            return;
        }
        nm.h3(new rmf(this, hashSet, str, b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$55(ArrayList arrayList, boolean z) {
        boolean z2;
        byte b;
        olc olcVar;
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall == null) {
            return;
        }
        conferenceCall.joined();
        int size = arrayList.size();
        int i = 0;
        while (true) {
            z2 = true;
            if (i >= size) {
                break;
            }
            Object obj = arrayList.get(i);
            i++;
            this.conference.applyUpdate(0, (byc) obj, true, null);
        }
        this.conference.forcePoll();
        this.groupCall.l(z);
        startGroupCheckShortpoll();
        long j = 0;
        if (this.captureDevice[1] != 0) {
            createGroupInstance(1, false, true);
        }
        int i2 = 0;
        while (true) {
            b = 2;
            if (i2 >= 2) {
                break;
            }
            NativeInstance nativeInstance = this.tgVoip[i2];
            if (nativeInstance != null) {
                nativeInstance.setConferenceCallId(this.conference.getCallId());
            }
            i2++;
        }
        nm.i3(this.destroyConvertingRunnable, 5000L);
        if (this.inviteUsersToConference != null && (olcVar = this.privateCall) != null && this.groupCall != null) {
            uae uaeVar = new uae();
            z6c z6cVar = new z6c();
            uaeVar.call = z6cVar;
            r3c r3cVar = this.groupCall.b;
            z6cVar.id = r3cVar.id;
            z6cVar.access_hash = r3cVar.access_hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(uaeVar, new xve(this, olcVar, uaeVar, b));
        }
        long[] jArr = this.inviteUsers;
        if (jArr == null) {
            return;
        }
        String str = this.groupCall.b.invite_link;
        int length = jArr.length;
        AtomicInteger atomicInteger = new AtomicInteger(0);
        HashSet hashSet = new HashSet();
        long[] jArr2 = this.inviteUsers;
        int length2 = jArr2.length;
        int i3 = 0;
        while (true) {
            boolean z3 = z2;
            long j2 = j;
            if (i3 >= length2) {
                this.inviteUsers = null;
                ex7 f = ex7.f(this.currentAccount);
                Long valueOf = Long.valueOf(j2);
                Long valueOf2 = Long.valueOf(this.groupCall.b.id);
                Object[] objArr = new Object[3];
                objArr[0] = valueOf;
                objArr[z3 ? 1 : 0] = valueOf2;
                objArr[2] = Boolean.FALSE;
                f.k(ex7.x2, objArr);
                return;
            }
            long j3 = jArr2[i3];
            this.groupCall.a(j3);
            cbe cbeVar = new cbe();
            oe2 oe2Var = this.groupCall;
            cbeVar.call = oe2Var.h(oe2Var.a);
            cbeVar.user_id = mk7.w1(this.currentAccount).s1(j3);
            cbeVar.video = this.videoCall;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(cbeVar, new fmf(this, j3, hashSet, atomicInteger, length, str, (byte) 1));
            i3++;
            j = j2;
            z2 = z3 ? 1 : 0;
            length2 = length2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$56(TLRPC.TL_error tL_error, String str) {
        if ("JOIN_AS_PEER_INVALID".equals(tL_error.text)) {
            hangUp(2);
            return;
        }
        if ("GROUPCALL_SSRC_DUPLICATE_MUCH".equals(tL_error.text)) {
            startConferenceGroupCall(false, 0, str, false);
            return;
        }
        if (tL_error.text.startsWith("CONF_WRITE_CHAIN_INVALID")) {
            stopSelf();
            return;
        }
        if (!"GROUPCALL_INVALID".equals(tL_error.text)) {
            ex7.f(this.currentAccount).k(ex7.O0, 6, tL_error.text);
            hangUp(0);
        } else {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                v41.b0(T).Q(R.raw.linkbroken, 36, fj6.M0(2131751745, null)).j().s = false;
            }
            hangUp(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$57(int i, boolean z, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject == null) {
            nm.h3(new def(this, tL_error, str, (byte) 8));
            return;
        }
        nm.h3(new gmf(this, i, (byte) 3));
        y1d y1dVar = (y1d) tLObject;
        long selfId = getSelfId();
        ArrayList A0 = mk7.A0(y1dVar, byc.class);
        ArrayList z0 = mk7.z0(y1dVar, ayc.class);
        int size = z0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = z0.get(i2);
            i2++;
            r3c r3cVar = ((ayc) obj).call;
            oe2 oe2Var = this.groupCall;
            if (oe2Var != null) {
                oe2Var.w(j5.a(this.currentAccount), r3cVar);
            }
            ConferenceCall conferenceCall = this.conference;
            if (conferenceCall != null) {
                hre.a(conferenceCall.groupCall, r3cVar);
                conferenceCall.groupCall = r3cVar;
            }
        }
        ArrayList z02 = mk7.z0(y1dVar, fyc.class);
        int size2 = z02.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = z02.get(i3);
            i3++;
            fyc fycVar = (fyc) obj2;
            int size3 = fycVar.participants.size();
            int i4 = 0;
            while (true) {
                if (i4 < size3) {
                    u3c u3cVar = fycVar.participants.get(i4);
                    if (dc7.G1(u3cVar.peer) == selfId) {
                        nm.h3(new hmf(this, u3cVar, (byte) 1));
                        if (z21.a) {
                            h50.q(u3cVar.source, new StringBuilder("join source = "));
                        }
                    } else {
                        i4++;
                    }
                }
            }
        }
        ArrayList z03 = mk7.z0(y1dVar, cyc.class);
        int size4 = z03.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj3 = z03.get(i5);
            i5++;
            cyc cycVar = (cyc) obj3;
            if (!cycVar.presentation) {
                this.myParams = cycVar.params;
            }
        }
        mk7.w1(this.currentAccount).d4(y1dVar, false);
        nm.h3(new u5f((Object) this, (Object) A0, z, (byte) 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$58(String str, int i, boolean z) {
        ebe ebeVar = new ebe();
        ebeVar.muted = this.micMute;
        ebeVar.video_stopped = this.videoState[0] != 2;
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall != null) {
            ebeVar.call = conferenceCall.inputGroupCall;
            ebeVar.flags |= 8;
            ebeVar.public_key = conferenceCall.getMyPublicKey();
            ebeVar.block = this.conference.getLastBlock();
        } else {
            oe2 oe2Var = this.groupCall;
            if (oe2Var != null) {
                ebeVar.call = oe2Var.h(oe2Var.a);
            }
        }
        d0c d0cVar = new d0c();
        ebeVar.params = d0cVar;
        d0cVar.data = str;
        if (!TextUtils.isEmpty(this.joinHash)) {
            ebeVar.invite_hash = this.joinHash;
            ebeVar.flags |= 2;
        }
        g8c g8cVar = this.groupCallPeer;
        if (g8cVar != null) {
            ebeVar.join_as = g8cVar;
        } else {
            q8c q8cVar = new q8c();
            ebeVar.join_as = q8cVar;
            q8cVar.user_id = t9f.h(j5.a(this.currentAccount).a).e();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(ebeVar, new mn3(i, str, this, z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$59(Runnable runnable) {
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall != null) {
            conferenceCall.generateAddSelfBlock();
            runnable.run();
            for (int i = 0; i < 2; i++) {
                NativeInstance nativeInstance = this.tgVoip[i];
                if (nativeInstance != null) {
                    nativeInstance.setConferenceCallId(this.conference.getCallId());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConnectingSound$86() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
        }
        int play = this.soundPool.play(this.spConnectingId, 1.0f, 1.0f, 0, -1, 1.0f);
        this.spPlayId = play;
        if (play == 0) {
            10 r0 = new 10();
            this.connectingSoundRunnable = r0;
            nm.i3(r0, 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$24(ayc aycVar) {
        if (sharedInstance == null) {
            return;
        }
        r3c r3cVar = this.groupCall.b;
        r3c r3cVar2 = aycVar.call;
        r3cVar.access_hash = r3cVar2.access_hash;
        r3cVar.id = r3cVar2.id;
        mk7 w1 = mk7.w1(this.currentAccount);
        oe2 oe2Var = this.groupCall;
        w1.m4(oe2Var.c, oe2Var);
        startGroupCall(0, null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$25(TLRPC.TL_error tL_error) {
        ex7.f(this.currentAccount).k(ex7.O0, 6, tL_error.text);
        hangUp(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startGroupCall$26(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject == null) {
            nm.h3(new imf(this, tL_error, (byte) 2));
            return;
        }
        try {
            this.groupCallBottomSheetLatch.await(800L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            ug4.g(e, true);
        }
        y1d y1dVar = (y1d) tLObject;
        int i = 0;
        while (true) {
            if (i >= y1dVar.updates.size()) {
                break;
            }
            rvc rvcVar = y1dVar.updates.get(i);
            if (rvcVar instanceof ayc) {
                nm.h3(new lkf(this, (ayc) rvcVar, (byte) 4));
                break;
            }
            i++;
        }
        mk7.w1(this.currentAccount).d4(y1dVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startGroupCall$27() {
        ex7.e().k(ex7.w2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$28(int i) {
        this.mySource[0] = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$29(u3c u3cVar) {
        this.mySource[0] = u3cVar.source;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$30(boolean z) {
        this.groupCall.l(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startGroupCall$31(TLRPC.TL_error tL_error) {
        dxb P0;
        if (!"JOIN_AS_PEER_INVALID".equals(tL_error.text)) {
            if ("GROUPCALL_SSRC_DUPLICATE_MUCH".equals(tL_error.text)) {
                createGroupInstance(0, false, false);
                return;
            }
            if ("GROUPCALL_INVALID".equals(tL_error.text) && this.chat != null) {
                mk7.w1(this.currentAccount).h3(0, this.chat.id, true);
            }
            ex7.f(this.currentAccount).k(ex7.O0, 6, tL_error.text);
            hangUp(0);
            return;
        }
        if (this.chat != null && (P0 = mk7.w1(this.currentAccount).P0(this.chat.id)) != null) {
            boolean z = P0 instanceof yxb;
            int i = P0.flags;
            if (z) {
                P0.flags = i & (-32769);
            } else {
                P0.flags = i & (-67108865);
            }
            P0.groupcall_default_join_as = null;
            z26.B1 = null;
        }
        hangUp(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$32(int i, boolean z, TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 0;
        if (tLObject == null) {
            nm.h3(new imf(this, tL_error, b));
            return;
        }
        nm.h3(new gmf(this, i, b));
        y1d y1dVar = (y1d) tLObject;
        long selfId = getSelfId();
        int size = y1dVar.updates.size();
        for (int i2 = 0; i2 < size; i2++) {
            rvc rvcVar = y1dVar.updates.get(i2);
            if (rvcVar instanceof fyc) {
                fyc fycVar = (fyc) rvcVar;
                int size2 = fycVar.participants.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size2) {
                        u3c u3cVar = fycVar.participants.get(i3);
                        if (dc7.G1(u3cVar.peer) == selfId) {
                            nm.h3(new hmf(this, u3cVar, b));
                            if (z21.a) {
                                h50.q(u3cVar.source, new StringBuilder("join source = "));
                            }
                        } else {
                            i3++;
                        }
                    }
                }
            } else if (rvcVar instanceof cyc) {
                cyc cycVar = (cyc) rvcVar;
                if (!cycVar.presentation) {
                    this.myParams = cycVar.params;
                }
            }
        }
        mk7.w1(this.currentAccount).d4(y1dVar, false);
        nm.h3(new f18((Object) this, z, (byte) 25));
        startGroupCheckShortpoll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCheckShortpoll$64(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (this.shortPollRunnable == null || sharedInstance == null || this.groupCall == null) {
            return;
        }
        if (!(tLObject instanceof ijd)) {
            if (tL_error == null || !"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                return;
            }
            stopSelf();
            return;
        }
        ijd ijdVar = (ijd) tLObject;
        mk7.w1(this.currentAccount).o4(ijdVar.users, false);
        mk7.w1(this.currentAccount).h4(ijdVar.chats, false);
        this.groupCall.w(j5.a(this.currentAccount), ijdVar.call);
        this.groupCall.l(true);
        this.shortPollRunnable = null;
        this.checkRequestId = 0;
        startGroupCheckShortpoll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCheckShortpoll$65(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new kmf(this, tLObject, tL_error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startGroupCheckShortpoll$66(TLRPC.TL_error tL_error, TLObject tLObject, iae iaeVar) {
        boolean z;
        boolean z2;
        r3c r3cVar;
        if (this.shortPollRunnable == null || sharedInstance == null || this.groupCall == null) {
            return;
        }
        byte b = 1;
        if (this.conference != null && tL_error != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text) && this.groupCall.h(true) != null && this.groupCall.h(false) != null) {
            vae vaeVar = new vae();
            vaeVar.call = this.groupCall.h(false);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(vaeVar, new mmf(this, b));
            return;
        }
        this.shortPollRunnable = null;
        this.checkRequestId = 0;
        if (tLObject instanceof Vector) {
            ArrayList<Integer> intArray = ((Vector) tLObject).toIntArray();
            int i = this.mySource[0];
            z2 = (i == 0 || !iaeVar.sources.contains(Integer.valueOf(i)) || intArray.contains(Integer.valueOf(this.mySource[0]))) ? false : true;
            int i2 = this.mySource[1];
            if (i2 != 0 && iaeVar.sources.contains(Integer.valueOf(i2)) && !intArray.contains(Integer.valueOf(this.mySource[1]))) {
                z = true;
            }
            z = false;
        } else {
            if (tL_error == null || tL_error.code != 400) {
                z = false;
            } else {
                int i3 = this.mySource[1];
                if (i3 == 0 || !iaeVar.sources.contains(Integer.valueOf(i3))) {
                    z2 = true;
                    z = false;
                } else {
                    z = true;
                }
            }
            z2 = z;
        }
        if (z2) {
            createGroupInstance(0, false, false);
        }
        if (z) {
            createGroupInstance(1, false, false);
        }
        int[] iArr = this.mySource;
        if (iArr[1] == 0 && iArr[0] == 0 && ((r3cVar = this.groupCall.b) == null || !r3cVar.rtmp_stream)) {
            return;
        }
        startGroupCheckShortpoll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCheckShortpoll$67(iae iaeVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new tmf(this, tL_error, tLObject, (Object) iaeVar, (byte) 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCheckShortpoll$68() {
        oe2 oe2Var;
        r3c r3cVar;
        if (this.shortPollRunnable == null || sharedInstance == null || (oe2Var = this.groupCall) == null) {
            return;
        }
        int[] iArr = this.mySource;
        byte b = 0;
        if (iArr[0] == 0 && iArr[1] == 0 && ((r3cVar = oe2Var.b) == null || !r3cVar.rtmp_stream)) {
            return;
        }
        iae iaeVar = new iae();
        y6c h = this.groupCall.h(true);
        oe2 oe2Var2 = this.groupCall;
        if (h != null) {
            iaeVar.call = oe2Var2.h(true);
        } else {
            iaeVar.call = oe2Var2.h(false);
        }
        int i = 0;
        while (true) {
            int[] iArr2 = this.mySource;
            if (i >= iArr2.length) {
                this.checkRequestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(iaeVar, new jmf(this, iaeVar, b));
                return;
            }
            int i2 = iArr2[i];
            if (i2 != 0) {
                iaeVar.sources.add(Integer.valueOf(i2));
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOutgoingCall$10(byte[] bArr, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new tmf(this, tL_error, tLObject, (Object) bArr, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startOutgoingCall$11(cn7 cn7Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        cn7 cn7Var2;
        this.callReqId = 0;
        if (this.endCallAfterRequest) {
            callEnded();
            return;
        }
        if (tL_error != null) {
            if (z21.a) {
                ug4.d("Error on getDhConfig " + tL_error);
            }
            callFailed();
            return;
        }
        udd uddVar = (udd) tLObject;
        if (tLObject instanceof vdd) {
            byte[] bArr = uddVar.p;
            int i = uddVar.g;
            Pattern pattern = Utilities.a;
            if (!ConnectionsManager.native_isGoodPrime(bArr, i)) {
                callFailed();
                return;
            }
            byte[] bArr2 = uddVar.p;
            cn7Var.K();
            cn7Var.y = bArr2;
            int i2 = uddVar.g;
            cn7Var.K();
            cn7Var.H = i2;
            int i3 = uddVar.version;
            cn7Var.K();
            cn7Var.x = i3;
            cn7Var.K();
            int i4 = cn7Var.x;
            cn7Var.K();
            int i5 = cn7Var.H;
            cn7Var.K();
            cn7Var2 = cn7Var;
            cn7Var.a.b(new kr1((Object) cn7Var2, i4, i5, (Object) cn7Var.y, (byte) 10));
        } else {
            cn7Var2 = cn7Var;
        }
        byte[] bArr3 = new byte[256];
        for (int i6 = 0; i6 < 256; i6++) {
            bArr3[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ uddVar.random[i6]);
        }
        cn7Var2.K();
        BigInteger valueOf = BigInteger.valueOf(cn7Var2.H);
        byte b = 1;
        BigInteger bigInteger = new BigInteger(1, bArr3);
        cn7Var2.K();
        byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, cn7Var2.y)).toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr4 = new byte[256];
            System.arraycopy(byteArray, 1, bArr4, 0, 256);
            byteArray = bArr4;
        }
        jbe jbeVar = new jbe();
        jbeVar.user_id = mk7.w1(this.currentAccount).u1(this.user);
        vlc vlcVar = new vlc();
        jbeVar.protocol = vlcVar;
        jbeVar.video = this.videoCall;
        vlcVar.udp_p2p = true;
        vlcVar.udp_reflector = true;
        vlcVar.min_layer = 65;
        vlcVar.max_layer = Instance.getConnectionMaxLayer();
        Collections.addAll(jbeVar.protocol.library_versions, NativeInstance.getAllVersions());
        this.g_a = byteArray;
        jbeVar.g_a_hash = Utilities.o(byteArray.length, byteArray, 0);
        jbeVar.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(jbeVar, new jmf(this, bArr3, b), 65536);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startOutgoingCall$6() {
        ex7.e().k(ex7.w2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOutgoingCall$7(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (z21.a) {
            if (tL_error != null) {
                ug4.d("error on phone.discardCall: " + tL_error);
            } else {
                ug4.b("phone.discardCall " + tLObject);
            }
        }
        nm.h3(new emf(this, (byte) 26));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startOutgoingCall$8() {
        this.timeoutRunnable = null;
        qae qaeVar = new qae();
        u8c u8cVar = new u8c();
        qaeVar.peer = u8cVar;
        olc olcVar = this.privateCall;
        u8cVar.access_hash = olcVar.access_hash;
        u8cVar.id = olcVar.id;
        qaeVar.reason = new tlc();
        ug4.d("discardCall " + qaeVar.reason);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(qaeVar, new mmf(this, (byte) 0), 65536);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOutgoingCall$9(TLRPC.TL_error tL_error, TLObject tLObject, byte[] bArr) {
        if (tL_error != null) {
            if (tL_error.code == 400 && "PARTICIPANT_VERSION_OUTDATED".equals(tL_error.text)) {
                callFailed(Instance.ERROR_PEER_OUTDATED);
                return;
            }
            int i = tL_error.code;
            if (i == 403) {
                callFailed(Instance.ERROR_PRIVACY);
                return;
            }
            if (i == 406) {
                callFailed(Instance.ERROR_LOCALIZED);
                return;
            }
            if (z21.a) {
                ug4.d("Error on phone.requestCall: " + tL_error);
            }
            callFailed();
            return;
        }
        this.privateCall = ((ojd) tLObject).phone_call;
        this.a_or_b = bArr;
        dispatchStateChanged(13);
        if (this.endCallAfterRequest) {
            hangUp();
            return;
        }
        if (this.pendingUpdates.size() > 0 && this.privateCall != null) {
            ArrayList<olc> arrayList = this.pendingUpdates;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                olc olcVar = arrayList.get(i2);
                i2++;
                onCallUpdated(olcVar);
            }
            this.pendingUpdates.clear();
        }
        emf emfVar = new emf(this, (byte) 21);
        this.timeoutRunnable = emfVar;
        nm.i3(emfVar, mk7.w1(this.currentAccount).e3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startRingtoneAndVibration$93(MediaPlayer mediaPlayer) {
        try {
            this.ringtonePlayer.start();
        } catch (Throwable th) {
            ug4.g(th, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startScreenCapture$60(int i) {
        this.mySource[1] = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startScreenCapture$61(y1d y1dVar) {
        if (this.tgVoip[1] != null) {
            long selfId = getSelfId();
            int size = y1dVar.updates.size();
            for (int i = 0; i < size; i++) {
                rvc rvcVar = y1dVar.updates.get(i);
                if (rvcVar instanceof cyc) {
                    cyc cycVar = (cyc) rvcVar;
                    if (cycVar.presentation) {
                        this.tgVoip[1].setJoinResponsePayload(cycVar.params.data);
                    }
                } else if (rvcVar instanceof fyc) {
                    fyc fycVar = (fyc) rvcVar;
                    int size2 = fycVar.participants.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                            u3c u3cVar = fycVar.participants.get(i2);
                            if (dc7.G1(u3cVar.peer) == selfId) {
                                v3c v3cVar = u3cVar.presentation;
                                if (v3cVar != null) {
                                    if ((v3cVar.flags & 2) != 0) {
                                        this.mySource[1] = v3cVar.audio_source;
                                    } else {
                                        int size3 = v3cVar.source_groups.size();
                                        for (int i3 = 0; i3 < size3; i3++) {
                                            w3c w3cVar = u3cVar.presentation.source_groups.get(i3);
                                            if (w3cVar.sources.size() > 0) {
                                                this.mySource[1] = w3cVar.sources.get(0).intValue();
                                            }
                                        }
                                    }
                                }
                            } else {
                                i2++;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startScreenCapture$62(TLRPC.TL_error tL_error) {
        dxb P0;
        if ("GROUPCALL_VIDEO_TOO_MUCH".equals(tL_error.text)) {
            this.groupCall.t();
            return;
        }
        if (!"JOIN_AS_PEER_INVALID".equals(tL_error.text)) {
            if ("GROUPCALL_SSRC_DUPLICATE_MUCH".equals(tL_error.text)) {
                createGroupInstance(1, false, false);
                return;
            } else {
                if (!"GROUPCALL_INVALID".equals(tL_error.text) || this.chat == null) {
                    return;
                }
                mk7.w1(this.currentAccount).h3(0, this.chat.id, true);
                return;
            }
        }
        if (this.chat != null && (P0 = mk7.w1(this.currentAccount).P0(this.chat.id)) != null) {
            boolean z = P0 instanceof yxb;
            int i = P0.flags;
            if (z) {
                P0.flags = i & (-32769);
            } else {
                P0.flags = i & (-67108865);
            }
            P0.groupcall_default_join_as = null;
            z26.B1 = null;
        }
        hangUp(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startScreenCapture$63(int i, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject == null) {
            nm.h3(new imf(this, tL_error, (byte) 1));
            return;
        }
        nm.h3(new gmf(this, i, (byte) 4));
        y1d y1dVar = (y1d) tLObject;
        nm.h3(new lkf(this, y1dVar, (byte) 3));
        mk7.w1(this.currentAccount).d4(y1dVar, false);
        startGroupCheckShortpoll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopScreenCapture$15(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            mk7.w1(this.currentAccount).d4((y1d) tLObject, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchToSpeaker$88(Boolean bool, Boolean bool2) {
        updateOutputGainControlState();
        ArrayList<StateListener> arrayList = this.stateListeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            StateListener stateListener = arrayList.get(i);
            i++;
            stateListener.onAudioSettingsChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$switchToSpeaker$89() {
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        if ((isBluetoothHeadsetConnected() && hasEarpiece()) || this.isHeadsetPlugged || isSpeakerphoneOn()) {
            return;
        }
        voipAudioManager.setSpeakerphoneOn(true);
        voipAudioManager.isBluetoothAndSpeakerOnAsync(new smf(this, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toggleSpeakerphoneOrShowRouteSheet$90(DialogInterface dialogInterface, int i) {
        if (getSharedInstance() == null) {
            return;
        }
        setAudioOutput(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$toggleSpeakerphoneOrShowRouteSheet$91(dz0 dz0Var, Integer num, DialogInterface dialogInterface) {
        for (int i = 0; i < dz0Var.y0.size(); i++) {
            int i2 = yle.d5;
            dz0Var.t0(i, yle.v0(null, i2, false), yle.v0(null, i2, false));
        }
        if (num != null) {
            int v0 = yle.v0(null, yle.e5, false);
            dz0Var.t0(num.intValue(), v0, v0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toggleSpeakerphoneOrShowRouteSheet$92(Boolean bool, Boolean bool2) {
        updateOutputGainControlState();
        ArrayList<StateListener> arrayList = this.stateListeners;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            StateListener stateListener = arrayList.get(i);
            i++;
            stateListener.onAudioSettingsChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateBluetoothHeadsetState$110(VoipAudioManager voipAudioManager) {
        try {
            voipAudioManager.startBluetooth();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateConnectionState$78(int i) {
        if (this.switchingStreamTimeoutRunnable == null) {
            return;
        }
        this.switchingStream = false;
        lambda$createGroupInstance$75(i, 0, true);
        this.switchingStreamTimeoutRunnable = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateConnectionState$79() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
        }
        this.spPlayId = this.soundPool.play(this.spVoiceChatConnecting, 1.0f, 1.0f, 0, -1, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateConnectionState$80() {
        int i = this.spPlayId;
        if (i != 0) {
            this.soundPool.stop(i);
            this.spPlayId = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$updateServerConfig$104(SharedPreferences sharedPreferences, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error == null) {
            String str = ((d0c) tLObject).data;
            Instance.setGlobalServerConfig(str);
            sharedPreferences.edit().putString("voip_server_config", str).commit();
        }
    }

    private void loadResources() {
        CallAudioDevice.setPlayoutUsage(2);
        Utilities.e.b(new emf(this, (byte) 19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onBroadcastStateChanged, reason: merged with bridge method [inline-methods] */
    public void lambda$createGroupInstance$76(boolean z, boolean z2) {
        oe2 oe2Var;
        if (z2 || isRtmpStreamCall()) {
            return;
        }
        if (!z) {
            stopBroadcastListenerSession();
            return;
        }
        NativeInstance nativeInstance = this.tgVoip[0];
        if (this.broadcastListenerSession != null || nativeInstance == null || (oe2Var = this.groupCall) == null) {
            return;
        }
        y11 y11Var = new y11(this.currentAccount, oe2Var.h(oe2Var.a), getStreamDatacenterId(), nativeInstance, new ue8((Object) this, (Object) oe2Var, (Object) nativeInstance, (byte) 21));
        this.broadcastListenerSession = y11Var;
        byte b = 6;
        y11Var.b.post(new s9f(y11Var, org.telegram.messenger.a.o(), b));
        updateBroadcastVideoRequests();
        y11 y11Var2 = this.broadcastListenerSession;
        Handler handler = y11Var2.b;
        p11 p11Var = y11Var2.d;
        Objects.requireNonNull(p11Var);
        handler.post(new y01(p11Var, b));
    }

    private void onTgVoipStop(Instance.FinalState finalState) {
        if (this.user == null || this.privateCall == null || finalState == null) {
            return;
        }
        if (TextUtils.isEmpty(finalState.debugLog)) {
            try {
                finalState.debugLog = getStringFromFile(ulf.e(String.valueOf(this.privateCall.id)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        mk7 w1 = mk7.w1(this.currentAccount);
        VoIPDebugToSend voIPDebugToSend = w1.k1;
        if (voIPDebugToSend == null) {
            voIPDebugToSend = new VoIPDebugToSend(this.currentAccount);
            w1.k1 = voIPDebugToSend;
        }
        VoIPDebugToSend voIPDebugToSend2 = voIPDebugToSend;
        olc olcVar = this.privateCall;
        voIPDebugToSend2.push(olcVar.id, olcVar.access_hash, finalState, this.lastLogFilePath);
        this.lastLogFilePath = null;
        boolean z = this.needSendDebugLog;
        if (z) {
            w1.k1.done(this.privateCall.id, z);
            this.needSendDebugLog = false;
        }
    }

    private void processAcceptedCall() {
        byte[] bArr;
        dispatchStateChanged(12);
        cn7 c0 = cn7.c0(this.currentAccount);
        c0.K();
        BigInteger bigInteger = new BigInteger(1, c0.y);
        BigInteger bigInteger2 = new BigInteger(1, this.privateCall.g_b);
        if (!Utilities.x(bigInteger2, bigInteger)) {
            if (z21.a) {
                ug4.l("stopping VoIP service, bad Ga and Gb");
            }
            callFailed();
            return;
        }
        byte[] byteArray = bigInteger2.modPow(new BigInteger(1, this.a_or_b), bigInteger).toByteArray();
        if (byteArray.length <= 256) {
            if (byteArray.length < 256) {
                bArr = new byte[256];
                System.arraycopy(byteArray, 0, bArr, 256 - byteArray.length, byteArray.length);
                for (int i = 0; i < 256 - byteArray.length; i++) {
                    bArr[i] = 0;
                }
            }
            byte[] n = Utilities.n(byteArray);
            byte[] bArr2 = new byte[8];
            System.arraycopy(n, n.length - 8, bArr2, 0, 8);
            long g = Utilities.g(bArr2);
            this.authKey = byteArray;
            this.keyFingerprint = g;
            jae jaeVar = new jae();
            jaeVar.g_a = this.g_a;
            jaeVar.key_fingerprint = g;
            u8c u8cVar = new u8c();
            jaeVar.peer = u8cVar;
            olc olcVar = this.privateCall;
            u8cVar.id = olcVar.id;
            u8cVar.access_hash = olcVar.access_hash;
            vlc vlcVar = new vlc();
            jaeVar.protocol = vlcVar;
            vlcVar.max_layer = Instance.getConnectionMaxLayer();
            ulc ulcVar = jaeVar.protocol;
            ulcVar.min_layer = 65;
            ulcVar.udp_reflector = true;
            ulcVar.udp_p2p = true;
            Collections.addAll(ulcVar.library_versions, NativeInstance.getAllVersions());
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(jaeVar, new mmf(this, (byte) 4));
        }
        bArr = new byte[256];
        System.arraycopy(byteArray, byteArray.length - 256, bArr, 0, 256);
        byteArray = bArr;
        byte[] n2 = Utilities.n(byteArray);
        byte[] bArr22 = new byte[8];
        System.arraycopy(n2, n2.length - 8, bArr22, 0, 8);
        long g2 = Utilities.g(bArr22);
        this.authKey = byteArray;
        this.keyFingerprint = g2;
        jae jaeVar2 = new jae();
        jaeVar2.g_a = this.g_a;
        jaeVar2.key_fingerprint = g2;
        u8c u8cVar2 = new u8c();
        jaeVar2.peer = u8cVar2;
        olc olcVar2 = this.privateCall;
        u8cVar2.id = olcVar2.id;
        u8cVar2.access_hash = olcVar2.access_hash;
        vlc vlcVar2 = new vlc();
        jaeVar2.protocol = vlcVar2;
        vlcVar2.max_layer = Instance.getConnectionMaxLayer();
        ulc ulcVar2 = jaeVar2.protocol;
        ulcVar2.min_layer = 65;
        ulcVar2.udp_reflector = true;
        ulcVar2.udp_p2p = true;
        Collections.addAll(ulcVar2.library_versions, NativeInstance.getAllVersions());
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(jaeVar2, new mmf(this, (byte) 4));
    }

    private void releaseRtmpStreamPlayer() {
        p1a p1aVar = this.rtmpStreamPlayer;
        if (p1aVar != null) {
            q1a q1aVar = this.rtmpStreamVideoSinks;
            zff zffVar = q1aVar != null ? new zff(q1aVar, (byte) 14) : null;
            if (!p1aVar.b.post(new i1a(p1aVar, zffVar, (byte) 1)) && zffVar != null) {
                zffVar.run();
            }
            this.rtmpStreamPlayer = null;
            this.rtmpStreamVideoSinks = null;
        }
        this.rtmpStreamPlayerStarted = false;
        this.rtmpStreamRejoining = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeIncomingVideoOutput(ProxyVideoSink proxyVideoSink) {
        if (proxyVideoSink.nativeInstance == RTMP_STREAM_OUTPUT) {
            q1a q1aVar = this.rtmpStreamVideoSinks;
            if (q1aVar != null) {
                q1aVar.a.remove(proxyVideoSink);
            }
        } else {
            NativeInstance nativeInstance = this.tgVoip[0];
            if (nativeInstance != null) {
                nativeInstance.removeIncomingVideoOutput(proxyVideoSink.nativeInstance);
            }
        }
        nm.h3(new emf(this, (byte) 17));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00da  */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void showIncomingNotification(String str, TLObject tLObject, boolean z, int i) {
        int i2;
        int i3;
        Notification notification;
        boolean z2;
        Intent intent = new Intent(this, (Class<?>) LaunchActivity.class);
        intent.setAction("voip");
        Notification.Builder contentIntent = new Notification.Builder(this).setContentTitle(z ? fj6.M0(2131742707, null) : fj6.M0(2131742710, null)).setSmallIcon(R.drawable.call).setContentIntent(PendingIntent.getActivity(this, 0, intent, 33554432));
        if (Build.VERSION.SDK_INT >= 26) {
            SharedPreferences h1 = mk7.h1();
            int i4 = h1.getInt("calls_notification_channel", 0);
            NotificationManager notificationManager = (NotificationManager) getSystemService("notification");
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("incoming_calls2" + i4);
            if (notificationChannel != null) {
                notificationManager.deleteNotificationChannel(notificationChannel.getId());
            }
            NotificationChannel notificationChannel2 = notificationManager.getNotificationChannel("incoming_calls3" + i4);
            if (notificationChannel2 != null) {
                notificationManager.deleteNotificationChannel(notificationChannel2.getId());
            }
            NotificationChannel notificationChannel3 = notificationManager.getNotificationChannel("incoming_calls4" + i4);
            if (notificationChannel3 != null) {
                if (notificationChannel3.getImportance() < 4 || notificationChannel3.getSound() != null) {
                    if (z21.a) {
                        ug4.b("User messed up the notification channel; deleting it and creating a proper one");
                    }
                    notificationManager.deleteNotificationChannel("incoming_calls4" + i4);
                    i4++;
                    h1.edit().putInt("calls_notification_channel", i4).commit();
                } else {
                    z2 = false;
                    if (z2) {
                        AudioAttributes build = new AudioAttributes.Builder().setContentType(4).setLegacyStreamType(2).setUsage(2).build();
                        ml.g();
                        NotificationChannel notificationChannel4 = new NotificationChannel(mob.j(i4, "incoming_calls4"), fj6.M0(2131748845, null), 4);
                        try {
                            notificationChannel4.setSound(null, build);
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        notificationChannel4.setDescription(fj6.M0(2131748844, null));
                        notificationChannel4.enableVibration(false);
                        notificationChannel4.enableLights(false);
                        notificationChannel4.setBypassDnd(true);
                        try {
                            notificationManager.createNotificationChannel(notificationChannel4);
                        } catch (Exception e2) {
                            ug4.g(e2, true);
                            stopSelf();
                            return;
                        }
                    }
                    contentIntent.setChannelId("incoming_calls4" + i4);
                }
            }
            z2 = true;
            if (z2) {
            }
            contentIntent.setChannelId("incoming_calls4" + i4);
        } else {
            contentIntent.setSound(null);
        }
        Intent intent2 = new Intent(this, (Class<?>) VoIPActionsReceiver.class);
        intent2.setAction(getPackageName() + ".DECLINE_CALL");
        intent2.putExtra("call_id", getCallID());
        String M0 = fj6.M0(2131742828, null);
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 24 || i5 >= 31) {
            i2 = 0;
        } else {
            SpannableString spannableString = new SpannableString(M0);
            i2 = 0;
            spannableString.setSpan(new ForegroundColorSpan(-769226), 0, spannableString.length(), 0);
            M0 = spannableString;
        }
        PendingIntent broadcast = PendingIntent.getBroadcast(this, i2, intent2, 301989888);
        Intent intent3 = new Intent(this, (Class<?>) VoIPActionsReceiver.class);
        intent3.setAction(getPackageName() + ".ANSWER_CALL");
        String str2 = M0;
        intent3.putExtra("call_id", getCallID());
        String M02 = fj6.M0(2131742914, null);
        if (i5 < 24 || i5 >= 31) {
            i3 = 0;
        } else {
            SpannableString spannableString2 = new SpannableString(M02);
            i3 = 0;
            spannableString2.setSpan(new ForegroundColorSpan(-16733696), 0, spannableString2.length(), 0);
            M02 = spannableString2;
        }
        PendingIntent broadcast2 = PendingIntent.getBroadcast(this, i3, intent3, 301989888);
        contentIntent.setPriority(2);
        contentIntent.setShowWhen(i3);
        contentIntent.setColor(-13851168);
        contentIntent.setVibrate(new long[i3]);
        contentIntent.setCategory("call");
        contentIntent.setFullScreenIntent(PendingIntent.getActivity(this, i3, intent, 33554432), true);
        if (tLObject instanceof k2d) {
            k2d k2dVar = (k2d) tLObject;
            if (!TextUtils.isEmpty(k2dVar.phone)) {
                contentIntent.addPerson("tel:" + k2dVar.phone);
            }
        }
        if (i5 >= 31) {
            Bitmap roundAvatarBitmap = getRoundAvatarBitmap(this, this.currentAccount, tLObject);
            String p = jx2.p(tLObject);
            if (TextUtils.isEmpty(p)) {
                p = "___";
            }
            contentIntent.setStyle(Notification.CallStyle.forIncomingCall(gb5.a().setName(p).setIcon(Icon.createWithAdaptiveBitmap(roundAvatarBitmap)).build(), broadcast, broadcast2));
            notification = contentIntent.build();
        } else {
            contentIntent.addAction(R.drawable.ic_call_end_white_24dp, str2, broadcast);
            contentIntent.addAction(R.drawable.call, M02, broadcast2);
            contentIntent.setContentText(str);
            RemoteViews remoteViews = new RemoteViews(getPackageName(), fj6.a0 ? R.layout.call_notification_rtl : R.layout.call_notification);
            remoteViews.setTextViewText(R.id.name, str);
            remoteViews.setViewVisibility(R.id.subtitle, 8);
            if (t9f.c() > 1) {
                k2d f = t9f.h(this.currentAccount).f();
                remoteViews.setTextViewText(R.id.title, z ? fj6.a0("VoipInVideoCallBrandingWithName", null, 2131742706, jx2.m(0, f.first_name, f.last_name)) : fj6.a0("VoipInCallBrandingWithName", null, 2131742709, jx2.m(0, f.first_name, f.last_name)));
            } else {
                remoteViews.setTextViewText(R.id.title, fj6.M0(z ? 2131742707 : 2131742710, null));
            }
            Bitmap roundAvatarBitmap2 = getRoundAvatarBitmap(this, this.currentAccount, tLObject);
            remoteViews.setTextViewText(R.id.answer_text, fj6.M0(2131742914, null));
            remoteViews.setTextViewText(R.id.decline_text, fj6.M0(2131742828, null));
            remoteViews.setImageViewBitmap(R.id.photo, roundAvatarBitmap2);
            remoteViews.setOnClickPendingIntent(R.id.answer_btn, broadcast2);
            remoteViews.setOnClickPendingIntent(R.id.decline_btn, broadcast);
            contentIntent.setLargeIcon(roundAvatarBitmap2);
            notification = contentIntent.getNotification();
            notification.bigContentView = remoteViews;
            notification.headsUpContentView = remoteViews;
        }
        this.foregroundStarted = true;
        if (i5 >= 33) {
            this.foregroundId = 202;
            this.foregroundNotification = notification;
            int currentForegroundType = getCurrentForegroundType();
            this.lastForegroundType = currentForegroundType;
            startForeground(202, notification, currentForegroundType);
        } else {
            this.foregroundId = 202;
            this.foregroundNotification = notification;
            startForeground(202, notification);
        }
        startRingtoneAndVibration();
    }

    private void showNotification(String str, Bitmap bitmap) {
        Intent action = new Intent(this, (Class<?>) LaunchActivity.class).setAction(this.groupCall != null ? "voip_chat" : "voip");
        if (this.groupCall != null) {
            action.putExtra("currentAccount", this.currentAccount);
        }
        Notification.Builder contentIntent = new Notification.Builder(this).setContentText(str).setContentIntent(PendingIntent.getActivity(this, 50, action, 33554432));
        boolean isConference = isConference();
        int i = R.drawable.voicechat_active;
        if (isConference) {
            contentIntent.setContentTitle(fj6.M0(2131742836, null));
            if (isMicMute()) {
                i = R.drawable.voicechat_muted;
            }
            contentIntent.setSmallIcon(i);
        } else if (this.groupCall != null) {
            contentIntent.setContentTitle(fj6.M0(qe2.W(this.chat) ? 2131742705 : 2131742629, null));
            if (isMicMute()) {
                i = R.drawable.voicechat_muted;
            }
            contentIntent.setSmallIcon(i);
        } else {
            contentIntent.setContentTitle(fj6.M0(2131742675, null));
            contentIntent.setSmallIcon(R.drawable.call);
            contentIntent.setOngoing(true);
        }
        Intent intent = new Intent(this, (Class<?>) VoIPActionsReceiver.class);
        intent.setAction(getPackageName() + ".END_CALL");
        if (isConference()) {
            contentIntent.addAction(R.drawable.ic_call_end_white_24dp, fj6.M0(2131742833, null), PendingIntent.getBroadcast(this, 0, intent, 167772160));
        } else if (this.groupCall != null) {
            contentIntent.addAction(R.drawable.ic_call_end_white_24dp, fj6.M0(qe2.W(this.chat) ? 2131742881 : 2131742771, null), PendingIntent.getBroadcast(this, 0, intent, 167772160));
        } else {
            contentIntent.addAction(R.drawable.ic_call_end_white_24dp, fj6.M0(2131742822, null), PendingIntent.getBroadcast(this, 0, intent, 167772160));
        }
        contentIntent.setPriority(2);
        contentIntent.setShowWhen(false);
        if (Build.VERSION.SDK_INT >= 26) {
            contentIntent.setColor(-14143951);
            contentIntent.setColorized(true);
            dz7.c();
            contentIntent.setChannelId(dz7.n0);
        } else {
            contentIntent.setColor(-13851168);
        }
        if (!isConference() && bitmap != null) {
            contentIntent.setLargeIcon(bitmap);
        }
        try {
            if (this.foregroundStarted && this.foregroundId != 201) {
                try {
                    stopForeground(true);
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
            this.foregroundStarted = true;
            if (Build.VERSION.SDK_INT < 33) {
                this.foregroundId = 201;
                Notification notification = contentIntent.getNotification();
                this.foregroundNotification = notification;
                startForeground(201, notification);
                return;
            }
            this.foregroundId = 201;
            Notification notification2 = contentIntent.getNotification();
            this.foregroundNotification = notification2;
            int currentForegroundType = getCurrentForegroundType();
            this.lastForegroundType = currentForegroundType;
            startForeground(201, notification2, currentForegroundType);
        } catch (Exception e2) {
            if (bitmap == null || !(e2 instanceof IllegalArgumentException)) {
                return;
            }
            showNotification(str, null);
        }
    }

    private void startConferenceGroupCall(boolean z, int i, String str, boolean z2) {
        if (sharedInstance == this) {
            if (this.groupCallPeer == null) {
                this.groupCallPeer = mk7.q1(t9f.h(this.currentAccount).f());
            }
            if (z) {
                j5 a = j5.a(this.currentAccount);
                this.conference = new ConferenceCall(this.currentAccount, t9f.h(a.a).e()) { // from class: org.telegram.messenger.voip.VoIPService.7
                    @Override // org.telegram.messenger.voip.ConferenceCall
                    public void gotCallId(long j) {
                        for (int i2 = 0; i2 < 2; i2++) {
                            if (VoIPService.this.tgVoip[i2] != null) {
                                VoIPService.this.tgVoip[i2].setConferenceCallId(j);
                            }
                        }
                    }
                };
                this.chat = null;
                oe2 oe2Var = new oe2();
                this.groupCall = oe2Var;
                oe2Var.b = new a4c();
                oe2 oe2Var2 = this.groupCall;
                r3c r3cVar = oe2Var2.b;
                r3cVar.participants_count = 0;
                r3cVar.version = 1;
                r3cVar.can_start_video = true;
                r3cVar.can_change_join_muted = true;
                r3cVar.rtmp_stream = this.isRtmpStream;
                oe2Var2.c = 0L;
                oe2Var2.C = j5.a(this.currentAccount);
                this.groupCall.y(this.groupCallPeer);
                this.groupCall.f();
                dispatchStateChanged(6);
                kae kaeVar = new kae();
                kaeVar.random_id = Utilities.b.nextInt();
                this.groupCallBottomSheetLatch = new CountDownLatch(1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(kaeVar, new jmf(this, a, (byte) 2), 65536);
                return;
            }
            if (this.conference == null) {
                int i2 = this.currentAccount;
                ConferenceCall conferenceCall = new ConferenceCall(i2, t9f.h(i2).e()) { // from class: org.telegram.messenger.voip.VoIPService.8
                    @Override // org.telegram.messenger.voip.ConferenceCall
                    public void gotCallId(long j) {
                        for (int i3 = 0; i3 < 2; i3++) {
                            if (VoIPService.this.tgVoip[i3] != null) {
                                VoIPService.this.tgVoip[i3].setConferenceCallId(j);
                            }
                        }
                    }
                };
                this.conference = conferenceCall;
                conferenceCall.inputGroupCall = this.joinConference;
            }
            if (this.groupCall == null) {
                oe2 oe2Var3 = new oe2();
                this.groupCall = oe2Var3;
                oe2Var3.a = true;
                oe2Var3.b = new a4c();
                r3c r3cVar2 = this.groupCall.b;
                r3cVar2.participants_count = 0;
                r3cVar2.version = 1;
                r3cVar2.can_start_video = true;
                r3cVar2.can_change_join_muted = true;
                r3cVar2.rtmp_stream = this.isRtmpStream;
                if (this.joinConference instanceof b7c) {
                    r3cVar2.invite_link = "https://t.me/call/" + this.joinConference.slug;
                }
                oe2 oe2Var4 = this.groupCall;
                oe2Var4.c = 0L;
                oe2Var4.C = j5.a(this.currentAccount);
                this.groupCall.y(this.groupCallPeer);
                this.groupCall.f();
                r3c r3cVar3 = this.joinConferenceCall;
                if (r3cVar3 != null) {
                    this.conference.groupCall = r3cVar3;
                    this.groupCall.w(j5.a(this.currentAccount), this.joinConferenceCall);
                    this.joinConferenceCall = null;
                }
            }
            if (this.conference.groupCall == null) {
                vae vaeVar = new vae();
                vaeVar.call = this.joinConference;
                vaeVar.limit = 10;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(vaeVar, new zi7((Object) this, i, (Object) str, (byte) 13));
                return;
            }
            if (str != null) {
                if (getSharedInstance() != null) {
                    if (this.groupCall == null && this.conference == null) {
                        return;
                    }
                    dispatchStateChanged(1);
                    if (z21.a) {
                        ug4.b("initital source = " + i);
                    }
                    tt1 tt1Var = new tt1((Object) this, (Object) str, i, z, (byte) 11);
                    if (z2) {
                        this.conference.reset();
                    }
                    this.conference.requestLastBlock(new lkf(this, tt1Var, (byte) 5));
                    return;
                }
                return;
            }
            configureDeviceForCall();
            showNotification();
            nm.h3(new uua((byte) 18));
            if (this.convertingVoip != null && this.isPrivateScreencast) {
                long[] jArr = this.captureDevice;
                jArr[1] = jArr[0];
                jArr[0] = 0;
                setVideoState(true, this.videoState[0]);
                setVideoState(false, 0);
                this.videoState[0] = 0;
            }
            createFirstGroupInstance();
            long[] jArr2 = this.inviteUsers;
            if (jArr2 != null) {
                for (long j : jArr2) {
                    this.groupCall.a(j);
                }
            }
            jlf jlfVar = jlf.p1;
            if (jlfVar != null) {
                jlfVar.d();
            }
            og5.O0(LaunchActivity.N1, j5.a(t9f.w0), null, null, false, null);
        }
    }

    private void startConnectingSound() {
        Utilities.e.b(new emf(this, (byte) 29));
    }

    private void startGroupCall(int i, String str, boolean z) {
        if (sharedInstance == this) {
            byte b = 2;
            if (this.createGroupCall) {
                oe2 oe2Var = new oe2();
                this.groupCall = oe2Var;
                oe2Var.b = new a4c();
                oe2 oe2Var2 = this.groupCall;
                r3c r3cVar = oe2Var2.b;
                r3cVar.participants_count = 0;
                r3cVar.version = 1;
                r3cVar.can_start_video = true;
                r3cVar.can_change_join_muted = true;
                r3cVar.rtmp_stream = this.isRtmpStream;
                oe2Var2.c = this.chat.id;
                oe2Var2.C = j5.a(this.currentAccount);
                this.groupCall.y(this.groupCallPeer);
                this.groupCall.f();
                dispatchStateChanged(6);
                lae laeVar = new lae();
                laeVar.peer = mk7.o1(this.chat);
                laeVar.random_id = Utilities.b.nextInt();
                int i2 = this.scheduleDate;
                if (i2 != 0) {
                    laeVar.schedule_date = i2;
                    laeVar.flags |= 2;
                }
                laeVar.rtmp_stream = this.isRtmpStream;
                this.groupCallBottomSheetLatch = new CountDownLatch(1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(laeVar, new mmf(this, (byte) 5), 65536);
                this.createGroupCall = false;
                return;
            }
            if (str == null) {
                if (this.groupCall == null && this.chat != null) {
                    oe2 i1 = mk7.w1(this.currentAccount).i1(this.chat.id, false, null);
                    this.groupCall = i1;
                    if (i1 != null) {
                        i1.y(this.groupCallPeer);
                    }
                }
                configureDeviceForCall();
                showNotification();
                nm.h3(new uua((byte) 20));
                createFirstGroupInstance();
                return;
            }
            if (getSharedInstance() == null || this.groupCall == null) {
                return;
            }
            dispatchStateChanged(1);
            if (z21.a) {
                ug4.b("initital source = " + i);
            }
            ebe ebeVar = new ebe();
            ebeVar.muted = this.micMute;
            ebeVar.video_stopped = this.videoState[0] != 2;
            oe2 oe2Var3 = this.groupCall;
            ebeVar.call = oe2Var3.h(oe2Var3.a);
            d0c d0cVar = new d0c();
            ebeVar.params = d0cVar;
            d0cVar.data = str;
            if (!TextUtils.isEmpty(this.joinHash)) {
                ebeVar.invite_hash = this.joinHash;
                ebeVar.flags |= 2;
            }
            g8c g8cVar = this.groupCallPeer;
            if (g8cVar != null) {
                ebeVar.join_as = g8cVar;
            } else {
                q8c q8cVar = new q8c();
                ebeVar.join_as = q8cVar;
                q8cVar.user_id = t9f.h(j5.a(this.currentAccount).a).e();
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(ebeVar, new ie5(this, i, z, b));
        }
    }

    private void startGroupCheckShortpoll() {
        oe2 oe2Var;
        r3c r3cVar;
        if (this.shortPollRunnable != null || sharedInstance == null || (oe2Var = this.groupCall) == null) {
            return;
        }
        int[] iArr = this.mySource;
        if (iArr[0] == 0 && iArr[1] == 0 && ((r3cVar = oe2Var.b) == null || !r3cVar.rtmp_stream)) {
            return;
        }
        emf emfVar = new emf(this, (byte) 27);
        this.shortPollRunnable = emfVar;
        nm.i3(emfVar, 4000L);
    }

    private void startOutgoingCall() {
        CallConnection callConnection;
        if (USE_CONNECTION_SERVICE && (callConnection = this.systemCallConnection) != null) {
            callConnection.setDialing();
        }
        configureDeviceForCall();
        showNotification();
        startConnectingSound();
        dispatchStateChanged(14);
        nm.h3(new uua((byte) 19));
        Utilities.b.nextBytes(new byte[256]);
        t0e t0eVar = new t0e();
        t0eVar.random_length = 256;
        cn7 c0 = cn7.c0(this.currentAccount);
        c0.K();
        t0eVar.version = c0.x;
        this.callReqId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(t0eVar, new umf(this, c0, (byte) 0), 65536);
    }

    private void startRatingActivity() {
        try {
            PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) VoIPFeedbackActivity.class).putExtra("call_id", this.privateCall.id).putExtra("call_access_hash", this.privateCall.access_hash).putExtra("call_video", this.privateCall.video).putExtra("account", this.currentAccount).addFlags(805306368), 33554432).send();
        } catch (Exception e) {
            if (z21.a) {
                ug4.e("Error starting incall activity", e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRinging() {
        CallConnection callConnection;
        if (this.currentState != 15) {
            if (USE_CONNECTION_SERVICE && (callConnection = this.systemCallConnection) != null) {
                callConnection.setRinging();
            }
            if (z21.a) {
                nu8.r(this.privateCall.id, new StringBuilder("starting ringing for call "));
            }
            dispatchStateChanged(15);
            boolean z = this.notificationsDisabled;
            k2d k2dVar = this.user;
            if (!z) {
                showIncomingNotification(jx2.m(0, k2dVar.first_name, k2dVar.last_name), this.user, this.privateCall.video, 0);
                if (z21.a) {
                    ug4.b("Showing incoming call notification");
                    return;
                }
                return;
            }
            startRingtoneAndVibration(k2dVar.id);
            if (z21.a) {
                ug4.b("Starting incall activity for incoming call");
            }
            try {
                PendingIntent.getActivity(this, 12345, new Intent(this, (Class<?>) LaunchActivity.class).setAction("voip"), 33554432).send();
            } catch (Exception e) {
                if (z21.a) {
                    ug4.e("Error starting incall activity", e);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ea A[Catch: all -> 0x0144, TryCatch #0 {, blocks: (B:8:0x0027, B:10:0x002b, B:13:0x002d, B:16:0x004b, B:18:0x0054, B:21:0x005d, B:25:0x0060, B:27:0x0072, B:29:0x008b, B:31:0x00a9, B:32:0x00d8, B:34:0x00ea, B:38:0x0106, B:40:0x010c, B:42:0x011a, B:45:0x0131, B:46:0x0140, B:53:0x0114, B:55:0x00fb, B:57:0x0090, B:59:0x0094, B:61:0x009e, B:62:0x00a4, B:63:0x0083, B:65:0x00cc, B:67:0x00d3), top: B:7:0x0027, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fb A[Catch: all -> 0x0144, TryCatch #0 {, blocks: (B:8:0x0027, B:10:0x002b, B:13:0x002d, B:16:0x004b, B:18:0x0054, B:21:0x005d, B:25:0x0060, B:27:0x0072, B:29:0x008b, B:31:0x00a9, B:32:0x00d8, B:34:0x00ea, B:38:0x0106, B:40:0x010c, B:42:0x011a, B:45:0x0131, B:46:0x0140, B:53:0x0114, B:55:0x00fb, B:57:0x0090, B:59:0x0094, B:61:0x009e, B:62:0x00a4, B:63:0x0083, B:65:0x00cc, B:67:0x00d3), top: B:7:0x0027, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void startRingtoneAndVibration(long j) {
        int i;
        String string;
        Uri parse;
        boolean z;
        SharedPreferences sharedPreferences = mk7.w1(this.currentAccount).c4;
        AudioManager audioManager = (AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        if (audioManager.getRingerMode() == 0 || this.ringtonePlayer != null) {
            return;
        }
        synchronized (sync) {
            if (this.ringtonePlayer != null) {
                return;
            }
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.ringtonePlayer = mediaPlayer;
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: pmf
                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(MediaPlayer mediaPlayer2) {
                    VoIPService.this.lambda$startRingtoneAndVibration$93(mediaPlayer2);
                }
            });
            this.ringtonePlayer.setLooping(true);
            int i2 = this.isHeadsetPlugged ? 0 : 2;
            this.ringtonePlayer.setAudioStreamType(i2);
            if (!USE_CONNECTION_SERVICE) {
                this.hasAudioFocus = audioManager.requestAudioFocus(this, i2, 2) == 1;
            }
            try {
                if (sharedPreferences.getBoolean("custom_" + j, false)) {
                    string = sharedPreferences.getString("ringtone_path_" + j, null);
                } else {
                    string = sharedPreferences.getString("CallsRingtonePath", null);
                }
            } catch (Exception e) {
                ug4.g(e, true);
                MediaPlayer mediaPlayer2 = this.ringtonePlayer;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.release();
                    this.ringtonePlayer = null;
                }
            }
            if (string == null) {
                parse = RingtoneManager.getDefaultUri(1);
            } else {
                Uri uri = Settings.System.DEFAULT_RINGTONE_URI;
                if (uri == null || !string.equalsIgnoreCase(uri.getPath())) {
                    parse = Uri.parse(string);
                    z = false;
                    ug4.b("start ringtone with " + z + " " + parse);
                    this.ringtonePlayer.setDataSource(this, parse);
                    this.ringtonePlayer.prepareAsync();
                    if (sharedPreferences.getBoolean("custom_" + j, false)) {
                        i = sharedPreferences.getInt("vibrate_calls", 0);
                    } else {
                        i = sharedPreferences.getInt("calls_vibrate_" + j, 0);
                    }
                    if ((i != 2 && i != 4 && (audioManager.getRingerMode() == 1 || audioManager.getRingerMode() == 2)) || (i == 4 && audioManager.getRingerMode() == 1)) {
                        Vibrator vibrator = (Vibrator) getSystemService("vibrator");
                        this.vibrator = vibrator;
                        vibrator.vibrate(new long[]{0, i == 1 ? 350L : i == 3 ? 1400L : 700L, 500}, 0);
                    }
                }
                parse = RingtoneManager.getDefaultUri(1);
            }
            z = true;
            ug4.b("start ringtone with " + z + " " + parse);
            this.ringtonePlayer.setDataSource(this, parse);
            this.ringtonePlayer.prepareAsync();
            if (sharedPreferences.getBoolean("custom_" + j, false)) {
            }
            if (i != 2) {
                Vibrator vibrator2 = (Vibrator) getSystemService("vibrator");
                this.vibrator = vibrator2;
                vibrator2.vibrate(new long[]{0, i == 1 ? 350L : i == 3 ? 1400L : 700L, 500}, 0);
            }
            Vibrator vibrator22 = (Vibrator) getSystemService("vibrator");
            this.vibrator = vibrator22;
            vibrator22.vibrate(new long[]{0, i == 1 ? 350L : i == 3 ? 1400L : 700L, 500}, 0);
        }
    }

    private void startRtmpStreamPlayer() {
        p1a rtmpStreamPlayer = getRtmpStreamPlayer();
        if (rtmpStreamPlayer != null) {
            Handler handler = rtmpStreamPlayer.b;
            if (!this.rtmpStreamPlayerStarted) {
                this.rtmpStreamPlayerStarted = true;
                handler.post(new k0a(rtmpStreamPlayer, (byte) 3));
            } else if (this.rtmpStreamRejoining) {
                this.rtmpStreamRejoining = false;
                p11 p11Var = rtmpStreamPlayer.e;
                Objects.requireNonNull(p11Var);
                handler.post(new y01(p11Var, (byte) 7));
            }
        }
    }

    private void startScreenCapture(int i, String str) {
        if (getSharedInstance() == null || this.groupCall == null) {
            return;
        }
        this.mySource[1] = 0;
        fbe fbeVar = new fbe();
        oe2 oe2Var = this.groupCall;
        fbeVar.call = oe2Var.h(oe2Var.a);
        d0c d0cVar = new d0c();
        fbeVar.params = d0cVar;
        d0cVar.data = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(fbeVar, new j32(this, i, (byte) 9));
    }

    private void stopBroadcastListenerSession() {
        y11 y11Var = this.broadcastListenerSession;
        if (y11Var != null) {
            y11Var.k();
            this.broadcastListenerSession = null;
        }
        this.broadcastListenerRejoining = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBluetoothHeadsetState(boolean z) {
        if (z != this.isBtHeadsetConnected) {
            if (z21.a) {
                ug4.b("updateBluetoothHeadsetState: " + z);
            }
            this.isBtHeadsetConnected = z;
            AudioManager audioManager = (AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            int i = 0;
            if (!z || isRinging() || this.currentState == 0) {
                this.bluetoothScoActive = false;
                this.bluetoothScoConnecting = false;
                voipAudioManager.setBluetoothOn(false);
            } else if (this.bluetoothScoActive) {
                if (z21.a) {
                    ug4.b("SCO already active, setting audio routing");
                }
                if (!hasRtmpStream()) {
                    audioManager.setSpeakerphoneOn(false);
                    voipAudioManager.setBluetoothOn(true);
                }
            } else {
                if (z21.a) {
                    ug4.b("startBluetoothSco");
                }
                if (!hasRtmpStream()) {
                    this.needSwitchToBluetoothAfterScoActivates = true;
                    nm.i3(new zff(voipAudioManager, (byte) 15), 500L);
                }
            }
            ArrayList<StateListener> arrayList = this.stateListeners;
            int size = arrayList.size();
            while (i < size) {
                StateListener stateListener = arrayList.get(i);
                i++;
                stateListener.onAudioSettingsChanged();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBroadcastVideoRequests() {
        if (this.broadcastListenerSession == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (String str : this.remoteSinks.keySet()) {
            if (!"unified".equals(str)) {
                Integer num = this.broadcastVideoCeilings.get(str);
                arrayList.add(new m11(str, num != null ? num.intValue() : 1));
            }
        }
        y11 y11Var = this.broadcastListenerSession;
        y11Var.getClass();
        y11Var.b.post(new j20(y11Var, new ArrayList(arrayList), (byte) 28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: updateConnectionState, reason: merged with bridge method [inline-methods] */
    public void lambda$createGroupInstance$75(int i, int i2, boolean z) {
        if (i == 0) {
            byte b = 5;
            byte b2 = 1;
            dispatchStateChanged((i2 == 1 || this.switchingStream) ? 3 : 5);
            if (this.switchingStream && (i2 == 0 || (i2 == 1 && z))) {
                gmf gmfVar = new gmf(this, i, b);
                this.switchingStreamTimeoutRunnable = gmfVar;
                nm.i3(gmfVar, 3000L);
            }
            if (i2 == 0) {
                startGroupCheckShortpoll();
                if (!this.playedConnectedSound || this.spPlayId != 0 || this.switchingStream || this.switchingAccount) {
                    return;
                }
                Utilities.e.b(new zmf(this, b2));
                return;
            }
            cancelGroupCheckShortPoll();
            if (!z) {
                this.switchingStream = false;
                this.switchingAccount = false;
            }
            Runnable runnable = this.switchingStreamTimeoutRunnable;
            if (runnable != null) {
                nm.r(runnable);
                this.switchingStreamTimeoutRunnable = null;
            }
            if (this.playedConnectedSound) {
                Utilities.e.b(new zmf(this, (byte) 2));
                Runnable runnable2 = this.connectingSoundRunnable;
                if (runnable2 != null) {
                    nm.r(runnable2);
                    this.connectingSoundRunnable = null;
                }
            } else {
                playConnectedSound();
            }
            if (this.wasConnected) {
                return;
            }
            this.wasConnected = true;
            if (this.reconnectScreenCapture) {
                createGroupInstance(1, false, true);
                this.reconnectScreenCapture = false;
            }
            NativeInstance nativeInstance = this.tgVoip[0];
            if (nativeInstance != null && !this.micMute) {
                nativeInstance.setMuteMicrophone(false);
            }
            setParticipantsVolume();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateNetworkType() {
        p1a p1aVar = this.rtmpStreamPlayer;
        if (p1aVar != null) {
            p1aVar.k(org.telegram.messenger.a.o());
        }
        y11 y11Var = this.broadcastListenerSession;
        if (y11Var != null) {
            y11Var.b.post(new s9f(y11Var, org.telegram.messenger.a.o(), (byte) 6));
        }
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance == null) {
            this.lastNetInfo = getActiveNetworkInfo();
        } else {
            if (nativeInstance.isGroup()) {
                return;
            }
            this.tgVoip[0].setNetworkType(getNetworkType());
        }
    }

    private void updateServerConfig() {
        SharedPreferences sharedPreferences = mk7.w1(this.currentAccount).d4;
        Instance.setGlobalServerConfig(sharedPreferences.getString("voip_server_config", "{}"));
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new r0e((byte) 5), new dra(sharedPreferences, (byte) 23));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTrafficStats(NativeInstance nativeInstance, Instance.TrafficStats trafficStats) {
        if (nativeInstance != null) {
            if (trafficStats == null) {
                trafficStats = nativeInstance.getTrafficStats();
            }
            if (trafficStats != null) {
                long j = trafficStats.bytesSentWifi;
                Instance.TrafficStats trafficStats2 = this.prevTrafficStats;
                long j2 = j - (trafficStats2 != null ? trafficStats2.bytesSentWifi : 0L);
                long j3 = trafficStats.bytesReceivedWifi - (trafficStats2 != null ? trafficStats2.bytesReceivedWifi : 0L);
                long j4 = trafficStats.bytesSentMobile - (trafficStats2 != null ? trafficStats2.bytesSentMobile : 0L);
                long j5 = trafficStats.bytesReceivedMobile - (trafficStats2 != null ? trafficStats2.bytesReceivedMobile : 0L);
                this.prevTrafficStats = trafficStats;
                if (j2 > 0) {
                    ubb.c(this.currentAccount).h(1, 0, j2);
                }
                if (j3 > 0) {
                    ubb.c(this.currentAccount).f(1, 0, j3);
                }
                if (j4 > 0) {
                    ubb c = ubb.c(this.currentAccount);
                    NetworkInfo networkInfo = this.lastNetInfo;
                    c.h((networkInfo == null || !networkInfo.isRoaming()) ? 0 : 2, 0, j4);
                }
                if (j5 > 0) {
                    ubb c2 = ubb.c(this.currentAccount);
                    NetworkInfo networkInfo2 = this.lastNetInfo;
                    c2.f((networkInfo2 == null || !networkInfo2.isRoaming()) ? 0 : 2, 0, j5);
                }
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public void acceptIncomingCall() {
        updateCurrentForegroundType();
        mk7.w1(this.currentAccount).f4 = false;
        stopRinging();
        showNotification();
        configureDeviceForCall();
        startConnectingSound();
        dispatchStateChanged(12);
        nm.h3(new uua((byte) 23));
        cn7 c0 = cn7.c0(this.currentAccount);
        t0e t0eVar = new t0e();
        t0eVar.random_length = 256;
        c0.K();
        t0eVar.version = c0.x;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(t0eVar, new umf(this, c0, (byte) 1));
    }

    public void addExtraLocalSink(VideoSink videoSink) {
        ProxyVideoSink proxyVideoSink = this.localSink[0];
        if (proxyVideoSink != null) {
            proxyVideoSink.addExtra(videoSink);
        }
    }

    public boolean addExtraRemoteSink(u3c u3cVar, boolean z, VideoSink videoSink) {
        String str = z ? u3cVar.presentationEndpoint : u3cVar.videoEndpoint;
        if (str == null || (this.tgVoip[0] == null && !isRtmpStreamCall())) {
            return false;
        }
        ProxyVideoSink proxyVideoSink = this.remoteSinks.get(str);
        if (proxyVideoSink == null) {
            proxyVideoSink = addRemoteSink(u3cVar, z, null, null);
        }
        if (proxyVideoSink == null) {
            return false;
        }
        proxyVideoSink.addExtra(videoSink);
        return true;
    }

    public ProxyVideoSink addRemoteSink(u3c u3cVar, boolean z, VideoSink videoSink, VideoSink videoSink2) {
        if (this.tgVoip[0] == null && !isRtmpStreamCall()) {
            return null;
        }
        String str = z ? u3cVar.presentationEndpoint : u3cVar.videoEndpoint;
        if (str == null) {
            return null;
        }
        ProxyVideoSink proxyVideoSink = this.remoteSinks.get(str);
        if (proxyVideoSink != null) {
            if (proxyVideoSink.target != videoSink) {
                if (proxyVideoSink.hasExtras()) {
                    proxyVideoSink.setTarget(videoSink);
                    if (videoSink2 != null) {
                        proxyVideoSink.setBackground(videoSink2);
                    }
                }
            }
            return proxyVideoSink;
        }
        proxyVideoSink = this.proxyVideoSinkLruCache.remove(str);
        if (proxyVideoSink == null) {
            proxyVideoSink = new ProxyVideoSink();
        }
        ProxyVideoSink proxyVideoSink2 = proxyVideoSink;
        if (videoSink != null) {
            proxyVideoSink2.setTarget(videoSink);
        }
        if (videoSink2 != null) {
            proxyVideoSink2.setBackground(videoSink2);
        }
        this.remoteSinks.put(str, proxyVideoSink2);
        proxyVideoSink2.nativeInstance = addIncomingVideoOutput(str, z ? u3cVar.presentation : u3cVar.video, proxyVideoSink2, gj3.n(u3cVar.peer));
        return proxyVideoSink2;
    }

    public void callFailedFromConnectionService() {
        if (this.isOutgoing) {
            callFailed(Instance.ERROR_CONNECTION_SERVICE);
        } else {
            hangUp();
        }
    }

    public void checkVideoFrame(u3c u3cVar, boolean z) {
        String str = z ? u3cVar.presentationEndpoint : u3cVar.videoEndpoint;
        if (str != null) {
            if (z) {
                if (u3cVar.hasPresentationFrame != 0) {
                    return;
                }
            } else if (u3cVar.hasCameraFrame != 0) {
                return;
            }
            if (this.proxyVideoSinkLruCache.get(str) != null || (this.remoteSinks.get(str) != null && this.waitingFrameParticipant.get(str) == null)) {
                if (z) {
                    u3cVar.hasPresentationFrame = 2;
                    return;
                } else {
                    u3cVar.hasCameraFrame = 2;
                    return;
                }
            }
            if (this.waitingFrameParticipant.containsKey(str)) {
                this.waitingFrameParticipant.put(str, u3cVar);
                if (z) {
                    u3cVar.hasPresentationFrame = 1;
                    return;
                } else {
                    u3cVar.hasCameraFrame = 1;
                    return;
                }
            }
            if (z) {
                u3cVar.hasPresentationFrame = 1;
            } else {
                u3cVar.hasCameraFrame = 1;
            }
            this.waitingFrameParticipant.put(str, u3cVar);
            addRemoteSink(u3cVar, z, new 5(str, z), null);
        }
    }

    public void clearCamera() {
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance != null) {
            nativeInstance.clearVideoCapturer();
        }
        long j = this.captureDevice[0];
        if (j != 0) {
            NativeInstance.destroyVideoCapturer(j);
            this.captureDevice[0] = 0;
        }
    }

    public void clearRemoteSinks() {
        this.proxyVideoSinkLruCache.evictAll();
    }

    public void convertToConferenceCall(boolean z, HashSet<Long> hashSet) {
        k2d k2dVar = this.user;
        this.convertingFromCallWithUserId = k2dVar != null ? k2dVar.id : 0L;
        this.inviteUsersToConferenceVideo = z;
        this.inviteUsersToConference = hashSet;
        stopRinging();
        detachSignalingTarget();
        NativeInstance[] nativeInstanceArr = this.tgVoip;
        NativeInstance nativeInstance = nativeInstanceArr[0];
        if (nativeInstance != null) {
            this.prevTrafficStats = null;
            this.convertingVoip = nativeInstance;
            nativeInstanceArr[0] = null;
        }
        nm.h3(new emf(this, (byte) 16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    public void createCaptureDevice(boolean z) {
        ?? r2;
        flf flfVar;
        if (z) {
            this.gotMediaProjection = true;
            updateCurrentForegroundType();
            r2 = 2;
        } else {
            r2 = this.isFrontFaceCamera;
        }
        if (this.groupCall == null) {
            if (!this.isPrivateScreencast && z) {
                setVideoState(false, 0);
            }
            this.isPrivateScreencast = z;
            NativeInstance nativeInstance = this.tgVoip[0];
            if (nativeInstance != null) {
                nativeInstance.clearVideoCapturer();
            }
            long j = this.captureDevice[0];
            if (j != 0) {
                NativeInstance.destroyVideoCapturer(j);
                this.captureDevice[0] = 0;
            }
        }
        if (!z) {
            long[] jArr = this.captureDevice;
            long j2 = jArr[z ? 1 : 0];
            if (j2 != 0 || this.tgVoip[z ? 1 : 0] == null) {
                NativeInstance nativeInstance2 = this.tgVoip[z ? 1 : 0];
                if (nativeInstance2 != null && j2 != 0) {
                    nativeInstance2.activateVideoCapturer(j2);
                }
                jArr = this.captureDevice;
                if (jArr[z ? 1 : 0] != 0) {
                    return;
                }
            }
            jArr[z ? 1 : 0] = NativeInstance.createVideoCapturer(this.localSink[z ? 1 : 0], r2);
            return;
        }
        if (this.groupCall != null) {
            long[] jArr2 = this.captureDevice;
            if (jArr2[z ? 1 : 0] == 0) {
                jArr2[z ? 1 : 0] = NativeInstance.createVideoCapturer(this.localSink[z ? 1 : 0], r2);
                createGroupInstance(1, false, true);
                setVideoState(true, 2);
                ex7.f(j5.a(this.currentAccount).a).k(ex7.A2, new Object[0]);
                return;
            }
            return;
        }
        requestVideoCall(true);
        setVideoState(true, 2);
        jlf jlfVar = jlf.p1;
        if (jlfVar == null || (flfVar = jlfVar.r0) == null) {
            return;
        }
        flfVar.a(true, true);
    }

    public void declineIncomingCall(int i, Runnable runnable) {
        if (this.groupCall != null) {
            stopScreenCapture();
        }
        stopRinging();
        this.callDiscardReason = i;
        int i2 = this.currentState;
        byte b = 1;
        if (i2 == 14) {
            Runnable runnable2 = this.delayedStartOutgoingCall;
            if (runnable2 != null) {
                nm.r(runnable2);
                callEnded();
                return;
            } else {
                dispatchStateChanged(10);
                this.endCallAfterRequest = true;
                nm.i3(new emf(this, (byte) 25), 5000L);
                return;
            }
        }
        if (i2 == 10 || i2 == 11) {
            return;
        }
        dispatchStateChanged(10);
        byte b2 = 0;
        if (this.privateCall == null) {
            this.onDestroyRunnable = runnable;
            callEnded();
            if (this.callReqId != 0) {
                ConnectionsManager.getInstance(this.currentAccount).cancelRequest(this.callReqId, false);
                this.callReqId = 0;
                return;
            }
            return;
        }
        qae qaeVar = new qae();
        u8c u8cVar = new u8c();
        qaeVar.peer = u8cVar;
        olc olcVar = this.privateCall;
        u8cVar.access_hash = olcVar.access_hash;
        u8cVar.id = olcVar.id;
        qaeVar.duration = (int) (getCallDuration() / 1000);
        NativeInstance nativeInstance = this.tgVoip[0];
        qaeVar.connection_id = nativeInstance != null ? nativeInstance.getPreferredRelayId() : 0L;
        byte b3 = 3;
        if (i == 2) {
            qaeVar.reason = new rlc(b2);
        } else if (i == 3) {
            qaeVar.reason = new tlc();
        } else if (i == 4) {
            qaeVar.reason = new qlc();
        } else if (i != 5) {
            qaeVar.reason = new rlc(b);
        } else {
            slc slcVar = new slc();
            qaeVar.reason = slcVar;
            slcVar.slug = "";
        }
        ug4.d("discardCall " + qaeVar.reason);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(qaeVar, new mmf(this, b3), 65536);
        this.onDestroyRunnable = runnable;
        callEnded();
    }

    @Override // ax7
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ex7.J2) {
            callEnded();
        }
    }

    public void editCallMember(TLObject tLObject, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Runnable runnable) {
        g8c g8cVar;
        if (tLObject == null || this.groupCall == null) {
            return;
        }
        sae saeVar = new sae();
        oe2 oe2Var = this.groupCall;
        saeVar.call = oe2Var.h(oe2Var.a);
        if (tLObject instanceof k2d) {
            k2d k2dVar = (k2d) tLObject;
            if (!faf.D(k2dVar) || (g8cVar = this.groupCallPeer) == null) {
                saeVar.participant = mk7.q1(k2dVar);
                if (z21.a) {
                    StringBuilder sb = new StringBuilder("edit group call part id = ");
                    sb.append(saeVar.participant.user_id);
                    sb.append(" access_hash = ");
                    nu8.r(saeVar.participant.user_id, sb);
                }
            } else {
                saeVar.participant = g8cVar;
            }
        } else if (tLObject instanceof bxb) {
            saeVar.participant = mk7.o1((bxb) tLObject);
            if (z21.a) {
                StringBuilder sb2 = new StringBuilder("edit group call part id = ");
                g8c g8cVar2 = saeVar.participant;
                long j = g8cVar2.chat_id;
                if (j == 0) {
                    j = g8cVar2.channel_id;
                }
                sb2.append(j);
                sb2.append(" access_hash = ");
                nu8.r(saeVar.participant.access_hash, sb2);
            }
        }
        if (bool != null) {
            saeVar.muted = bool.booleanValue();
            saeVar.flags |= 1;
        }
        if (num != null) {
            saeVar.volume = num.intValue();
            saeVar.flags |= 2;
        }
        if (bool3 != null) {
            saeVar.raise_hand = bool3.booleanValue();
            saeVar.flags |= 4;
        }
        if (bool2 != null) {
            saeVar.video_stopped = bool2.booleanValue();
            saeVar.flags |= 8;
        }
        if (z21.a) {
            h50.q(saeVar.flags, new StringBuilder("edit group call flags = "));
        }
        int i = this.currentAccount;
        ConnectionsManager.getInstance(j5.a(i).a).sendRequest(saeVar, new zi7((Object) this, i, (Object) runnable, (byte) 14));
    }

    public void forceRating() {
        this.forceRating = true;
    }

    public int getAccount() {
        return this.currentAccount;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public long getCallDuration() {
        if (this.callStartTime == 0) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - this.callStartTime;
    }

    public long getCallID() {
        olc olcVar = this.privateCall;
        if (olcVar != null) {
            return olcVar.id;
        }
        return 0L;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public int getCallState() {
        return this.currentState;
    }

    public long getCallerId() {
        k2d k2dVar = this.user;
        if (k2dVar != null) {
            return k2dVar.id;
        }
        bxb bxbVar = this.chat;
        if (bxbVar != null) {
            return -bxbVar.id;
        }
        return 0L;
    }

    public bxb getChat() {
        return this.chat;
    }

    public CallConnection getConnectionAndStartCall() {
        if (this.systemCallConnection == null) {
            if (z21.a) {
                ug4.b("creating call connection");
            }
            CallConnection callConnection = new CallConnection();
            this.systemCallConnection = callConnection;
            callConnection.setInitializing();
            if (this.isOutgoing) {
                emf emfVar = new emf(this, (byte) 6);
                this.delayedStartOutgoingCall = emfVar;
                nm.i3(emfVar, 2000L);
            }
            this.systemCallConnection.setAddress(Uri.fromParts("tel", "+99084" + this.user.id, null), 1);
            CallConnection callConnection2 = this.systemCallConnection;
            k2d k2dVar = this.user;
            callConnection2.setCallerDisplayName(jx2.m(0, k2dVar.first_name, k2dVar.last_name), 1);
        }
        return this.systemCallConnection;
    }

    public int getCurrentAudioRoute() {
        if (!USE_CONNECTION_SERVICE) {
            if (!this.audioConfigured) {
                return this.audioRouteToSet;
            }
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            if (voipAudioManager.isBluetoothOn()) {
                return 2;
            }
            return voipAudioManager.isSpeakerphoneOn() ? 1 : 0;
        }
        CallConnection callConnection = this.systemCallConnection;
        if (callConnection != null && callConnection.getCallAudioState() != null) {
            int route = this.systemCallConnection.getCallAudioState().getRoute();
            if (route != 1) {
                if (route == 2) {
                    return 2;
                }
                if (route != 4) {
                    if (route == 8) {
                        return 1;
                    }
                }
            }
            return 0;
        }
        return this.audioRouteToSet;
    }

    public String getDebugString() {
        NativeInstance nativeInstance = this.tgVoip[0];
        return nativeInstance != null ? nativeInstance.getDebugInfo() : "";
    }

    public byte[] getEncryptionKey() {
        return this.authKey;
    }

    public byte[] getGA() {
        return this.g_a;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public r3c getGroupCall() {
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null) {
            return oe2Var.b;
        }
        return null;
    }

    public CountDownLatch getGroupCallBottomSheetLatch() {
        return this.groupCallBottomSheetLatch;
    }

    public long getGroupCallID() {
        r3c r3cVar;
        oe2 oe2Var = this.groupCall;
        if (oe2Var == null || (r3cVar = oe2Var.b) == null) {
            return 0L;
        }
        return r3cVar.id;
    }

    public g8c getGroupCallPeer() {
        return this.groupCallPeer;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public ArrayList<u3c> getGroupParticipants() {
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null) {
            return oe2Var.e;
        }
        return null;
    }

    public String getLastError() {
        return this.lastError;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public olc getPrivateCall() {
        return this.privateCall;
    }

    public int getRemoteAudioState() {
        return this.remoteAudioState;
    }

    public int getRemoteVideoState() {
        return this.remoteVideoState;
    }

    public long getSelfId() {
        g8c g8cVar = this.groupCallPeer;
        return g8cVar == null ? t9f.h(this.currentAccount).n : g8cVar instanceof q8c ? g8cVar.user_id : g8cVar instanceof i8c ? -g8cVar.channel_id : -g8cVar.chat_id;
    }

    public String getTitle() {
        k2d k2dVar = this.user;
        if (k2dVar != null) {
            return jx2.m(0, k2dVar.first_name, k2dVar.last_name);
        }
        bxb bxbVar = this.chat;
        return bxbVar != null ? bxbVar.title : "";
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public k2d getUser() {
        return this.user;
    }

    public int getVideoState(boolean z) {
        return this.videoState[z ? 1 : 0];
    }

    public void handleNotificationAction(Intent intent) {
        if ((getPackageName() + ".END_CALL").equals(intent.getAction())) {
            stopForeground(true);
            hangUp();
            return;
        }
        if ((getPackageName() + ".DECLINE_CALL").equals(intent.getAction())) {
            stopForeground(true);
            declineIncomingCall(4, null);
            return;
        }
        if ((getPackageName() + ".ANSWER_CALL").equals(intent.getAction())) {
            acceptIncomingCallFromNotification();
        }
    }

    public void hangUp(int i, Runnable runnable) {
        dxb P0;
        int i2 = this.currentState;
        declineIncomingCall((i2 == 16 || (i2 == 13 && this.isOutgoing)) ? 3 : 1, runnable);
        if (this.groupCall == null || i == 2) {
            return;
        }
        if (i != 1) {
            gbe gbeVar = new gbe();
            oe2 oe2Var = this.groupCall;
            gbeVar.call = oe2Var.h(oe2Var.a);
            gbeVar.source = this.mySource[0];
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(gbeVar, new mmf(this, (byte) 8));
            return;
        }
        if (this.chat != null && (P0 = mk7.w1(this.currentAccount).P0(this.chat.id)) != null) {
            P0.flags &= -2097153;
            P0.call = null;
            ex7.f(this.currentAccount).k(ex7.x2, Long.valueOf(this.chat.id), Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
        }
        rae raeVar = new rae();
        oe2 oe2Var2 = this.groupCall;
        raeVar.call = oe2Var2.h(oe2Var2.a);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(raeVar, new mmf(this, (byte) 7));
    }

    public boolean hasEarpiece() {
        Boolean bool;
        CallConnection callConnection;
        if (!USE_CONNECTION_SERVICE || (callConnection = this.systemCallConnection) == null || callConnection.getCallAudioState() == null) {
            if (((TelephonyManager) getSystemService("phone")).getPhoneType() == 0) {
                Boolean bool2 = this.mHasEarpiece;
                if (bool2 != null) {
                    return bool2.booleanValue();
                }
                try {
                    AudioManager audioManager = (AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
                    Method method = AudioManager.class.getMethod("getDevicesForStream", Integer.TYPE);
                    int i = AudioManager.class.getField("DEVICE_OUT_EARPIECE").getInt(null);
                    if ((((Integer) method.invoke(audioManager, 0)).intValue() & i) == i) {
                        bool = Boolean.TRUE;
                        this.mHasEarpiece = bool;
                    } else {
                        bool = Boolean.FALSE;
                        this.mHasEarpiece = bool;
                    }
                } catch (Throwable th) {
                    if (z21.a) {
                        ug4.e("Error while checking earpiece! ", th);
                    }
                    bool = Boolean.TRUE;
                    this.mHasEarpiece = bool;
                }
                return bool.booleanValue();
            }
        } else if ((this.systemCallConnection.getCallAudioState().getSupportedRouteMask() & 5) == 0) {
            return false;
        }
        return true;
    }

    public boolean hasRate() {
        return this.needRateCall || this.forceRating;
    }

    public boolean hasVideoCapturer() {
        return this.captureDevice[0] != 0;
    }

    public boolean isBluetoothHeadsetConnected() {
        CallConnection callConnection;
        return (!USE_CONNECTION_SERVICE || (callConnection = this.systemCallConnection) == null || callConnection.getCallAudioState() == null) ? this.isBtHeadsetConnected : (this.systemCallConnection.getCallAudioState().getSupportedRouteMask() & 2) != 0;
    }

    public boolean isBluetoothOn() {
        return VoipAudioManager.get().isBluetoothOn();
    }

    public boolean isBluetoothWillOn() {
        return this.needSwitchToBluetoothAfterScoActivates;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public boolean isCallingVideo() {
        olc olcVar = this.privateCall;
        if (olcVar != null) {
            return olcVar.video;
        }
        return false;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public boolean isConference() {
        return (this.joinConference == null && this.conference == null) ? false : true;
    }

    public boolean isConverting() {
        return this.convertingVoip != null;
    }

    public boolean isFrontFaceCamera() {
        return this.isFrontFaceCamera;
    }

    public boolean isFullscreen(u3c u3cVar, boolean z) {
        if (this.currentBackgroundSink[z ? 1 : 0] != null) {
            return TextUtils.equals(this.currentBackgroundEndpointId[z ? 1 : 0], z ? u3cVar.presentationEndpoint : u3cVar.videoEndpoint);
        }
        return false;
    }

    public boolean isHangingUp() {
        return this.currentState == 10;
    }

    public boolean isHeadsetPlugged() {
        return this.isHeadsetPlugged;
    }

    public boolean isJoined() {
        int i = this.currentState;
        return (i == 1 || i == 6) ? false : true;
    }

    public boolean isMicMute() {
        return this.micMute;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public boolean isOutgoing() {
        return this.isOutgoing;
    }

    public boolean isScreencast() {
        return this.isPrivateScreencast;
    }

    public boolean isSpeakerphoneOn() {
        CallConnection callConnection;
        boolean z = USE_CONNECTION_SERVICE;
        if (z && (callConnection = this.systemCallConnection) != null && callConnection.getCallAudioState() != null) {
            int route = this.systemCallConnection.getCallAudioState().getRoute();
            return hasEarpiece() ? route == 8 : route == 2;
        }
        if (!this.audioConfigured || z) {
            return this.speakerphoneStateToSet;
        }
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        return hasEarpiece() ? voipAudioManager.isSpeakerphoneOn() : voipAudioManager.isBluetoothOn();
    }

    public boolean isSwitchingCamera() {
        return this.switchingCamera;
    }

    public boolean isSwitchingStream() {
        return this.switchingStream;
    }

    public boolean isVideoAvailable() {
        return this.isVideoAvailable;
    }

    public void migrateToChat(bxb bxbVar) {
        this.chat = bxbVar;
    }

    public boolean mutedByAdmin() {
        oe2 oe2Var = this.groupCall;
        if (oe2Var == null) {
            return false;
        }
        u3c u3cVar = (u3c) oe2Var.d.f(getSelfId());
        return (u3cVar == null || u3cVar.can_self_unmute || !u3cVar.muted || qe2.w(14, this.chat)) ? false : true;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public void onAudioFocusChange(int i) {
        if (i == 1) {
            this.hasAudioFocus = true;
        } else {
            this.hasAudioFocus = false;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCallUpdated(olc olcVar) {
        byte[] bArr;
        long g;
        if (this.user == null) {
            return;
        }
        olc olcVar2 = this.privateCall;
        if (olcVar2 == null) {
            this.pendingUpdates.add(olcVar);
            return;
        }
        if (olcVar == null) {
            return;
        }
        if (olcVar.id != olcVar2.id) {
            if (z21.a) {
                ug4.l("onCallUpdated called with wrong call id (got " + olcVar.id + ", expected " + this.privateCall.id + ")");
                return;
            }
            return;
        }
        if (olcVar.access_hash == 0) {
            olcVar.access_hash = olcVar2.access_hash;
        }
        if (z21.a) {
            ug4.b("Call updated: " + olcVar);
        }
        long j = this.privateCall.key_fingerprint;
        this.privateCall = olcVar;
        byte b = 1;
        if (olcVar instanceof ylc) {
            this.needSendDebugLog = olcVar.need_debug;
            this.needRateCall = olcVar.need_rating;
            if (z21.a) {
                ug4.b("call discarded, stopping service");
            }
            VoIPDebugToSend voIPDebugToSend = mk7.w1(this.currentAccount).k1;
            if (voIPDebugToSend != null) {
                voIPDebugToSend.done(olcVar.id, olcVar.need_debug);
            }
            plc plcVar = olcVar.reason;
            if (!(plcVar instanceof slc)) {
                if (!(plcVar instanceof qlc)) {
                    callEnded();
                    return;
                }
                dispatchStateChanged(17);
                this.playingSound = true;
                Utilities.e.b(new emf(this, b));
                nm.i3(this.afterSoundRunnable, 1500L);
                endConnectionServiceCall(1500L);
                stopSelf();
                return;
            }
            b7c b7cVar = new b7c();
            this.joinConference = b7cVar;
            b7cVar.slug = ((slc) plcVar).slug;
            stopRinging();
            detachSignalingTarget();
            NativeInstance[] nativeInstanceArr = this.tgVoip;
            NativeInstance nativeInstance = nativeInstanceArr[0];
            if (nativeInstance != null) {
                this.prevTrafficStats = null;
                this.convertingVoip = nativeInstance;
                nativeInstanceArr[0] = null;
            }
            startConferenceGroupCall(false, 0, null, false);
            return;
        }
        if (!(olcVar instanceof wlc) || this.authKey != null) {
            if ((olcVar instanceof xlc) && this.authKey == null) {
                processAcceptedCall();
                return;
            }
            if (this.currentState != 13 || olcVar.receive_date == 0) {
                return;
            }
            dispatchStateChanged(16);
            if (z21.a) {
                ug4.b("!!!!!! CALL RECEIVED");
            }
            Runnable runnable = this.connectingSoundRunnable;
            if (runnable != null) {
                nm.r(runnable);
                this.connectingSoundRunnable = null;
            }
            Utilities.e.b(new emf(this, (byte) 2));
            Runnable runnable2 = this.timeoutRunnable;
            if (runnable2 != null) {
                nm.r(runnable2);
                this.timeoutRunnable = null;
            }
            emf emfVar = new emf(this, (byte) 3);
            this.timeoutRunnable = emfVar;
            nm.i3(emfVar, mk7.w1(this.currentAccount).f3);
            return;
        }
        byte[] bArr2 = olcVar.g_a_or_b;
        if (bArr2 == null) {
            if (z21.a) {
                ug4.l("stopping VoIP service, Ga == null");
            }
            callFailed();
            return;
        }
        if (!Arrays.equals(this.g_a_hash, Utilities.o(bArr2.length, bArr2, 0))) {
            if (z21.a) {
                ug4.l("stopping VoIP service, Ga hash doesn't match");
            }
            callFailed();
            return;
        }
        this.g_a = olcVar.g_a_or_b;
        BigInteger bigInteger = new BigInteger(1, olcVar.g_a_or_b);
        cn7 c0 = cn7.c0(this.currentAccount);
        c0.K();
        BigInteger bigInteger2 = new BigInteger(1, c0.y);
        if (!Utilities.x(bigInteger, bigInteger2)) {
            if (z21.a) {
                ug4.l("stopping VoIP service, bad Ga and Gb (accepting)");
            }
            callFailed();
            return;
        }
        byte[] byteArray = bigInteger.modPow(new BigInteger(1, this.a_or_b), bigInteger2).toByteArray();
        if (byteArray.length <= 256) {
            if (byteArray.length < 256) {
                bArr = new byte[256];
                System.arraycopy(byteArray, 0, bArr, 256 - byteArray.length, byteArray.length);
                for (int i = 0; i < 256 - byteArray.length; i++) {
                    bArr[i] = 0;
                }
            }
            byte[] n = Utilities.n(byteArray);
            byte[] bArr3 = new byte[8];
            System.arraycopy(n, n.length - 8, bArr3, 0, 8);
            this.authKey = byteArray;
            g = Utilities.g(bArr3);
            this.keyFingerprint = g;
            if (g != olcVar.key_fingerprint) {
                initiateActualEncryptedCall();
                return;
            }
            if (z21.a) {
                ug4.l("key fingerprints don't match");
            }
            callFailed();
            return;
        }
        bArr = new byte[256];
        System.arraycopy(byteArray, byteArray.length - 256, bArr, 0, 256);
        byteArray = bArr;
        byte[] n2 = Utilities.n(byteArray);
        byte[] bArr32 = new byte[8];
        System.arraycopy(n2, n2.length - 8, bArr32, 0, 8);
        this.authKey = byteArray;
        g = Utilities.g(bArr32);
        this.keyFingerprint = g;
        if (g != olcVar.key_fingerprint) {
        }
    }

    public void onCameraFirstFrameAvailable() {
        for (int i = 0; i < this.stateListeners.size(); i++) {
            this.stateListeners.get(i).onCameraFirstFrameAvailable();
        }
    }

    public void onConnectionStateChanged(int i, boolean z) {
        nm.h3(new gmf(this, i, (byte) 2));
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (z21.a) {
            ug4.b("=============== VoIPService STARTING ===============");
        }
        byte b = 0;
        try {
            AudioManager audioManager = (AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
            if (audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER") != null) {
                Instance.setBufferSize(Integer.parseInt(audioManager.getProperty("android.media.property.OUTPUT_FRAMES_PER_BUFFER")));
            } else {
                Instance.setBufferSize(AudioTrack.getMinBufferSize(48000, 4, 2) / 2);
            }
            PowerManager.WakeLock newWakeLock = ((PowerManager) getSystemService("power")).newWakeLock(1, "telegram-voip");
            this.cpuWakelock = newWakeLock;
            newWakeLock.acquire();
            this.btAdapter = audioManager.isBluetoothScoAvailableOffCall() ? BluetoothAdapter.getDefaultAdapter() : null;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            if (!USE_CONNECTION_SERVICE) {
                intentFilter.addAction(ACTION_HEADSET_PLUG);
                if (this.btAdapter != null) {
                    intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
                    intentFilter.addAction("android.media.ACTION_SCO_AUDIO_STATE_UPDATED");
                }
                intentFilter.addAction("android.intent.action.PHONE_STATE");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.media.RINGER_MODE_CHANGED");
            }
            registerReceiver(this.receiver, intentFilter);
            fetchBluetoothDeviceName();
            if (this.audioDeviceCallback == null) {
                try {
                    this.audioDeviceCallback = new AudioDeviceCallback() { // from class: org.telegram.messenger.voip.VoIPService.11
                        @Override // android.media.AudioDeviceCallback
                        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
                            VoIPService.this.checkUpdateBluetoothHeadset();
                        }

                        @Override // android.media.AudioDeviceCallback
                        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
                            VoIPService.this.checkUpdateBluetoothHeadset();
                        }
                    };
                } catch (Throwable th) {
                    ug4.g(th, true);
                    this.audioDeviceCallback = null;
                }
            }
            AudioDeviceCallback audioDeviceCallback = this.audioDeviceCallback;
            if (audioDeviceCallback != null) {
                audioManager.registerAudioDeviceCallback(audioDeviceCallback, new Handler(Looper.getMainLooper()));
            }
            if (Build.VERSION.SDK_INT >= 31 && this.communicationDeviceListener == null) {
                AudioManager.OnCommunicationDeviceChangedListener onCommunicationDeviceChangedListener = new AudioManager.OnCommunicationDeviceChangedListener() { // from class: vmf
                    @Override // android.media.AudioManager.OnCommunicationDeviceChangedListener
                    public final void onCommunicationDeviceChanged(AudioDeviceInfo audioDeviceInfo) {
                        VoIPService.this.lambda$onCreate$105(audioDeviceInfo);
                    }
                };
                this.communicationDeviceListener = onCommunicationDeviceChangedListener;
                audioManager.addOnCommunicationDeviceChangedListener(new lc(b), onCommunicationDeviceChangedListener);
            }
            audioManager.registerMediaButtonEventReceiver(new ComponentName(this, (Class<?>) VoIPMediaButtonReceiver.class));
            checkUpdateBluetoothHeadset();
        } catch (Exception e) {
            if (z21.a) {
                ug4.e("error initializing voip controller", e);
            }
            callFailed();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            if (callIShouldHavePutIntoIntent == null) {
                dz7.c();
                sh4.t();
                Notification.Builder showWhen = new Notification.Builder(this, dz7.n0).setContentTitle(fj6.M0(2131742900, null)).setShowWhen(false);
                showWhen.setSmallIcon(R.drawable.call);
                this.foregroundStarted = true;
                if (i < 33) {
                    this.foregroundId = 201;
                    Notification build = showWhen.build();
                    this.foregroundNotification = build;
                    startForeground(201, build);
                    return;
                }
                this.foregroundId = 201;
                Notification build2 = showWhen.build();
                this.foregroundNotification = build2;
                int currentForegroundType = getCurrentForegroundType();
                this.lastForegroundType = currentForegroundType;
                startForeground(201, build2, currentForegroundType);
                return;
            }
            dz7.c();
            sh4.t();
            Notification.Builder showWhen2 = new Notification.Builder(this, dz7.n0).setContentTitle(fj6.M0(2131742675, null)).setShowWhen(false);
            if (this.groupCall != null) {
                showWhen2.setSmallIcon(isMicMute() ? R.drawable.voicechat_muted : R.drawable.voicechat_active);
            } else {
                showWhen2.setSmallIcon(R.drawable.call);
            }
            this.foregroundStarted = true;
            if (i < 33) {
                this.foregroundId = 201;
                Notification build3 = showWhen2.build();
                this.foregroundNotification = build3;
                startForeground(201, build3);
                return;
            }
            this.foregroundId = 201;
            Notification build4 = showWhen2.build();
            this.foregroundNotification = build4;
            int currentForegroundType2 = getCurrentForegroundType();
            this.lastForegroundType = currentForegroundType2;
            startForeground(201, build4, currentForegroundType2);
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        if (z21.a) {
            ug4.b("=============== VoIPService STOPPING ===============");
        }
        byte b = 1;
        stopForeground(true);
        stopRinging();
        byte b2 = 0;
        if (this.currentAccount >= 0) {
            if (org.telegram.messenger.a.x || !org.telegram.messenger.a.w) {
                mk7.w1(this.currentAccount).f4 = false;
            }
            ex7.f(this.currentAccount).n(this, ex7.J2);
        }
        SensorManager sensorManager = (SensorManager) getSystemService("sensor");
        if (sensorManager.getDefaultSensor(8) != null) {
            sensorManager.unregisterListener(this);
        }
        PowerManager.WakeLock wakeLock = this.proximityWakelock;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.proximityWakelock.release();
        }
        if (this.updateNotificationRunnable != null) {
            Utilities.e.a(this.updateNotificationRunnable);
            this.updateNotificationRunnable = null;
        }
        Runnable runnable = this.switchingStreamTimeoutRunnable;
        if (runnable != null) {
            nm.r(runnable);
            this.switchingStreamTimeoutRunnable = null;
        }
        unregisterReceiver(this.receiver);
        Runnable runnable2 = this.timeoutRunnable;
        if (runnable2 != null) {
            nm.r(runnable2);
            this.timeoutRunnable = null;
        }
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall != null) {
            conferenceCall.destroy();
        }
        super.onDestroy();
        sharedInstance = null;
        ug4.d("(5) set sharedInstance = null");
        Arrays.fill(this.mySource, 0);
        cancelGroupCheckShortPoll();
        nm.h3(new uua((byte) 21));
        detachSignalingTarget();
        if (this.tgVoip[0] != null) {
            ubb c = ubb.c(this.currentAccount);
            int statsNetworkType = getStatsNetworkType();
            int callDuration = ((int) (getCallDuration() / 1000)) % 5;
            int[] iArr = c.n;
            iArr[statsNetworkType] = iArr[statsNetworkType] + callDuration;
            c.m();
            onTgVoipPreStop();
            if (this.tgVoip[0].isGroup()) {
                NativeInstance nativeInstance = this.tgVoip[0];
                stopBroadcastListenerSession();
                js3 js3Var = Utilities.e;
                Objects.requireNonNull(nativeInstance);
                js3Var.b(new a0a(nativeInstance, b));
                releaseRtmpStreamPlayer();
            } else {
                NativeInstance.setOwnAudioLevelMeter(false);
                Instance.FinalState stop = this.tgVoip[0].stop();
                updateTrafficStats(this.tgVoip[0], stop.trafficStats);
                onTgVoipStop(stop);
            }
            this.prevTrafficStats = null;
            this.callStartTime = 0L;
            this.tgVoip[0] = null;
            Instance.destroyInstance();
        } else {
            releaseRtmpStreamPlayer();
        }
        destroyConverting();
        NativeInstance nativeInstance2 = this.tgVoip[1];
        if (nativeInstance2 != null) {
            Utilities.e.b(new a0a(nativeInstance2, b));
            this.tgVoip[1] = null;
        }
        int i = 0;
        while (true) {
            long[] jArr = this.captureDevice;
            if (i >= jArr.length) {
                break;
            }
            long j = jArr[i];
            if (j != 0) {
                NativeInstance.destroyVideoCapturer(j);
                this.captureDevice[i] = 0;
            }
            i++;
        }
        this.cpuWakelock.release();
        AudioManager audioManager = (AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        if (!this.playingSound) {
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            if (!USE_CONNECTION_SERVICE) {
                if (this.isBtHeadsetConnected || this.bluetoothScoActive || this.bluetoothScoConnecting) {
                    voipAudioManager.stopBluetooth();
                    voipAudioManager.setBluetoothOn(false);
                    voipAudioManager.setSpeakerphoneOn(false);
                    this.bluetoothScoActive = false;
                    this.bluetoothScoConnecting = false;
                }
                if (this.onDestroyRunnable == null) {
                    js3 js3Var2 = Utilities.e;
                    wmf wmfVar = new wmf(audioManager, b2);
                    setModeRunnable = wmfVar;
                    js3Var2.b(wmfVar);
                }
                audioManager.abandonAudioFocus(this);
            }
            try {
                audioManager.unregisterMediaButtonEventReceiver(new ComponentName(this, (Class<?>) VoIPMediaButtonReceiver.class));
            } catch (Exception e) {
                ug4.g(e, true);
            }
            AudioDeviceCallback audioDeviceCallback = this.audioDeviceCallback;
            if (audioDeviceCallback != null) {
                audioManager.unregisterAudioDeviceCallback(audioDeviceCallback);
            }
            AudioManager.OnCommunicationDeviceChangedListener onCommunicationDeviceChangedListener = this.communicationDeviceListener;
            if (onCommunicationDeviceChangedListener != null) {
                audioManager.removeOnCommunicationDeviceChangedListener(onCommunicationDeviceChangedListener);
                this.communicationDeviceListener = null;
            }
            Utilities.e.b(new emf(this, (byte) 28));
        }
        if (this.hasAudioFocus) {
            audioManager.abandonAudioFocus(this);
        }
        if (USE_CONNECTION_SERVICE) {
            if (!this.didDeleteConnectionServiceContact) {
                jx2.r(this.currentAccount).h();
            }
            CallConnection callConnection = this.systemCallConnection;
            if (callConnection != null && !this.playingSound) {
                callConnection.destroy();
            }
        }
        ulf.a = SystemClock.elapsedRealtime();
        setSinks(null, null);
        Runnable runnable3 = this.onDestroyRunnable;
        if (runnable3 != null) {
            runnable3.run();
        }
        int i2 = this.currentAccount;
        if (i2 >= 0) {
            ConnectionsManager.getInstance(i2).setAppPaused(true, false);
            if (qe2.T(this.chat)) {
                mk7.w1(this.currentAccount).o5(this.chat, this.classGuid, true, null);
            }
        }
    }

    public void onGroupCallParticipantsUpdate(fyc fycVar) {
        oe2 oe2Var = this.groupCall;
        if (oe2Var == null || oe2Var.b.id != fycVar.call.id) {
            return;
        }
        oe2Var.l.clear();
        this.groupCall.m.clear();
        if (this.conference != null) {
            this.groupCall.q(fycVar, false);
            this.conference.updateParticipants(this.groupCall.e, true);
            for (int i = 0; i < this.stateListeners.size(); i++) {
                this.stateListeners.get(i).onStateChanged(getCallState());
            }
            oe2 oe2Var2 = this.groupCall;
            oe2Var2.l.addAll(this.conference.getShadyLeftParticipants(oe2Var2.e));
            oe2 oe2Var3 = this.groupCall;
            oe2Var3.m.addAll(this.conference.getShadyJoiningParticipants(oe2Var3.e));
            ex7.f(this.currentAccount).k(ex7.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
        }
        long selfId = getSelfId();
        int size = fycVar.participants.size();
        for (int i2 = 0; i2 < size; i2++) {
            u3c u3cVar = fycVar.participants.get(i2);
            if (u3cVar.left) {
                int i3 = u3cVar.source;
                if (i3 != 0 && i3 == this.mySource[0]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < size; i5++) {
                        u3c u3cVar2 = fycVar.participants.get(i5);
                        if (u3cVar2.self || u3cVar2.source == this.mySource[0]) {
                            i4++;
                        }
                    }
                    if (i4 > 1) {
                        hangUp(2);
                        return;
                    }
                }
            } else if (dc7.G1(u3cVar.peer) != selfId) {
                continue;
            } else {
                int i6 = u3cVar.source;
                int i7 = this.mySource[0];
                if (i6 != i7 && i7 != 0 && i6 != 0) {
                    if (z21.a) {
                        StringBuilder sb = new StringBuilder("source mismatch my = ");
                        sb.append(this.mySource[0]);
                        sb.append(" psrc = ");
                        h50.q(u3cVar.source, sb);
                    }
                    hangUp(2);
                    return;
                }
                if (qe2.T(this.chat) && this.currentGroupModeStreaming && u3cVar.can_self_unmute) {
                    this.switchingStream = true;
                    createGroupInstance(0, false, true);
                }
                if (u3cVar.muted) {
                    setMicMute(true, false, false);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f A[Catch: Exception -> 0x00c5, TRY_ENTER, TryCatch #1 {Exception -> 0x00c5, blocks: (B:41:0x006f, B:43:0x0075, B:47:0x007e, B:49:0x0083, B:51:0x008c, B:52:0x00c1, B:55:0x0097, B:57:0x009b, B:59:0x009f, B:62:0x00b4, B:63:0x00bc), top: B:39:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onGroupCallUpdated(r3c r3cVar) {
        boolean optBoolean;
        NativeInstance nativeInstance;
        y11 y11Var;
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null) {
            r3c r3cVar2 = oe2Var.b;
            if (r3cVar2.id == r3cVar.id) {
                if (r3cVar2 instanceof b4c) {
                    hangUp(2);
                    return;
                }
                try {
                    if (this.myParams != null) {
                        try {
                            optBoolean = new JSONObject(this.myParams.data).optBoolean("stream");
                        } catch (Exception e) {
                            ug4.g(e, true);
                        }
                        if (this.conference != null) {
                            this.groupCall.p(r3cVar);
                        }
                        if ((this.currentState == 1 && optBoolean == this.currentGroupModeStreaming) || this.myParams == null) {
                            return;
                        }
                        boolean z = this.tgVoip[0] != null && isRtmpStreamCall();
                        nativeInstance = this.tgVoip[0];
                        if (nativeInstance != null && !z) {
                            this.lastGroupCallUpdate = r3cVar;
                            return;
                        }
                        if (this.playedConnectedSound && optBoolean != this.currentGroupModeStreaming) {
                            this.switchingStream = true;
                        }
                        this.currentGroupModeStreaming = optBoolean;
                        if (!optBoolean) {
                            r3c r3cVar3 = this.groupCall.b;
                            boolean z2 = r3cVar3 != null && r3cVar3.rtmp_stream;
                            if (nativeInstance != null) {
                                nativeInstance.prepareForStream(z2);
                            }
                            if (z2) {
                                startRtmpStreamPlayer();
                                if (this.tgVoip[0] == null) {
                                    nm.h3(new emf(this, (byte) 9));
                                }
                            } else if (this.broadcastListenerRejoining && (y11Var = this.broadcastListenerSession) != null) {
                                this.broadcastListenerRejoining = false;
                                Handler handler = y11Var.b;
                                p11 p11Var = y11Var.d;
                                Objects.requireNonNull(p11Var);
                                handler.post(new y01(p11Var, (byte) 7));
                            }
                        } else if (nativeInstance != null) {
                            nativeInstance.setJoinResponsePayload(this.myParams.data);
                        } else {
                            ug4.d("engine-free stream answered with rtc");
                        }
                        dispatchStateChanged(2);
                        return;
                    }
                    if (!optBoolean) {
                    }
                    dispatchStateChanged(2);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
                optBoolean = false;
                if (this.conference != null) {
                }
                if (this.currentState == 1) {
                }
                if (this.tgVoip[0] != null) {
                }
                nativeInstance = this.tgVoip[0];
                if (nativeInstance != null) {
                }
                if (this.playedConnectedSound) {
                    this.switchingStream = true;
                }
                this.currentGroupModeStreaming = optBoolean;
            }
        }
        this.lastGroupCallUpdate = r3cVar;
    }

    public void onMediaButtonEvent(KeyEvent keyEvent) {
        if (keyEvent != null) {
            if ((keyEvent.getKeyCode() == 79 || keyEvent.getKeyCode() == 127 || keyEvent.getKeyCode() == 85) && keyEvent.getAction() == 1) {
                if (this.currentState == 15) {
                    acceptIncomingCall();
                } else {
                    setMicMute(!isMicMute(), false, true);
                }
            }
        }
    }

    @Override // android.hardware.SensorEventListener
    public void onSensorChanged(SensorEvent sensorEvent) {
        this.lastSensorEvent = sensorEvent;
        if (this.unmutedByHold || this.remoteVideoState == 2 || this.videoState[0] == 2 || sensorEvent.sensor.getType() != 8) {
            return;
        }
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        if (this.audioRouteToSet != 0 || this.isHeadsetPlugged || voipAudioManager.isSpeakerphoneOn()) {
            return;
        }
        if (isBluetoothHeadsetConnected() && voipAudioManager.isBluetoothOn()) {
            return;
        }
        boolean z = sensorEvent.values[0] < Math.min(sensorEvent.sensor.getMaximumRange(), 3.0f);
        checkIsNear(z);
        ex7.e().k(ex7.P5, Boolean.valueOf(z));
    }

    public void onSignalBarCountChanged(int i) {
        nm.h3(new gmf(this, i, (byte) 1));
    }

    public void onSignalingData(nzc nzcVar) {
        synchronized (this.signalingLock) {
            NativeInstance nativeInstance = this.signalingTarget;
            if (nativeInstance != null) {
                if (this.signalingTargetCallId == nzcVar.phone_call_id) {
                    nativeInstance.onSignalingDataReceive(nzcVar.data);
                }
            } else {
                if (this.pendingSignalingData.size() < 256) {
                    this.pendingSignalingData.add(nzcVar);
                }
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (sharedInstance != null) {
            if (z21.a) {
                ug4.d("Tried to start the VoIP service when it's already started");
            }
            return 2;
        }
        int intExtra = intent.getIntExtra("account", -1);
        this.currentAccount = intExtra;
        if (intExtra == -1) {
            rfe.b("No account specified when starting VoIP service");
            return 0;
        }
        this.classGuid = ConnectionsManager.generateClassGuid();
        OpusDred.prefetch(this.currentAccount);
        long longExtra = intent.getLongExtra("user_id", 0L);
        long longExtra2 = intent.getLongExtra("chat_id", 0L);
        this.createGroupCall = intent.getBooleanExtra("createGroupCall", false);
        byte[] byteArrayExtra = intent.getByteArrayExtra("joinConference");
        if (byteArrayExtra != null) {
            SerializedData serializedData = new SerializedData(byteArrayExtra);
            this.joinConference = y6c.a(serializedData, serializedData.readInt32(true), true);
        }
        if (intent.hasExtra("mute_on_start")) {
            this.muteOnStart = Boolean.valueOf(intent.getBooleanExtra("mute_on_start", false));
        }
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("joinConferenceCall");
        if (byteArrayExtra2 != null) {
            SerializedData serializedData2 = new SerializedData(byteArrayExtra2);
            this.joinConferenceCall = r3c.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
        }
        this.inviteUsers = intent.getLongArrayExtra("inviteUsers");
        this.hasFewPeers = intent.getBooleanExtra("hasFewPeers", false);
        this.isRtmpStream = intent.getBooleanExtra("isRtmpStream", false);
        this.joinHash = intent.getStringExtra("hash");
        long longExtra3 = intent.getLongExtra("peerChannelId", 0L);
        long longExtra4 = intent.getLongExtra("peerChatId", 0L);
        long longExtra5 = intent.getLongExtra("peerUserId", 0L);
        if (longExtra4 != 0) {
            m8c m8cVar = new m8c();
            this.groupCallPeer = m8cVar;
            m8cVar.chat_id = longExtra4;
            m8cVar.access_hash = intent.getLongExtra("peerAccessHash", 0L);
        } else if (longExtra3 != 0) {
            i8c i8cVar = new i8c();
            this.groupCallPeer = i8cVar;
            i8cVar.channel_id = longExtra3;
            i8cVar.access_hash = intent.getLongExtra("peerAccessHash", 0L);
        } else if (longExtra5 != 0) {
            q8c q8cVar = new q8c();
            this.groupCallPeer = q8cVar;
            q8cVar.user_id = longExtra5;
            q8cVar.access_hash = intent.getLongExtra("peerAccessHash", 0L);
        }
        this.scheduleDate = intent.getIntExtra("scheduleDate", 0);
        this.isOutgoing = intent.getBooleanExtra("is_outgoing", false);
        this.videoCall = intent.getBooleanExtra("video_call", false);
        this.isVideoAvailable = intent.getBooleanExtra("can_video_call", false);
        this.notificationsDisabled = intent.getBooleanExtra("notifications_disabled", false);
        this.instantAccept = intent.getBooleanExtra("accept", false);
        boolean booleanExtra = intent.getBooleanExtra("openFragment", false);
        if (longExtra != 0) {
            this.user = mk7.w1(this.currentAccount).b2(Long.valueOf(longExtra));
        }
        if (longExtra2 != 0) {
            bxb O0 = mk7.w1(this.currentAccount).O0(Long.valueOf(longExtra2));
            this.chat = O0;
            if (qe2.T(O0)) {
                mk7.w1(this.currentAccount).o5(this.chat, this.classGuid, false, null);
            }
        }
        loadResources();
        int i3 = 0;
        while (true) {
            ProxyVideoSink[] proxyVideoSinkArr = this.localSink;
            if (i3 < proxyVideoSinkArr.length) {
                proxyVideoSinkArr[i3] = new ProxyVideoSink();
                this.remoteSink[i3] = new ProxyVideoSink();
                i3++;
            } else {
                try {
                    break;
                } catch (Exception e) {
                    ug4.g(e, true);
                }
            }
        }
        this.isHeadsetPlugged = ((AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).isWiredHeadsetOn();
        if (this.chat != null && !this.createGroupCall && mk7.w1(this.currentAccount).i1(this.chat.id, false, null) == null) {
            ug4.l("VoIPService: trying to open group call without call " + this.chat.id);
            stopSelf();
            return 2;
        }
        if (this.videoCall) {
            if (checkSelfPermission("android.permission.CAMERA") == 0) {
                this.captureDevice[0] = NativeInstance.createVideoCapturer(this.localSink[0], this.isFrontFaceCamera ? 1 : 0);
                int[] iArr = this.videoState;
                if (longExtra2 != 0) {
                    iArr[0] = 1;
                } else {
                    iArr[0] = 2;
                }
            } else {
                this.videoState[0] = 1;
            }
            if (!this.isBtHeadsetConnected && !this.isHeadsetPlugged) {
                setAudioOutput(0);
            }
        }
        if (this.user == null && this.chat == null && this.joinConference == null) {
            if (z21.a) {
                ug4.l("VoIPService: user == null AND chat == null");
            }
            stopSelf();
            return 2;
        }
        sharedInstance = this;
        ug4.d("(4) set sharedInstance = this");
        synchronized (sync) {
            if (setModeRunnable != null) {
                Utilities.e.a(setModeRunnable);
                setModeRunnable = null;
            }
        }
        VoIPGroupNotification.hide(this);
        if (this.joinConference != null) {
            if (!mk7.g1().getBoolean("callmiconstart", true)) {
                this.micMute = true;
            } else if (!gyh.d("android.permission.RECORD_AUDIO")) {
                this.micMute = true;
                gyh.e(new String[]{"android.permission.RECORD_AUDIO"}, new a82(new fq9(this, (byte) 29), (byte) 3));
            }
            startConferenceGroupCall(false, 0, null, false);
            if (!this.isBtHeadsetConnected && !this.isHeadsetPlugged) {
                setAudioOutput(0);
            }
        } else if (this.isOutgoing) {
            if (this.user != null) {
                dispatchStateChanged(14);
                if (USE_CONNECTION_SERVICE) {
                    TelecomManager telecomManager = (TelecomManager) getSystemService("telecom");
                    Bundle bundle = new Bundle();
                    Bundle bundle2 = new Bundle();
                    bundle.putParcelable("android.telecom.extra.PHONE_ACCOUNT_HANDLE", addAccountToTelecomManager());
                    bundle2.putInt("call_type", 1);
                    bundle.putBundle("android.telecom.extra.OUTGOING_CALL_EXTRAS", bundle2);
                    jx2 r = jx2.r(this.currentAccount);
                    k2d k2dVar = this.user;
                    r.g(k2dVar.id, k2dVar.first_name, k2dVar.last_name);
                    telecomManager.placeCall(Uri.fromParts("tel", "+99084" + this.user.id, null), bundle);
                } else {
                    emf emfVar = new emf(this, (byte) 22);
                    this.delayedStartOutgoingCall = emfVar;
                    nm.i3(emfVar, 2000L);
                }
            } else {
                this.micMute = true;
                startGroupCall(0, null, false);
                if (!this.isBtHeadsetConnected && !this.isHeadsetPlugged) {
                    setAudioOutput(0);
                }
            }
            if (intent.getBooleanExtra("start_incall_activity", false)) {
                Intent addFlags = new Intent(this, (Class<?>) LaunchActivity.class).setAction(this.user != null ? "voip" : "voip_chat").addFlags(TLObject.FLAG_28);
                if (this.chat != null) {
                    addFlags.putExtra("currentAccount", this.currentAccount);
                }
                startActivity(addFlags);
            }
        } else {
            ex7.e().k(ex7.F2, new Object[0]);
            olc olcVar = callIShouldHavePutIntoIntent;
            this.privateCall = olcVar;
            boolean z = olcVar != null && olcVar.video;
            this.videoCall = z;
            if (z) {
                this.isVideoAvailable = true;
                if (!this.isBtHeadsetConnected && !this.isHeadsetPlugged) {
                    setAudioOutput(0);
                }
            }
            callIShouldHavePutIntoIntent = null;
            ug4.d("(3) set VoIPService.callIShouldHavePutIntoIntent = null");
            if (this.instantAccept) {
                this.instantAccept = false;
                acceptIncomingCall();
            } else if (USE_CONNECTION_SERVICE) {
                acknowledgeCall(false);
                showNotification();
            } else {
                acknowledgeCall(true);
            }
            if (booleanExtra) {
                Activity X = nm.X(this);
                if (X == null) {
                    X = LaunchActivity.N1;
                }
                if (X == null) {
                    X = nm.X(org.telegram.messenger.a.b);
                }
                if (X != null) {
                    jlf.n(X, this.currentAccount);
                }
            }
        }
        initializeAccountRelatedThings();
        nm.h3(new emf(this, (byte) 23));
        return 2;
    }

    public void playAllowTalkSound() {
        Utilities.e.b(new emf(this, (byte) 5));
    }

    public void playConnectedSound() {
        Utilities.e.b(new zmf(this, (byte) 3));
        this.playedConnectedSound = true;
    }

    public void playStartRecordSound() {
        Utilities.e.b(new emf(this, (byte) 4));
    }

    public void processMessageUpdate(dc7 dc7Var) {
        TLRPC.Message message;
        ne2 ne2Var;
        if (dc7Var == null || (message = dc7Var.k) == null || !(message.action instanceof yec)) {
            return;
        }
        long E0 = dc7.E0(message);
        int j1 = dc7Var.j1();
        yec yecVar = (yec) dc7Var.k.action;
        oe2 oe2Var = this.groupCall;
        if (oe2Var == null || (ne2Var = (ne2) oe2Var.k.get(Long.valueOf(E0))) == null || ne2Var.a != j1) {
            return;
        }
        boolean z = (yecVar.missed || yecVar.active) ? false : true;
        if (ne2Var.a() != z) {
            ne2Var.b = z;
            this.groupCall.k.put(Long.valueOf(E0), ne2Var);
            ex7.f(this.currentAccount).k(ex7.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
        }
    }

    public void registerStateListener(StateListener stateListener) {
        if (this.stateListeners.contains(stateListener)) {
            return;
        }
        this.stateListeners.add(stateListener);
        int i = this.currentState;
        if (i != 0) {
            stateListener.onStateChanged(i);
        }
        int i2 = this.signalBarCount;
        if (i2 != 0) {
            stateListener.onSignalBarsCountChanged(i2);
        }
    }

    public void removeExtraLocalSink(VideoSink videoSink) {
        ProxyVideoSink proxyVideoSink = this.localSink[0];
        if (proxyVideoSink != null) {
            proxyVideoSink.removeExtra(videoSink);
        }
    }

    public void removeExtraRemoteSink(u3c u3cVar, boolean z, VideoSink videoSink) {
        String str = z ? u3cVar.presentationEndpoint : u3cVar.videoEndpoint;
        ProxyVideoSink proxyVideoSink = this.remoteSinks.get(str);
        if (proxyVideoSink != null) {
            proxyVideoSink.removeExtra(videoSink);
            if (proxyVideoSink.isUnused()) {
                this.remoteSinks.remove(str);
                removeIncomingVideoOutput(proxyVideoSink);
            }
        }
    }

    public void removeRemoteSink(u3c u3cVar, boolean z) {
        String str = z ? u3cVar.presentationEndpoint : u3cVar.videoEndpoint;
        ProxyVideoSink proxyVideoSink = this.remoteSinks.get(str);
        if (proxyVideoSink == null) {
            return;
        }
        if (proxyVideoSink.hasExtras()) {
            proxyVideoSink.setTarget(null);
            proxyVideoSink.setBackground(null);
        } else {
            this.remoteSinks.remove(str);
            removeIncomingVideoOutput(proxyVideoSink);
        }
    }

    public void requestFullScreen(u3c u3cVar, boolean z, boolean z2) {
        String str = z2 ? u3cVar.presentationEndpoint : u3cVar.videoEndpoint;
        if (str != null) {
            if ("unified".equals(str) && isRtmpStreamCall()) {
                return;
            }
            this.broadcastVideoCeilings.put(str, Integer.valueOf(z ? 2 : 1));
            updateBroadcastVideoRequests();
            NativeInstance[] nativeInstanceArr = this.tgVoip;
            if (z) {
                nativeInstanceArr[0].setVideoEndpointQuality(str, 2);
            } else {
                nativeInstanceArr[0].setVideoEndpointQuality(str, 1);
            }
        }
    }

    public void requestVideoCall(boolean z) {
        int i = 0;
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance == null) {
            return;
        }
        if (!z) {
            long j = this.captureDevice[0];
            if (j != 0) {
                nativeInstance.setupOutgoingVideoCreated(j);
                this.isPrivateScreencast = z;
            }
        }
        ProxyVideoSink proxyVideoSink = this.localSink[0];
        if (z) {
            i = 2;
        } else if (this.isFrontFaceCamera) {
            i = 1;
        }
        nativeInstance.setupOutgoingVideo(proxyVideoSink, i);
        this.isPrivateScreencast = z;
    }

    public void sendCallRating(int i) {
        olc olcVar = this.privateCall;
        long j = olcVar.id;
        long j2 = olcVar.access_hash;
        int i2 = this.currentAccount;
        int i3 = t9f.w0;
        sbe sbeVar = new sbe();
        sbeVar.rating = i;
        sbeVar.comment = "";
        u8c u8cVar = new u8c();
        sbeVar.peer = u8cVar;
        u8cVar.access_hash = j2;
        u8cVar.id = j;
        sbeVar.user_initiative = false;
        ConnectionsManager.getInstance(i2).sendRequest(sbeVar, new vx0(i3, (byte) 8));
    }

    public void setAudioOutput(int i) {
        CallConnection callConnection;
        if (z21.a) {
            ug4.b("setAudioOutput " + i);
        }
        VoipAudioManager voipAudioManager = VoipAudioManager.get();
        boolean z = USE_CONNECTION_SERVICE;
        int i2 = 0;
        if (!z || (callConnection = this.systemCallConnection) == null) {
            if (this.audioConfigured && !z) {
                if (i == 0) {
                    this.needSwitchToBluetoothAfterScoActivates = false;
                    if (this.bluetoothScoActive || this.bluetoothScoConnecting) {
                        voipAudioManager.stopBluetooth();
                        this.bluetoothScoActive = false;
                        this.bluetoothScoConnecting = false;
                    }
                    voipAudioManager.setBluetoothOn(false);
                    voipAudioManager.setSpeakerphoneOn(true);
                    this.audioRouteToSet = 1;
                } else if (i == 1) {
                    this.needSwitchToBluetoothAfterScoActivates = false;
                    if (this.bluetoothScoActive || this.bluetoothScoConnecting) {
                        voipAudioManager.stopBluetooth();
                        this.bluetoothScoActive = false;
                        this.bluetoothScoConnecting = false;
                    }
                    voipAudioManager.setSpeakerphoneOn(false);
                    voipAudioManager.setBluetoothOn(false);
                    this.audioRouteToSet = 0;
                } else if (i == 2) {
                    if (this.bluetoothScoActive) {
                        voipAudioManager.setBluetoothOn(true);
                        voipAudioManager.setSpeakerphoneOn(false);
                    } else {
                        this.needSwitchToBluetoothAfterScoActivates = true;
                        try {
                            voipAudioManager.startBluetooth();
                        } catch (Throwable th) {
                            ug4.g(th, true);
                        }
                    }
                    this.audioRouteToSet = 2;
                }
                updateOutputGainControlState();
            } else if (i == 0) {
                this.audioRouteToSet = 1;
                this.speakerphoneStateToSet = true;
            } else if (i == 1) {
                this.audioRouteToSet = 0;
                this.speakerphoneStateToSet = false;
            } else if (i == 2) {
                this.audioRouteToSet = 2;
                this.speakerphoneStateToSet = false;
            }
        } else if (i == 0) {
            callConnection.setAudioRoute(8);
        } else if (i == 1) {
            callConnection.setAudioRoute(5);
        } else if (i == 2) {
            callConnection.setAudioRoute(2);
        }
        ArrayList<StateListener> arrayList = this.stateListeners;
        int size = arrayList.size();
        while (i2 < size) {
            StateListener stateListener = arrayList.get(i2);
            i2++;
            stateListener.onAudioSettingsChanged();
        }
    }

    public void setAudioRoute(int i) {
        if (i == 1) {
            setAudioOutput(0);
        } else if (i == 0) {
            setAudioOutput(1);
        } else if (i == 2) {
            setAudioOutput(2);
        }
    }

    public void setBackgroundSinks(VideoSink videoSink, VideoSink videoSink2) {
        this.localSink[0].setBackground(videoSink);
        this.remoteSink[0].setBackground(videoSink2);
    }

    public void setGroupCallHash(String str) {
        if (!this.currentGroupModeStreaming || TextUtils.isEmpty(str) || str.equals(this.joinHash)) {
            return;
        }
        this.joinHash = str;
        createGroupInstance(0, false, true);
    }

    public void setGroupCallPeer(g8c g8cVar) {
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null) {
            this.groupCallPeer = g8cVar;
            oe2Var.y(g8cVar);
            dxb P0 = mk7.w1(this.currentAccount).P0(this.groupCall.c);
            if (P0 != null) {
                ukc ukcVar = this.groupCall.J;
                P0.groupcall_default_join_as = ukcVar;
                if (ukcVar != null) {
                    boolean z = P0 instanceof yxb;
                    int i = P0.flags;
                    if (z) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                } else {
                    boolean z2 = P0 instanceof yxb;
                    int i2 = P0.flags;
                    if (z2) {
                        P0.flags = i2 & (-32769);
                    } else {
                        P0.flags = i2 & (-67108865);
                    }
                }
            }
            createGroupInstance(0, true, true);
            if (this.videoState[1] == 2) {
                createGroupInstance(1, true, true);
            }
        }
    }

    public void setLocalSink(VideoSink videoSink, boolean z) {
        if (z) {
            return;
        }
        this.localSink[0].setTarget(videoSink);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0073 A[LOOP:0: B:24:0x0071->B:25:0x0073, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setMicMute(boolean z, boolean z2, boolean z3) {
        VoIPService voIPService;
        int i;
        NativeInstance nativeInstance;
        int size;
        u3c u3cVar;
        if (this.micMute == z || this.micSwitching) {
            return;
        }
        this.micMute = z;
        oe2 oe2Var = this.groupCall;
        if (oe2Var != null) {
            if (!z3 && (u3cVar = (u3c) oe2Var.d.f(getSelfId())) != null && u3cVar.muted && !u3cVar.can_self_unmute) {
                z3 = true;
            }
            if (z3) {
                voIPService = this;
                voIPService.editCallMember(t9f.h(this.currentAccount).f(), Boolean.valueOf(z), null, null, null, null);
                js3 js3Var = Utilities.e;
                emf emfVar = new emf(voIPService, (byte) 13);
                voIPService.updateNotificationRunnable = emfVar;
                js3Var.b(emfVar);
                i = 0;
                voIPService.unmutedByHold = voIPService.micMute && z2;
                nativeInstance = voIPService.convertingVoip;
                if (nativeInstance == null) {
                    nativeInstance.setMuteMicrophone(z);
                } else {
                    NativeInstance nativeInstance2 = voIPService.tgVoip[0];
                    if (nativeInstance2 != null) {
                        nativeInstance2.setMuteMicrophone(z);
                    }
                }
                ArrayList<StateListener> arrayList = voIPService.stateListeners;
                size = arrayList.size();
                while (i < size) {
                    StateListener stateListener = arrayList.get(i);
                    i++;
                    stateListener.onAudioSettingsChanged();
                }
            }
        }
        voIPService = this;
        i = 0;
        voIPService.unmutedByHold = voIPService.micMute && z2;
        nativeInstance = voIPService.convertingVoip;
        if (nativeInstance == null) {
        }
        ArrayList<StateListener> arrayList2 = voIPService.stateListeners;
        size = arrayList2.size();
        while (i < size) {
        }
    }

    public void setNoiseSupressionEnabled(boolean z) {
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance == null) {
            return;
        }
        nativeInstance.setNoiseSuppressionEnabled(z);
    }

    public void setParticipantVolume(u3c u3cVar, int i) {
        int i2;
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance == null) {
            p1a p1aVar = this.rtmpStreamPlayer;
            if (p1aVar != null) {
                p1aVar.b.post(new su(p1aVar, i / 10000.0f, (byte) 6));
                return;
            }
            return;
        }
        double d = i / 10000.0d;
        nativeInstance.setVolume(u3cVar.source, d);
        v3c v3cVar = u3cVar.presentation;
        if (v3cVar == null || (i2 = v3cVar.audio_source) == 0) {
            return;
        }
        this.tgVoip[0].setVolume(i2, d);
    }

    public void setParticipantsVolume() {
        if (this.tgVoip[0] != null) {
            int m = this.groupCall.d.m();
            for (int i = 0; i < m; i++) {
                u3c u3cVar = (u3c) this.groupCall.d.n(i);
                if (!u3cVar.self && u3cVar.source != 0 && (u3cVar.can_self_unmute || !u3cVar.muted)) {
                    if (u3cVar.muted_by_you) {
                        setParticipantVolume(u3cVar, 0);
                    } else {
                        setParticipantVolume(u3cVar, qe2.H(u3cVar));
                    }
                }
            }
        }
    }

    public void setRemoteSink(VideoSink videoSink, boolean z) {
        this.remoteSink[z ? 1 : 0].setTarget(videoSink);
    }

    public void setRtmpStreamVideoOutput(o1a o1aVar, Runnable runnable) {
        p1a rtmpStreamPlayer = getRtmpStreamPlayer();
        if (rtmpStreamPlayer == null) {
            if (runnable != null) {
                runnable.run();
            }
        } else {
            if (o1aVar == null) {
                o1aVar = this.rtmpStreamVideoSinks;
            }
            rtmpStreamPlayer.l(o1aVar, runnable);
        }
    }

    public void setSinks(VideoSink videoSink, boolean z, VideoSink videoSink2) {
        ProxyVideoSink proxyVideoSink = this.localSink[z ? 1 : 0];
        ProxyVideoSink proxyVideoSink2 = this.remoteSink[z ? 1 : 0];
        if (proxyVideoSink != null) {
            proxyVideoSink.setTarget(videoSink);
        }
        if (proxyVideoSink2 != null) {
            proxyVideoSink2.setTarget(videoSink2);
        }
    }

    public void setSwitchingCamera(boolean z, boolean z2) {
        this.switchingCamera = z;
        if (z) {
            return;
        }
        this.isFrontFaceCamera = z2;
        for (int i = 0; i < this.stateListeners.size(); i++) {
            this.stateListeners.get(i).onCameraSwitch(this.isFrontFaceCamera);
        }
    }

    public void setVideoState(boolean z, int i) {
        int i2;
        int i3 = 0;
        char c = this.groupCall != null ? z ? 1 : 0 : (char) 0;
        NativeInstance nativeInstance = this.tgVoip[c];
        if (nativeInstance != null) {
            this.videoState[c] = i;
            nativeInstance.setVideoState(i);
            long j = this.captureDevice[z ? 1 : 0];
            if (j != 0) {
                NativeInstance.setVideoStateCapturer(j, this.videoState[c]);
            }
            if (z) {
                return;
            }
            if (this.groupCall != null) {
                editCallMember(t9f.h(this.currentAccount).f(), null, Boolean.valueOf(this.videoState[0] != 2), null, null, null);
            }
            checkIsNear();
            return;
        }
        long[] jArr = this.captureDevice;
        long j2 = jArr[z ? 1 : 0];
        if (j2 != 0) {
            this.videoState[c] = i;
            NativeInstance.setVideoStateCapturer(j2, i);
            return;
        }
        if (i != 2 || (i2 = this.currentState) == 17 || i2 == 11) {
            return;
        }
        ProxyVideoSink proxyVideoSink = this.localSink[c];
        if (z) {
            i3 = 2;
        } else if (this.isFrontFaceCamera) {
            i3 = 1;
        }
        jArr[z ? 1 : 0] = NativeInstance.createVideoCapturer(proxyVideoSink, i3);
        this.videoState[c] = 2;
    }

    public void setupCaptureDevice(boolean z, boolean z2) {
        NativeInstance nativeInstance;
        if (!z) {
            long j = this.captureDevice[z ? 1 : 0];
            if (j == 0 || (nativeInstance = this.tgVoip[z ? 1 : 0]) == null) {
                return;
            }
            nativeInstance.setupOutgoingVideoCreated(j);
            this.videoState[z ? 1 : 0] = 2;
        }
        if (this.micMute == z2) {
            setMicMute(!z2, false, false);
            this.micSwitching = true;
        }
        if (this.groupCall != null) {
            editCallMember(t9f.h(this.currentAccount).f(), Boolean.valueOf(!z2), Boolean.valueOf(this.videoState[0] != 2), null, null, new emf(this, (byte) 20));
        }
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public void stopRinging() {
        synchronized (sync) {
            MediaPlayer mediaPlayer = this.ringtonePlayer;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
                this.ringtonePlayer.release();
                this.ringtonePlayer = null;
            }
        }
        Vibrator vibrator = this.vibrator;
        if (vibrator != null) {
            vibrator.cancel();
            this.vibrator = null;
        }
    }

    public void stopScreenCapture() {
        if (this.groupCall != null) {
            byte b = 1;
            if (this.videoState[1] == 2) {
                hbe hbeVar = new hbe();
                oe2 oe2Var = this.groupCall;
                hbeVar.call = oe2Var.h(oe2Var.a);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(hbeVar, new mmf(this, (byte) 6));
                NativeInstance nativeInstance = this.tgVoip[1];
                if (nativeInstance != null) {
                    Utilities.e.b(new a0a(nativeInstance, b));
                }
                this.mySource[1] = 0;
                this.tgVoip[1] = null;
                long j = this.captureDevice[1];
                if (j != 0) {
                    NativeInstance.destroyVideoCapturer(j);
                }
                this.captureDevice[1] = 0;
                this.videoState[1] = 0;
                ex7.f(j5.a(this.currentAccount).a).k(ex7.A2, new Object[0]);
            }
        }
    }

    public void swapSinks() {
        this.localSink[0].swap();
        this.remoteSink[0].swap();
    }

    public void switchCamera() {
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance != null && nativeInstance.hasVideoCapturer() && !this.switchingCamera) {
            this.switchingCamera = true;
            this.tgVoip[0].switchCamera(!this.isFrontFaceCamera);
            return;
        }
        long j = this.captureDevice[0];
        if (j == 0 || this.switchingCamera) {
            return;
        }
        NativeInstance.switchCameraCapturer(j, !this.isFrontFaceCamera);
    }

    public void switchToSpeaker() {
        nm.i3(new emf(this, (byte) 15), 500L);
    }

    public void toggleSpeakerphoneOrShowRouteSheet(Context context, boolean z, Integer num) {
        CallConnection callConnection;
        int i = 0;
        byte b = 1;
        if (isBluetoothHeadsetConnected() && hasEarpiece()) {
            dz0 h = y69.h(1, null, context, false);
            h.R = fj6.M0(2131742674, null);
            h.S = true;
            h.a0 = num;
            byte b2 = 4;
            h.Z = num != null ? (byte) 4 : (byte) 0;
            String M0 = fj6.M0(2131742909, null);
            String M02 = fj6.M0(this.isHeadsetPlugged ? 2131742911 : 2131742912, null);
            String str = this.currentBluetoothDeviceName;
            if (str == null) {
                str = fj6.M0(2131742913, null);
            }
            CharSequence[] charSequenceArr = {M0, M02, str};
            int[] iArr = {R.drawable.msg_call_speaker, this.isHeadsetPlugged ? R.drawable.calls_menu_headset : R.drawable.msg_call_earpiece, R.drawable.msg_call_bluetooth};
            s40 s40Var = new s40(this, b2);
            h.O = charSequenceArr;
            h.P = iArr;
            h.N = s40Var;
            h.setOnShowListener(new b61(h, num, b));
            if (z) {
                if (Build.VERSION.SDK_INT >= 26) {
                    h.getWindow().setType(2038);
                } else {
                    h.getWindow().setType(2003);
                }
            }
            h.show();
            return;
        }
        boolean z2 = USE_CONNECTION_SERVICE;
        if (z2 && (callConnection = this.systemCallConnection) != null && callConnection.getCallAudioState() != null) {
            boolean hasEarpiece = hasEarpiece();
            CallConnection callConnection2 = this.systemCallConnection;
            if (hasEarpiece) {
                callConnection2.setAudioRoute(callConnection2.getCallAudioState().getRoute() != 8 ? 8 : 5);
            } else {
                callConnection2.setAudioRoute(callConnection2.getCallAudioState().getRoute() == 2 ? 5 : 2);
            }
        } else {
            if (this.audioConfigured && !z2) {
                VoipAudioManager voipAudioManager = VoipAudioManager.get();
                if (hasEarpiece()) {
                    voipAudioManager.setSpeakerphoneOn(!voipAudioManager.isSpeakerphoneOn());
                } else {
                    voipAudioManager.setBluetoothOn(!voipAudioManager.isBluetoothOn());
                }
                voipAudioManager.isBluetoothAndSpeakerOnAsync(new smf(this, b));
                return;
            }
            this.speakerphoneStateToSet = !this.speakerphoneStateToSet;
        }
        ArrayList<StateListener> arrayList = this.stateListeners;
        int size = arrayList.size();
        while (i < size) {
            StateListener stateListener = arrayList.get(i);
            i++;
            stateListener.onAudioSettingsChanged();
        }
    }

    public void unregisterStateListener(StateListener stateListener) {
        this.stateListeners.remove(stateListener);
    }

    public void updateCurrentForegroundType() {
        if (this.lastForegroundType == getCurrentForegroundType() || !this.foregroundStarted) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        int i2 = this.foregroundId;
        if (i < 33) {
            startForeground(i2, this.foregroundNotification);
            return;
        }
        Notification notification = this.foregroundNotification;
        int currentForegroundType = getCurrentForegroundType();
        this.lastForegroundType = currentForegroundType;
        startForeground(i2, notification, currentForegroundType);
    }

    public void updateOutputGainControlState() {
        hasRtmpStream();
    }

    public void setSinks(VideoSink videoSink, VideoSink videoSink2) {
        setSinks(videoSink, false, videoSink2);
    }

    private void onTgVoipPreStop() {
    }

    private int getCurrentForegroundType() {
        return getCurrentForegroundType(this, this.gotMediaProjection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$createGroupInstance$71(TLObject tLObject, TLRPC.TL_error tL_error) {
    }

    @Override // android.hardware.SensorEventListener
    public void onAccuracyChanged(Sensor sensor, int i) {
    }

    public void onSignalingData(byte[] bArr) {
        if (this.privateCall == null) {
            return;
        }
        rbe rbeVar = new rbe();
        u8c u8cVar = new u8c();
        rbeVar.peer = u8cVar;
        olc olcVar = this.privateCall;
        u8cVar.access_hash = olcVar.access_hash;
        u8cVar.id = olcVar.id;
        rbeVar.data = bArr;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(rbeVar, null);
    }

    private void checkIsNear() {
        if (this.remoteVideoState == 2 || this.videoState[0] == 2) {
            checkIsNear(false);
        }
    }

    public void hangUp() {
        hangUp(0, null);
    }

    public void hangUp(int i) {
        hangUp(i, null);
    }

    public void hangUp(Runnable runnable) {
        hangUp(0, runnable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callFailed() {
        NativeInstance nativeInstance = this.tgVoip[0];
        callFailed(nativeInstance != null ? nativeInstance.getLastError() : Instance.ERROR_UNKNOWN);
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public void declineIncomingCall() {
        declineIncomingCall(1, null);
    }

    public void toggleSpeakerphoneOrShowRouteSheet(Context context, boolean z) {
        toggleSpeakerphoneOrShowRouteSheet(context, z, null);
    }

    public void startRingtoneAndVibration() {
        if (this.startedRinging) {
            return;
        }
        startRingtoneAndVibration(this.user.id);
        this.startedRinging = true;
    }

    private void showNotification() {
        if (this.user != null) {
            showNotification(getTitle(), getRoundAvatarBitmap(this, this.currentAccount, this.user));
        } else {
            showNotification(getTitle(), getRoundAvatarBitmap(this, this.currentAccount, this.chat));
        }
    }
}
