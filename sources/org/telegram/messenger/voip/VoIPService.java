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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class VoIPService extends Service implements SensorEventListener, AudioManager.OnAudioFocusChangeListener, uv7, VoIPServiceState {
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
    public static wic callIShouldHavePutIntoIntent;
    private static Runnable setModeRunnable;
    private static VoIPService sharedInstance;
    private byte[] a_or_b;
    private boolean audioConfigured;
    private AudioDeviceCallback audioDeviceCallback;
    private byte[] authKey;
    private boolean bluetoothScoActive;
    private boolean bluetoothScoConnecting;
    private boolean broadcastListenerRejoining;
    private x11 broadcastListenerSession;
    private BluetoothAdapter btAdapter;
    private int callDiscardReason;
    private int callReqId;
    private long callStartTime;
    private tub chat;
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
    public ne2 groupCall;
    private volatile CountDownLatch groupCallBottomSheetLatch;
    private p5c groupCallPeer;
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
    private h4c joinConference;
    private a1c joinConferenceCall;
    private String joinHash;
    private long keyFingerprint;
    private String lastError;
    private int lastForegroundType;
    private a1c lastGroupCallUpdate;
    private String lastLogFilePath;
    private NetworkInfo lastNetInfo;
    private SensorEvent lastSensorEvent;
    private long lastTypingTimeSend;
    private Boolean mHasEarpiece;
    private boolean micMute;
    public boolean micSwitching;
    private Boolean muteOnStart;
    private vxb myParams;
    private boolean needPlayEndSound;
    private boolean needRateCall;
    private boolean needSendDebugLog;
    private boolean needSwitchToBluetoothAfterScoActivates;
    private boolean notificationsDisabled;
    private Runnable onDestroyRunnable;
    private boolean playedConnectedSound;
    private boolean playingSound;
    private Instance.TrafficStats prevTrafficStats;
    public wic privateCall;
    private PowerManager.WakeLock proximityWakelock;
    private boolean reconnectScreenCapture;
    private MediaPlayer ringtonePlayer;
    private wz9 rtmpStreamPlayer;
    private boolean rtmpStreamPlayerStarted;
    private boolean rtmpStreamRejoining;
    private xz9 rtmpStreamVideoSinks;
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
    private qzc user;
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
    private final ArrayList<uwc> pendingSignalingData = new ArrayList<>();
    private long[] captureDevice = new long[2];
    private int[] videoState = {0, 0};
    private int remoteAudioState = 1;
    private int audioRouteToSet = 2;
    public final SharedUIParams sharedUIParams = new SharedUIParams();
    private ArrayList<wic> pendingUpdates = new ArrayList<>();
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
                tg4.g(th, true);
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
                if (y21.a) {
                    tg4.d("bt headset state = " + intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0));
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
            if (y21.a) {
                tg4.d("Bluetooth SCO state updated: " + intExtra);
            }
            if (intExtra == 0 && VoIPService.this.isBtHeadsetConnected && (Build.VERSION.SDK_INT < 31 ? !(VoIPService.this.btAdapter.isEnabled() && nuh.d("android.permission.BLUETOOTH_CONNECT") && VoIPService.this.btAdapter.getProfileConnectionState(1) == 2) : VoipAudioManager.get().findBluetoothDevice() == null)) {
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
    private final HashMap<String, d1c> waitingFrameParticipant = new HashMap<>();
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
    private final Runnable destroyConvertingRunnable = new ejf(this, 0);

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                    if (y21.a) {
                        tg4.e("Error setting audio more to normal", e);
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
            is3 is3Var = Utilities.e;
            e eVar = new e(audioManager, (byte) 1);
            VoIPService.setModeRunnable = eVar;
            is3Var.b(eVar);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    class 5 implements VideoSink {
        final /* synthetic */ String val$endpointId;
        final /* synthetic */ boolean val$screencast;

        public 5(String str, boolean z) {
            this.val$endpointId = str;
            this.val$screencast = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFrame$0(String str, VideoSink videoSink, boolean z) {
            d1c d1cVar = (d1c) VoIPService.this.waitingFrameParticipant.remove(str);
            ProxyVideoSink proxyVideoSink = (ProxyVideoSink) VoIPService.this.remoteSinks.get(str);
            if (proxyVideoSink != null && proxyVideoSink.target == videoSink && proxyVideoSink.hasExtras()) {
                proxyVideoSink.setTarget(null);
            } else if (proxyVideoSink != null && proxyVideoSink.target == videoSink) {
                VoIPService.this.proxyVideoSinkLruCache.put(str, proxyVideoSink);
                VoIPService.this.remoteSinks.remove(str);
                proxyVideoSink.setTarget(null);
            }
            if (d1cVar != null) {
                if (z) {
                    d1cVar.hasPresentationFrame = 2;
                } else {
                    d1cVar.hasCameraFrame = 2;
                }
            }
            ne2 ne2Var = VoIPService.this.groupCall;
            if (ne2Var != null) {
                ne2Var.D();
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

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    class 6 implements qz9 {
        final /* synthetic */ ne2 val$call;

        public 6(ne2 ne2Var) {
            this.val$call = ne2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRejoinRequested$1(ne2 ne2Var) {
            VoIPService voIPService = VoIPService.this;
            if (voIPService.groupCall == ne2Var) {
                voIPService.rtmpStreamRejoining = true;
                VoIPService.this.createGroupInstance(0, false, true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStreamChannels$0(ne2 ne2Var, ArrayList arrayList) {
            if (VoIPService.this.groupCall != ne2Var || ne2Var.B || arrayList.isEmpty()) {
                return;
            }
            ne2Var.g(arrayList);
            ne2Var.B = true;
        }

        @Override // qz9
        public void onRejoinRequested() {
            final ne2 ne2Var = this.val$call;
            nm.h3(new Runnable() { // from class: org.telegram.messenger.voip.g
                @Override // java.lang.Runnable
                public final void run() {
                    VoIPService.6.this.lambda$onRejoinRequested$1(ne2Var);
                }
            });
        }

        @Override // qz9
        public void onStreamChannels(final ArrayList<i1c> arrayList) {
            final ne2 ne2Var = this.val$call;
            nm.h3(new Runnable() { // from class: org.telegram.messenger.voip.h
                @Override // java.lang.Runnable
                public final void run() {
                    VoIPService.6.this.lambda$onStreamChannels$0(ne2Var, arrayList);
                }
            });
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
            if (y21.a) {
                tg4.b("ConnectionService call audio state changed: " + callAudioState);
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
            if (y21.a) {
                tg4.b("ConnectionService onCallEvent " + str);
            }
        }

        @Override // android.telecom.Connection
        public void onDisconnect() {
            if (y21.a) {
                tg4.b("ConnectionService onDisconnect");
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
            if (y21.a) {
                tg4.b("onSlience");
            }
            VoIPService.this.stopRinging();
        }

        @Override // android.telecom.Connection
        public void onStateChanged(int i) {
            super.onStateChanged(i);
            if (y21.a) {
                tg4.b("ConnectionService onStateChanged " + Connection.stateToString(i));
            }
            if (i == 4) {
                hx2.r(VoIPService.this.currentAccount).h();
                VoIPService.this.didDeleteConnectionServiceContact = true;
            }
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class ProxyVideoSink implements VideoSink {
        private VideoSink background;
        private final ArrayList<VideoSink> extras = new ArrayList<>(1);
        private long nativeInstance;
        private VideoSink target;

        private static void setParentSink(VideoSink videoSink, VideoSink videoSink2) {
            if (videoSink instanceof die) {
                ((die) videoSink).setParentSink(videoSink2);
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

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class RequestedParticipant {
        public int audioSsrc;
        public d1c participant;
        public long userId;

        public RequestedParticipant(d1c d1cVar, int i) {
            this.participant = d1cVar;
            this.audioSsrc = i;
            this.userId = d1cVar == null ? 0L : fj3.n(d1cVar.peer);
        }
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
    public static class SharedUIParams {
        public boolean cameraAlertWasShowed;
        public boolean tapToVideoTooltipWasShowed;
        public boolean wasVideoCall;
    }

    /* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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
                if (y21.a) {
                    tg4.e("Error starting permission activity", e);
                    return;
                }
                return;
            }
        }
        acceptIncomingCall();
        try {
            PendingIntent.getActivity(this, 0, new Intent(this, getUIActivityClass()).setAction("voip"), 33554432).send();
        } catch (Exception e2) {
            if (y21.a) {
                tg4.e("Error starting incall activity", e2);
            }
        }
    }

    private void acknowledgeCall(boolean z) {
        wic wicVar = this.privateCall;
        if (wicVar == null) {
            if (y21.a) {
                tg4.l("Call is null, wtf");
            }
            stopSelf();
            return;
        }
        if (wicVar instanceof gjc) {
            if (y21.a) {
                tg4.l("Call " + this.privateCall.id + " was discarded before the service started, stopping");
            }
            stopSelf();
            return;
        }
        if (v2i.b() && !v2i.a() && ((KeyguardManager) getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            if (y21.a) {
                tg4.d("MIUI: no permission to show when locked but the screen is locked. ¯\\_(ツ)_/¯");
            }
            stopSelf();
            return;
        }
        l8e l8eVar = new l8e();
        d6c d6cVar = new d6c();
        l8eVar.peer = d6cVar;
        wic wicVar2 = this.privateCall;
        d6cVar.id = wicVar2.id;
        d6cVar.access_hash = wicVar2.access_hash;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(l8eVar, new ka1(this, z, (byte) 12), 65536);
    }

    private PhoneAccountHandle addAccountToTelecomManager() {
        TelecomManager telecomManager = (TelecomManager) getSystemService("telecom");
        qzc f = b6f.h(this.currentAccount).f();
        PhoneAccountHandle phoneAccountHandle = new PhoneAccountHandle(new ComponentName(this, (Class<?>) TelegramConnectionService.class), String.valueOf(f.id));
        telecomManager.registerPhoneAccount(new PhoneAccount.Builder(phoneAccountHandle, hx2.m(0, f.first_name, f.last_name)).setCapabilities(2048).setIcon(Icon.createWithResource(this, R.drawable.ic_launcher_dr)).setHighlightColor(-13851168).addSupportedUriScheme("sip").build());
        return phoneAccountHandle;
    }

    private long addIncomingVideoOutput(String str, e1c e1cVar, ProxyVideoSink proxyVideoSink, long j) {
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
        long addIncomingVideoOutput = nativeInstance.addIncomingVideoOutput(1, str, createSsrcGroups(e1cVar), proxyVideoSink, j);
        nm.h3(new iif(this, (byte) 17));
        return addIncomingVideoOutput;
    }

    private void attachSignalingTarget(NativeInstance nativeInstance, long j) {
        synchronized (this.signalingLock) {
            this.signalingTarget = nativeInstance;
            this.signalingTargetCallId = j;
            int size = this.pendingSignalingData.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                uwc uwcVar = this.pendingSignalingData.get(i2);
                if (uwcVar.phone_call_id == j) {
                    nativeInstance.onSignalingDataReceive(uwcVar.data);
                    i++;
                }
            }
            if (y21.a && !this.pendingSignalingData.isEmpty()) {
                tg4.b("delivered " + i + " of " + this.pendingSignalingData.size() + " signaling packets received before the call instance existed");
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
            d1c d1cVar = (d1c) this.groupCall.p.get(iArr[i]);
            if (d1cVar == null && (d1cVar = (d1c) this.groupCall.q.get(iArr[i])) == null) {
                d1cVar = (d1c) this.groupCall.r.get(iArr[i]);
            }
            if (d1cVar != null && xa7.G1(d1cVar.peer) != selfId && d1cVar.source != 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(new RequestedParticipant(d1cVar, iArr[i]));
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
                    nativeInstanceArr[0].setVolume(requestedParticipant.audioSsrc, pe2.H(r0) / 10000.0d);
                }
            }
        }
    }

    private void callEnded() {
        if (y21.a) {
            tg4.b("Call " + getCallID() + " ended");
        }
        this.isCallEnded = true;
        if (this.groupCall != null && (!this.playedConnectedSound || this.onDestroyRunnable != null)) {
            this.needPlayEndSound = false;
        }
        nm.h3(new iif(this, (byte) 10));
        Utilities.e.b(new iif(this, (byte) 11));
        Runnable runnable = this.connectingSoundRunnable;
        if (runnable != null) {
            nm.r(runnable);
            this.connectingSoundRunnable = null;
        }
        int i = 700;
        if (this.needPlayEndSound) {
            this.playingSound = true;
            if (this.groupCall == null) {
                Utilities.e.b(new iif(this, (byte) 12));
            } else {
                Utilities.e.c(new iif(this, (byte) 14), 100L);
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
            if (y21.a) {
                tg4.b("Discarding failed call");
            }
            t7e t7eVar = new t7e();
            d6c d6cVar = new d6c();
            t7eVar.peer = d6cVar;
            wic wicVar = this.privateCall;
            d6cVar.access_hash = wicVar.access_hash;
            d6cVar.id = wicVar.id;
            t7eVar.duration = (int) (getCallDuration() / 1000);
            byte b = 0;
            NativeInstance nativeInstance = this.tgVoip[0];
            t7eVar.connection_id = nativeInstance != null ? nativeInstance.getPreferredRelayId() : 0L;
            t7eVar.reason = new zic(b);
            tg4.d("discardCall " + t7eVar.reason);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(t7eVar, new ag1((byte) 15));
        }
        try {
            throw new Exception("Call " + getCallID() + " failed with error: " + str);
        } catch (Exception e) {
            tg4.g(e, true);
            this.lastError = str;
            nm.h3(new iif(this, (byte) 7));
            if (TextUtils.equals(str, Instance.ERROR_LOCALIZED) && this.soundPool != null) {
                this.playingSound = true;
                Utilities.e.b(new iif(this, (byte) 8));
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
            if (y21.a) {
                tg4.b("proximity " + z);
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
                tg4.g(e, true);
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
            if (!nuh.d("android.permission.BLUETOOTH_CONNECT") || selectedRoute.getDeviceType() != 3) {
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
            tg4.g(th, true);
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
        if (y21.a) {
            h50.q(this.audioRouteToSet, new StringBuilder("configureDeviceForCall, route to set = "));
        }
        byte b = 1;
        CallAudioDevice.setPlayoutUsage(hasRtmpStream() ? 1 : 2);
        this.needPlayEndSound = true;
        AudioManager audioManager = (AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        if (!USE_CONNECTION_SERVICE) {
            Utilities.e.b(new cjf(this, audioManager, b));
        }
        SensorManager sensorManager = (SensorManager) getSystemService("sensor");
        Sensor defaultSensor = sensorManager.getDefaultSensor(8);
        if (defaultSensor != null) {
            try {
                this.proximityWakelock = ((PowerManager) getSystemService("power")).newWakeLock(32, "telegram-voip-prx");
                sensorManager.registerListener(this, defaultSensor, 3);
            } catch (Exception e) {
                if (y21.a) {
                    tg4.e("Error initializing proximity sensor", e);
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
            OpusDred.whenReadyForGroupCall(this.currentAccount, new iif(this, (byte) 24));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createGroupInstance(int i, boolean z, boolean z2) {
        boolean z3;
        String valueOf;
        a1c a1cVar;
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
                startGroupCall(nextInt, rh4.p(nextInt, "{\"fingerprints\": [], \"ufrag\": \"\", \"pwd\": \"\", \"ssrc\": ", ", \"ssrc-groups\": []}"), true);
                return;
            }
        } else if (!this.wasConnected) {
            this.reconnectScreenCapture = true;
            return;
        }
        if (this.tgVoip[i] == null) {
            ne2 ne2Var = this.groupCall;
            if (ne2Var != null) {
                valueOf = String.valueOf(ne2Var.b.id);
            } else {
                h4c h4cVar = this.joinConference;
                valueOf = h4cVar instanceof k4c ? h4cVar.slug : h4cVar instanceof i4c ? String.valueOf(h4cVar.id) : "0";
            }
            boolean[] zArr = {z2};
            boolean z4 = y21.a;
            String d = yhf.d("voip_" + i + "_" + valueOf);
            NativeInstance[] nativeInstanceArr = this.tgVoip;
            long j = this.captureDevice[i];
            boolean z5 = i == 1;
            boolean z6 = i == 0 && fna.E0;
            tg tgVar = new tg((Object) this, i, (Object) zArr, (byte) 21);
            bjf bjfVar = new bjf(this, i);
            bjf bjfVar2 = new bjf(this, i);
            boolean z7 = this.conference != null;
            ne2 ne2Var2 = this.groupCall;
            nativeInstanceArr[i] = NativeInstance.makeGroup(d, j, z5, z6, tgVar, bjfVar, bjfVar2, z7, (ne2Var2 == null || (a1cVar = ne2Var2.b) == null || !a1cVar.rtmp_stream) ? CallAudioDevice.getMode(this.currentAccount) : CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.currentAccount), i == 1 ? OpusDred.GroupSettings.NONE : OpusDred.forGroupCall(this.currentAccount));
            this.tgVoip[i].setOnStateUpdatedListener(new bjf(this, i));
            if (i == 0) {
                this.tgVoip[i].setBroadcastStateCallback(new sif(this));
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

    private NativeInstance.SsrcGroup[] createSsrcGroups(e1c e1cVar) {
        if (e1cVar.source_groups.isEmpty()) {
            return null;
        }
        int size = e1cVar.source_groups.size();
        NativeInstance.SsrcGroup[] ssrcGroupArr = new NativeInstance.SsrcGroup[size];
        for (int i = 0; i < size; i++) {
            ssrcGroupArr[i] = new NativeInstance.SsrcGroup();
            f1c f1cVar = e1cVar.source_groups.get(i);
            NativeInstance.SsrcGroup ssrcGroup = ssrcGroupArr[i];
            ssrcGroup.semantics = f1cVar.semantics;
            ssrcGroup.ssrcs = new int[f1cVar.sources.size()];
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    iArr[i2] = f1cVar.sources.get(i2).intValue();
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
            tg4.e("destroyConverting!!", new Exception());
            this.callStartTime = 0L;
            bab c = bab.c(this.currentAccount);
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
        if (y21.a) {
            tg4.b("== Call " + getCallID() + " state changed to " + i + " ==");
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
            iif iifVar = new iif(this, (byte) 0);
            if (j > 0) {
                nm.i3(iifVar, j);
            } else {
                iifVar.run();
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
            tg4.g(th, true);
        }
    }

    private NetworkInfo getActiveNetworkInfo() {
        return ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
    }

    private static int getCurrentForegroundType(ContextWrapper contextWrapper, boolean z) {
        if (Build.VERSION.SDK_INT < 29) {
            return yv7.C3;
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
            tg4.g(th, true);
        }
        if (!(tLObject instanceof qzc)) {
            tub tubVar = (tub) tLObject;
            if (tubVar != null && (chatPhoto = tubVar.photo) != null && chatPhoto.photo_small != null) {
                BitmapDrawable y = xt5.z().y(tubVar.photo.photo_small);
                if (y != null) {
                    bitmap = y.getBitmap().copy(Bitmap.Config.ARGB_8888, true);
                } else {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inMutable = true;
                        og4.I(i);
                        bitmap = BitmapFactory.decodeFile(og4.M(tubVar.photo.photo_small, null, true, true).toString(), options);
                    } catch (Throwable th2) {
                        tg4.g(th2, true);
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
        qzc qzcVar = (qzc) tLObject;
        TLRPC.UserProfilePhoto userProfilePhoto = qzcVar.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            BitmapDrawable y2 = xt5.z().y(qzcVar.photo.photo_small);
            if (y2 != null) {
                bitmap = y2.getBitmap().copy(Bitmap.Config.ARGB_8888, true);
            } else {
                try {
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inMutable = true;
                    og4.I(i);
                    bitmap = BitmapFactory.decodeFile(og4.M(qzcVar.photo.photo_small, null, true, true).toString(), options2);
                } catch (Throwable th3) {
                    tg4.g(th3, true);
                }
            }
        }
        if (bitmap == null) {
            aje.Q(context);
            sd0 sd0Var = tLObject instanceof qzc ? new sd0(0, (qzc) tLObject) : new sd0((tub) tLObject);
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
        tg4.g(th, true);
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

    private wz9 getRtmpStreamPlayer() {
        if (this.rtmpStreamPlayer == null && isRtmpStreamCall()) {
            ne2 ne2Var = this.groupCall;
            wz9 wz9Var = new wz9(this.currentAccount, ne2Var.h(ne2Var.a), getStreamDatacenterId(), new 6(ne2Var));
            this.rtmpStreamPlayer = wz9Var;
            wz9Var.k(org.telegram.messenger.a.o());
            xz9 xz9Var = new xz9();
            this.rtmpStreamVideoSinks = xz9Var;
            this.rtmpStreamPlayer.l(xz9Var, null);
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
        a1c a1cVar;
        int i;
        ne2 ne2Var = this.groupCall;
        return (ne2Var == null || (a1cVar = ne2Var.b) == null || (a1cVar.flags & 16) == 0 || (i = a1cVar.stream_dc_id) == 0) ? ConnectionsManager.DEFAULT_DATACENTER_ID : i;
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
        yv7.f(this.currentAccount).a(this, yv7.J2);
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
            if (y21.a) {
                tg4.b("InitCall: keyID=" + this.keyFingerprint);
            }
            sharedPreferences = gj7.w1(this.currentAccount).c4;
            Set<String> stringSet = sharedPreferences.getStringSet("calls_access_hashes", null);
            hashSet = stringSet != null ? new HashSet(stringSet) : new HashSet();
            hashSet.add(this.privateCall.id + " " + this.privateCall.access_hash + " " + System.currentTimeMillis());
        } catch (Exception e) {
            if (y21.a) {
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
            if (y21.a) {
                tg4.e("error starting call", e);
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
        SharedPreferences g1 = gj7.g1();
        gj7 w1 = gj7.w1(this.currentAccount);
        double d = w1.g3 / 1000.0d;
        double d2 = w1.h3 / 1000.0d;
        int convertDataSavingMode = convertDataSavingMode(g1.getInt("VoipDataSaving", yhf.c()));
        Instance.ServerConfig globalServerConfig = Instance.getGlobalServerConfig();
        boolean z3 = (z && globalServerConfig.useSystemAec) ? false : true;
        boolean z4 = (z2 && globalServerConfig.useSystemNs) ? false : true;
        boolean z5 = y21.a;
        String d3 = yhf.d("voip" + this.privateCall.id);
        String e2 = yhf.e("" + this.privateCall.id);
        wic wicVar = this.privateCall;
        boolean z6 = wicVar.p2p_allowed;
        boolean z7 = globalServerConfig.enableStunMarking;
        int i3 = wicVar.protocol.max_layer;
        vxb vxbVar = wicVar.custom_parameters;
        Instance.Config config = new Instance.Config(d, d2, convertDataSavingMode, z6, z3, z4, true, false, z7, d3, e2, i3, vxbVar != null ? vxbVar.data : "");
        this.lastLogFilePath = d3;
        String absolutePath = new File(org.telegram.messenger.a.b.getCacheDir(), "voip_persistent_state.json").getAbsolutePath();
        boolean z8 = g1.getBoolean("dbg_force_tcp_in_calls", false);
        int i4 = z8 ? 3 : 2;
        int size = this.privateCall.connections.size();
        Instance.Endpoint[] endpointArr = new Instance.Endpoint[size];
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        while (i5 < size) {
            ljc ljcVar = this.privateCall.connections.get(i5);
            int i6 = i;
            int i7 = i2;
            boolean z9 = z8;
            endpointArr[i5] = new Instance.Endpoint(ljcVar instanceof njc, ljcVar.id, ljcVar.ip, ljcVar.ipv6, ljcVar.port, i4, ljcVar.peer_tag, ljcVar.turn, ljcVar.stun, ljcVar.username, ljcVar.password, ljcVar.tcp);
            if (ljcVar instanceof mjc) {
                arrayList.add(Long.valueOf(((mjc) ljcVar).id));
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
            nm.h3(new iif(this, (byte) 18));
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
        this.tgVoip[0] = Instance.makeInstance(this.privateCall.protocol.library_versions.get(0), config, absolutePath, endpointArr, null, getNetworkType(), encryptionKey, this.remoteSink[0], this.captureDevice[0], new sif(this), CallAudioDevice.getMode(this.currentAccount), OpusDred.weightsForPrivateCall(this.currentAccount));
        this.tgVoip[0].setOnStateUpdatedListener(new sif(this));
        this.tgVoip[0].setOnSignalBarsUpdatedListener(new sif(this));
        this.tgVoip[0].setOnSignalDataListener(new sif(this));
        this.tgVoip[0].setOnRemoteMediaStateUpdatedListener(new sif(this));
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
        a1c a1cVar;
        ne2 ne2Var = this.groupCall;
        return (ne2Var == null || (a1cVar = ne2Var.b) == null || !a1cVar.rtmp_stream) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$acceptIncomingCall$100(xl7 xl7Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            callFailed();
            return;
        }
        abd abdVar = (abd) tLObject;
        if (tLObject instanceof bbd) {
            byte[] bArr = abdVar.p;
            int i = abdVar.g;
            Pattern pattern = Utilities.a;
            if (!ConnectionsManager.native_isGoodPrime(bArr, i)) {
                if (y21.a) {
                    tg4.d("stopping VoIP service, bad prime");
                }
                callFailed();
                return;
            }
            byte[] bArr2 = abdVar.p;
            xl7Var.J();
            xl7Var.y = bArr2;
            int i2 = abdVar.g;
            xl7Var.J();
            xl7Var.H = i2;
            int i3 = abdVar.version;
            xl7Var.J();
            xl7Var.x = i3;
            xl7 b0 = xl7.b0(this.currentAccount);
            xl7Var.J();
            int i4 = xl7Var.x;
            xl7Var.J();
            int i5 = xl7Var.H;
            xl7Var.J();
            b0.a.b(new ir1((Object) b0, i4, i5, (Object) xl7Var.y, (byte) 10));
        }
        byte[] bArr3 = new byte[256];
        for (int i6 = 0; i6 < 256; i6++) {
            bArr3[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ abdVar.random[i6]);
        }
        if (this.privateCall == null) {
            if (y21.a) {
                tg4.d("call is null");
            }
            callFailed();
            return;
        }
        this.a_or_b = bArr3;
        xl7Var.J();
        BigInteger valueOf = BigInteger.valueOf(xl7Var.H);
        xl7Var.J();
        BigInteger modPow = valueOf.modPow(new BigInteger(1, bArr3), new BigInteger(1, xl7Var.y));
        this.g_a_hash = this.privateCall.g_a_hash;
        byte[] byteArray = modPow.toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr4 = new byte[256];
            System.arraycopy(byteArray, 1, bArr4, 0, 256);
            byteArray = bArr4;
        }
        k7e k7eVar = new k7e();
        k7eVar.g_b = byteArray;
        d6c d6cVar = new d6c();
        k7eVar.peer = d6cVar;
        wic wicVar = this.privateCall;
        d6cVar.id = wicVar.id;
        d6cVar.access_hash = wicVar.access_hash;
        djc djcVar = new djc();
        k7eVar.protocol = djcVar;
        djcVar.udp_reflector = true;
        djcVar.udp_p2p = true;
        djcVar.min_layer = 65;
        djcVar.max_layer = Instance.getConnectionMaxLayer();
        Collections.addAll(k7eVar.protocol.library_versions, NativeInstance.getAllVersions());
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(k7eVar, new pif(this, (byte) 2), 65536);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$acceptIncomingCall$97() {
        yv7.e().k(yv7.w2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acceptIncomingCall$98(TLRPC.TL_error tL_error, TLObject tLObject) {
        if (tL_error != null) {
            if (y21.a) {
                tg4.d("Error on phone.acceptCall: " + tL_error);
            }
            callFailed();
            return;
        }
        if (y21.a) {
            tg4.l("accept call ok! " + tLObject);
        }
        wic wicVar = ((ugd) tLObject).phone_call;
        this.privateCall = wicVar;
        if (wicVar instanceof gjc) {
            onCallUpdated(wicVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acceptIncomingCall$99(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new nif(this, tL_error, tLObject, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acknowledgeCall$12(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (sharedInstance != null) {
            if (y21.a) {
                tg4.l("receivedCall response = " + tLObject);
            }
            if (tL_error != null) {
                if (y21.a) {
                    tg4.d("error on receivedCall: " + tL_error);
                }
                stopSelf();
                return;
            }
            if (USE_CONNECTION_SERVICE) {
                hx2 r = hx2.r(this.currentAccount);
                qzc qzcVar = this.user;
                r.g(qzcVar.id, qzcVar.first_name, qzcVar.last_name);
                ((TelecomManager) getSystemService("telecom")).addNewIncomingCall(addAccountToTelecomManager(), g59.i(1, "call_type"));
            }
            if (z) {
                startRinging();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acknowledgeCall$13(boolean z, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new ki7((Object) this, tLObject, (Object) tL_error, z, (byte) 20));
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
            if (y21.a) {
                tg4.d("error on phone.discardCall: " + tL_error);
                return;
            }
            return;
        }
        if (y21.a) {
            tg4.b("phone.discardCall " + tLObject);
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
                        tg4.g(th, true);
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
            tg4.g(e, true);
        }
        if (!hasRtmpStream()) {
            audioManager.setMode(3);
            nm.h3(new cjf(this, audioManager, (byte) 0));
        } else {
            audioManager.setMode(0);
            VoipAudioManager.get().setBluetoothOn(false);
            nm.h3(new u0b((byte) 18));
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
        ne2 ne2Var;
        boolean z;
        int i2;
        d1c d1cVar;
        xo6 xo6Var;
        long j;
        long j2;
        boolean z2;
        int i3;
        if (sharedInstance == null || (ne2Var = this.groupCall) == null || i != 0) {
            return;
        }
        o1 o1Var = ne2Var.Q;
        xo6 xo6Var2 = ne2Var.P;
        int currentTime = ConnectionsManager.getInstance(ne2Var.C.a).getCurrentTime();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long uptimeMillis = SystemClock.uptimeMillis();
        int i4 = 1;
        int i5 = 0;
        yv7.f(ne2Var.C.a).k(yv7.C2, Long.valueOf(elapsedRealtime));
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
                d1cVar = (d1c) ne2Var.d.f(ne2Var.i());
            } else {
                i2 = i5;
                d1cVar = (d1c) ne2Var.p.get(i6);
            }
            if (d1cVar != null) {
                boolean z5 = zArr[i2];
                d1cVar.hasVoice = z5;
                z2 = z4;
                if (z5 || elapsedRealtime - d1cVar.lastVoiceUpdateTime > 500) {
                    d1cVar.hasVoiceDelayed = z5;
                    d1cVar.lastVoiceUpdateTime = elapsedRealtime;
                }
                long G1 = xa7.G1(d1cVar.peer);
                float f = fArr[i2];
                j = elapsedRealtime;
                if (f > 0.1f) {
                    if (zArr[i2] && d1cVar.lastTypingDate + 1 < currentTime) {
                        if (j != d1cVar.lastVisibleDate) {
                            d1cVar.active_date = currentTime;
                        }
                        d1cVar.lastTypingDate = currentTime;
                        z = true;
                    }
                    d1cVar.lastSpeakTime = uptimeMillis;
                    d1cVar.amplitude = f;
                    if (xo6Var2.g(G1, null) == null) {
                        j5 j5Var = ne2Var.C;
                        if (G1 > 0) {
                            qzc b2 = gj7.w1(j5Var.a).b2(Long.valueOf(G1));
                            StringBuilder o = vs8.o(G1, "add to current speaking ", " ");
                            o.append(b2 == null ? null : b2.first_name);
                            Log.d("GroupCall", o.toString());
                            j2 = uptimeMillis;
                        } else {
                            j2 = uptimeMillis;
                            tub O0 = gj7.w1(j5Var.a).O0(Long.valueOf(-G1));
                            StringBuilder o2 = vs8.o(G1, "add to current speaking ", " ");
                            o2.append(O0 == null ? null : O0.title);
                            Log.d("GroupCall", o2.toString());
                        }
                        xo6Var2.k(G1, d1cVar);
                        z2 = true;
                    } else {
                        j2 = uptimeMillis;
                    }
                    xo6Var = xo6Var2;
                    i3 = currentTime;
                } else {
                    j2 = uptimeMillis;
                    if (j2 - d1cVar.lastSpeakTime < 500 || xo6Var2.g(G1, null) == null) {
                        xo6Var = xo6Var2;
                        i3 = currentTime;
                    } else {
                        xo6Var2.l(G1);
                        j5 j5Var2 = ne2Var.C;
                        if (G1 > 0) {
                            qzc b22 = gj7.w1(j5Var2.a).b2(Long.valueOf(G1));
                            StringBuilder o3 = vs8.o(G1, "remove from speaking ", " ");
                            o3.append(b22 == null ? null : b22.first_name);
                            Log.d("GroupCall", o3.toString());
                            xo6Var = xo6Var2;
                            i3 = currentTime;
                        } else {
                            gj7 w1 = gj7.w1(j5Var2.a);
                            xo6Var = xo6Var2;
                            i3 = currentTime;
                            tub O02 = w1.O0(Long.valueOf(-G1));
                            StringBuilder o4 = vs8.o(G1, "remove from speaking ", " ");
                            o4.append(O02 == null ? null : O02.title);
                            Log.d("GroupCall", o4.toString());
                        }
                        z2 = true;
                    }
                    d1cVar.amplitude = 0.0f;
                }
            } else {
                xo6Var = xo6Var2;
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
            xo6Var2 = xo6Var;
            currentTime = i3;
            elapsedRealtime = j;
            uptimeMillis = j2;
        }
        xo6 xo6Var3 = xo6Var2;
        boolean z6 = z4;
        ArrayList arrayList3 = arrayList;
        if (arrayList3 != null) {
            ne2Var.m(arrayList3, false, null);
        }
        if (z) {
            ne2Var.B();
            yv7.f(ne2Var.C.a).k(yv7.x2, Long.valueOf(ne2Var.c), Long.valueOf(ne2Var.b.id), Boolean.FALSE);
        }
        if (z6) {
            if (xo6Var3.m() > 0) {
                nm.r(o1Var);
                nm.i3(o1Var, 550L);
            }
            yv7.f(ne2Var.C.a).k(yv7.z2, Long.valueOf(ne2Var.c), Long.valueOf(ne2Var.b.id), Boolean.FALSE);
        }
        float f2 = 0.0f;
        boolean z7 = false;
        int i7 = 0;
        while (i7 < iArr.length) {
            if (iArr[i7] == 0) {
                if (this.chat != null && this.lastTypingTimeSend < SystemClock.uptimeMillis() - 5000 && fArr[i7] > 0.1f && zArr[i7]) {
                    this.lastTypingTimeSend = SystemClock.uptimeMillis();
                    n3e n3eVar = new n3e();
                    n3eVar.action = new ooc();
                    n3eVar.peer = gj7.o1(this.chat);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(n3eVar, new ag1((byte) 14));
                }
                yv7 e = yv7.e();
                Object[] objArr = new Object[i4];
                objArr[0] = Float.valueOf(fArr[i7]);
                e.k(yv7.W4, objArr);
            } else {
                f2 = Math.max(f2, fArr[i7]);
                z7 = true;
            }
            i7++;
            i4 = 1;
        }
        if (z7) {
            yv7.e().k(yv7.X4, Float.valueOf(f2));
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
        ne2 ne2Var;
        if (sharedInstance == null || (ne2Var = this.groupCall) == null || i != 0) {
            return;
        }
        hu0 hu0Var = new hu0((Object) this, j, (Object) iArr, (byte) 12);
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (ne2Var.p.get(iArr[i2]) == null && ne2Var.q.get(iArr[i2]) == null && ne2Var.r.get(iArr[i2]) == null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(Long.valueOf(iArr[i2]));
            }
        }
        if (arrayList != null) {
            ne2Var.m(arrayList, false, hu0Var);
        } else {
            ((VoIPService) hu0Var.c).lambda$createGroupInstance$73(hu0Var.b, (int[]) hu0Var.d, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createGroupInstance$77(boolean z, boolean z2) {
        nm.h3(new f34(this, z, z2, (byte) 3));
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
            if (y21.a) {
                tg4.d("error on phone.discardCall: " + tL_error);
                return;
            }
            return;
        }
        if (tLObject instanceof jzc) {
            gj7.w1(this.currentAccount).f4((jzc) tLObject, false);
        }
        if (y21.a) {
            tg4.b("phone.discardCall " + tLObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$editCallMember$87(int i, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            gj7.w1(j5.a(i).a).f4((ezc) tLObject, false);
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
        if (tLObject instanceof jzc) {
            gj7.w1(this.currentAccount).f4((jzc) tLObject, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hangUp$5(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject instanceof jzc) {
            gj7.w1(this.currentAccount).f4((jzc) tLObject, false);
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
        yv7.e().k(yv7.W4, Float.valueOf(Math.max(fArr[0], NativeInstance.getOwnAudioLevel())));
        yv7.e().k(yv7.X4, Float.valueOf(fArr[1]));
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
    public /* synthetic */ void lambda$onBroadcastStateChanged$17(ne2 ne2Var, NativeInstance nativeInstance) {
        if (this.groupCall == ne2Var && this.tgVoip[0] == nativeInstance) {
            this.broadcastListenerRejoining = true;
            createGroupInstance(0, false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBroadcastStateChanged$18(ne2 ne2Var, NativeInstance nativeInstance) {
        nm.h3(new ocf(this, ne2Var, nativeInstance, (byte) 7));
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
            Utilities.e.b(new ejf(this, b));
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
                            bab c = bab.c(VoIPService.this.currentAccount);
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
                    bab.c(i2).i(getStatsNetworkType(), 0, 1);
                } else {
                    bab.c(i2).g(getStatsNetworkType(), 0, 1);
                }
            }
        }
        byte b2 = 5;
        if (i == 5 && !this.isCallEnded) {
            Utilities.e.b(new ejf(this, b2));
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
        yv7.e().k(yv7.E2, new Object[0]);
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
                if (y21.a) {
                    tg4.e("Error setting audio more to normal", e);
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
        yv7.f(this.currentAccount).k(yv7.V4, new Object[0]);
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
            this.privateCall = ((ugd) tLObject).phone_call;
            initiateActualEncryptedCall();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processAcceptedCall$23(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new nif(this, tL_error, tLObject, (byte) 1));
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
        boolean z = tLObject instanceof ezc;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (!z) {
            if (!(tLObject instanceof ogd)) {
                yv7.f(this.currentAccount).k(yv7.O0, 6, tL_error.text);
                hangUp(0);
                return;
            }
            try {
                this.groupCallBottomSheetLatch.await(800L, timeUnit);
            } catch (InterruptedException e) {
                tg4.g(e, true);
            }
            ogd ogdVar = (ogd) tLObject;
            this.groupCall.v(j5Var, 0L, ogdVar);
            this.groupCall.l(true);
            gj7.w1(this.currentAccount).o4(0L, this.groupCall);
            this.conference.inputGroupCall = new i4c();
            ConferenceCall conferenceCall = this.conference;
            h4c h4cVar = conferenceCall.inputGroupCall;
            a1c a1cVar = ogdVar.call;
            h4cVar.id = a1cVar.id;
            h4cVar.access_hash = a1cVar.access_hash;
            conferenceCall.groupCall = a1cVar;
            startConferenceGroupCall(false, 0, null, false);
            HashSet<Long> hashSet = this.inviteUsersToConference;
            if (hashSet != null) {
                Iterator<Long> it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue = it.next().longValue();
                    ne2 ne2Var = this.groupCall;
                    if (ne2Var != null) {
                        ne2Var.a(longValue);
                    }
                }
            }
            lhf lhfVar = lhf.p1;
            if (lhfVar != null) {
                lhfVar.d();
            }
            mg5.O0(LaunchActivity.N1, j5.a(this.currentAccount), null, null, false, null);
            return;
        }
        ezc ezcVar = (ezc) tLObject;
        gj7.w1(this.currentAccount).q4(ezcVar.users, false);
        gj7.w1(this.currentAccount).j4(ezcVar.chats, false);
        ArrayList A0 = gj7.A0(ezcVar, hvc.class);
        int size = A0.size();
        a1c a1cVar2 = null;
        int i = 0;
        while (i < size) {
            Object obj = A0.get(i);
            i++;
            a1cVar2 = ((hvc) obj).call;
        }
        if (a1cVar2 != null) {
            try {
                this.groupCallBottomSheetLatch.await(800L, timeUnit);
            } catch (InterruptedException e2) {
                tg4.g(e2, true);
            }
            this.groupCall.w(j5Var, a1cVar2);
            this.groupCall.l(true);
            gj7.w1(this.currentAccount).o4(0L, this.groupCall);
            this.conference.inputGroupCall = new i4c();
            ConferenceCall conferenceCall2 = this.conference;
            h4c h4cVar2 = conferenceCall2.inputGroupCall;
            h4cVar2.id = a1cVar2.id;
            h4cVar2.access_hash = a1cVar2.access_hash;
            goe.a(conferenceCall2.groupCall, a1cVar2);
            conferenceCall2.groupCall = a1cVar2;
            startConferenceGroupCall(false, 0, null, false);
            HashSet<Long> hashSet2 = this.inviteUsersToConference;
            if (hashSet2 != null) {
                Iterator<Long> it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    long longValue2 = it2.next().longValue();
                    ne2 ne2Var2 = this.groupCall;
                    if (ne2Var2 != null) {
                        ne2Var2.a(longValue2);
                    }
                }
            }
            lhf lhfVar2 = lhf.p1;
            if (lhfVar2 != null) {
                lhfVar2.d();
            }
            mg5.O0(LaunchActivity.N1, j5.a(this.currentAccount), null, null, false, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$35(j5 j5Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new k0b((Object) this, (Object) tLObject, (Object) j5Var, (Object) tL_error, (byte) 28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$36(TLObject tLObject, int i, String str, TLRPC.TL_error tL_error) {
        if (!(tLObject instanceof ogd)) {
            if (tL_error != null) {
                yv7.f(this.currentAccount).k(yv7.O0, 6, tL_error.text);
                hangUp(0);
                return;
            }
            return;
        }
        ogd ogdVar = (ogd) tLObject;
        gj7.w1(this.currentAccount).q4(ogdVar.users, false);
        gj7.w1(this.currentAccount).j4(ogdVar.chats, false);
        this.groupCall.v(j5.a(this.currentAccount), 0L, ogdVar);
        ConferenceCall conferenceCall = this.conference;
        conferenceCall.groupCall = ogdVar.call;
        conferenceCall.inputGroupCall = this.joinConference;
        startConferenceGroupCall(false, i, str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$37(int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new dbb((byte) 4, i, (Object) this, (Object) tLObject, (Object) tL_error, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$38() {
        yv7.e().k(yv7.w2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$39(int i) {
        this.mySource[0] = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$40(d1c d1cVar) {
        this.mySource[0] = d1cVar.source;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$41(ezc ezcVar, long j) {
        int i;
        zsc zscVar = ezcVar.update;
        if (zscVar instanceof gwc) {
            TLRPC.Message message = ((gwc) zscVar).message;
            if (message != null && (message.action instanceof gcc)) {
                i = message.id;
            }
            i = 0;
        } else if (zscVar instanceof uvc) {
            i = ((uvc) zscVar).id;
        } else {
            if (ezcVar.updates != null) {
                for (int i2 = 0; i2 < ezcVar.updates.size(); i2++) {
                    zsc zscVar2 = ezcVar.updates.get(i2);
                    if (zscVar2 instanceof gwc) {
                        TLRPC.Message message2 = ((gwc) zscVar2).message;
                        if (message2 != null && (message2.action instanceof gcc)) {
                            i = message2.id;
                            break;
                        }
                    } else {
                        if (zscVar2 instanceof uvc) {
                            i = ((uvc) zscVar2).id;
                            break;
                        }
                    }
                }
            }
            i = 0;
        }
        ne2 ne2Var = this.groupCall;
        if (ne2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = ne2Var.k;
        Long valueOf = Long.valueOf(j);
        me2 me2Var = new me2();
        me2Var.a = i;
        me2Var.b = true;
        me2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, me2Var);
        yv7.f(this.currentAccount).k(yv7.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$42(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        gb6 gb6Var = new gb6(34, this.currentAccount, new w73(), T.getContext(), T);
        gb6Var.p1(null, arrayList, arrayList2, arrayList3, str);
        gb6Var.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$43(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, Runnable runnable) {
        if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            for (int i = 0; i < Math.min(arrayList.size(), vector.objects.size()); i++) {
                if (vector.objects.get(i) instanceof vlc) {
                    arrayList2.add(Long.valueOf(((qzc) arrayList.get(i)).id));
                }
            }
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$44(ArrayList arrayList, ArrayList arrayList2, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new oif(tLObject, arrayList, arrayList2, runnable, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$45(HashSet hashSet, String str) {
        obe obeVar = new obe();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            ne2 ne2Var = this.groupCall;
            if (ne2Var != null) {
                ne2Var.u(longValue);
            }
            arrayList.add(gj7.w1(this.currentAccount).b2(l));
            ArrayList<b9c> arrayList4 = obeVar.id;
            gj7 w1 = gj7.w1(this.currentAccount);
            arrayList4.add(w1.u1(w1.b2(l)));
        }
        qif qifVar = new qif(this, arrayList, arrayList2, arrayList3, str, (byte) 1);
        if (b6f.h(this.currentAccount).p()) {
            qifVar.run();
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(obeVar, new rif(arrayList, arrayList2, qifVar, (byte) 1));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$46(long j, HashSet hashSet, AtomicInteger atomicInteger, int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        VoIPService voIPService;
        if (tLObject instanceof ezc) {
            ezc ezcVar = (ezc) tLObject;
            gj7.w1(this.currentAccount).f4(ezcVar, false);
            voIPService = this;
            nm.h3(new uif(voIPService, ezcVar, j, (byte) 1));
        } else {
            voIPService = this;
            if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                hashSet.add(Long.valueOf(j));
            }
        }
        if (atomicInteger.incrementAndGet() != i || hashSet.isEmpty()) {
            return;
        }
        nm.h3(new vif(voIPService, hashSet, str, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$47(TLObject tLObject, wic wicVar, x7e x7eVar) {
        if (tLObject instanceof ngd) {
            ngd ngdVar = (ngd) tLObject;
            Uri parse = Uri.parse(ngdVar.link);
            boolean z = true;
            String str = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
            t7e t7eVar = new t7e();
            d6c d6cVar = new d6c();
            t7eVar.peer = d6cVar;
            d6cVar.access_hash = wicVar.access_hash;
            d6cVar.id = wicVar.id;
            ajc ajcVar = new ajc();
            t7eVar.reason = ajcVar;
            ajcVar.slug = str;
            t7eVar.duration = (int) (getCallDuration() / 1000);
            t7eVar.connection_id = 0L;
            t7eVar.video = this.inviteUsersToConferenceVideo;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(t7eVar, null);
            String str2 = ngdVar.link;
            int size = this.inviteUsersToConference.size();
            AtomicInteger atomicInteger = new AtomicInteger(0);
            HashSet hashSet = new HashSet();
            Iterator<Long> it = this.inviteUsersToConference.iterator();
            while (it.hasNext()) {
                Long next = it.next();
                long longValue = next.longValue();
                f8e f8eVar = new f8e();
                gj7 w1 = gj7.w1(this.currentAccount);
                f8eVar.user_id = w1.u1(w1.b2(next));
                f8eVar.call = x7eVar.call;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(f8eVar, new jif(this, longValue, hashSet, atomicInteger, size, str2, (byte) 0));
                z = z;
            }
            this.privateCall = null;
            yv7 f = yv7.f(this.currentAccount);
            Long valueOf = Long.valueOf(this.groupCall.b.id);
            Object[] objArr = new Object[3];
            objArr[0] = 0L;
            objArr[z ? 1 : 0] = valueOf;
            objArr[2] = Boolean.FALSE;
            f.k(yv7.x2, objArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$48(wic wicVar, x7e x7eVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new djf(this, tLObject, wicVar, x7eVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$49(ezc ezcVar, long j) {
        int i;
        zsc zscVar = ezcVar.update;
        if (zscVar instanceof gwc) {
            TLRPC.Message message = ((gwc) zscVar).message;
            if (message != null && (message.action instanceof gcc)) {
                i = message.id;
            }
            i = 0;
        } else if (zscVar instanceof uvc) {
            i = ((uvc) zscVar).id;
        } else {
            if (ezcVar.updates != null) {
                for (int i2 = 0; i2 < ezcVar.updates.size(); i2++) {
                    zsc zscVar2 = ezcVar.updates.get(i2);
                    if (zscVar2 instanceof gwc) {
                        TLRPC.Message message2 = ((gwc) zscVar2).message;
                        if (message2 != null && (message2.action instanceof gcc)) {
                            i = message2.id;
                            break;
                        }
                    } else {
                        if (zscVar2 instanceof uvc) {
                            i = ((uvc) zscVar2).id;
                            break;
                        }
                    }
                }
            }
            i = 0;
        }
        ne2 ne2Var = this.groupCall;
        if (ne2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = ne2Var.k;
        Long valueOf = Long.valueOf(j);
        me2 me2Var = new me2();
        me2Var.a = i;
        me2Var.b = true;
        me2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, me2Var);
        yv7.f(this.currentAccount).k(yv7.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$50(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        gb6 gb6Var = new gb6(34, this.currentAccount, new w73(), T.getContext(), T);
        gb6Var.p1(null, arrayList, arrayList2, arrayList3, str);
        gb6Var.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$51(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, Runnable runnable) {
        if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            for (int i = 0; i < Math.min(arrayList.size(), vector.objects.size()); i++) {
                if (vector.objects.get(i) instanceof vlc) {
                    arrayList2.add(Long.valueOf(((qzc) arrayList.get(i)).id));
                }
            }
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$52(ArrayList arrayList, ArrayList arrayList2, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new oif(tLObject, arrayList, arrayList2, runnable, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$53(HashSet hashSet, String str) {
        obe obeVar = new obe();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            ne2 ne2Var = this.groupCall;
            if (ne2Var != null) {
                ne2Var.u(longValue);
            }
            arrayList.add(gj7.w1(this.currentAccount).b2(l));
            ArrayList<b9c> arrayList4 = obeVar.id;
            gj7 w1 = gj7.w1(this.currentAccount);
            arrayList4.add(w1.u1(w1.b2(l)));
        }
        qif qifVar = new qif(this, arrayList, arrayList2, arrayList3, str, (byte) 0);
        if (b6f.h(this.currentAccount).p()) {
            qifVar.run();
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(obeVar, new rif(arrayList, arrayList2, qifVar, (byte) 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$54(long j, HashSet hashSet, AtomicInteger atomicInteger, int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 0;
        if (tLObject instanceof ezc) {
            ezc ezcVar = (ezc) tLObject;
            gj7.w1(this.currentAccount).f4(ezcVar, false);
            nm.h3(new uif(this, ezcVar, j, (byte) 0));
        } else if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
            hashSet.add(Long.valueOf(j));
        }
        if (atomicInteger.incrementAndGet() != i || hashSet.isEmpty()) {
            return;
        }
        nm.h3(new vif(this, hashSet, str, b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$55(ArrayList arrayList, boolean z) {
        boolean z2;
        wic wicVar;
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
            this.conference.applyUpdate(0, (ivc) obj, true, null);
        }
        this.conference.forcePoll();
        this.groupCall.l(z);
        startGroupCheckShortpoll();
        long j = 0;
        if (this.captureDevice[1] != 0) {
            createGroupInstance(1, false, true);
        }
        for (int i2 = 0; i2 < 2; i2++) {
            NativeInstance nativeInstance = this.tgVoip[i2];
            if (nativeInstance != null) {
                nativeInstance.setConferenceCallId(this.conference.getCallId());
            }
        }
        nm.i3(this.destroyConvertingRunnable, 5000L);
        if (this.inviteUsersToConference != null && (wicVar = this.privateCall) != null && this.groupCall != null) {
            x7e x7eVar = new x7e();
            i4c i4cVar = new i4c();
            x7eVar.call = i4cVar;
            a1c a1cVar = this.groupCall.b;
            i4cVar.id = a1cVar.id;
            i4cVar.access_hash = a1cVar.access_hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(x7eVar, new zv8(this, wicVar, x7eVar, (byte) 29));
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
                yv7 f = yv7.f(this.currentAccount);
                Long valueOf = Long.valueOf(j2);
                Long valueOf2 = Long.valueOf(this.groupCall.b.id);
                Object[] objArr = new Object[3];
                objArr[0] = valueOf;
                objArr[z3 ? 1 : 0] = valueOf2;
                objArr[2] = Boolean.FALSE;
                f.k(yv7.x2, objArr);
                return;
            }
            long j3 = jArr2[i3];
            this.groupCall.a(j3);
            f8e f8eVar = new f8e();
            ne2 ne2Var = this.groupCall;
            f8eVar.call = ne2Var.h(ne2Var.a);
            f8eVar.user_id = gj7.w1(this.currentAccount).s1(j3);
            f8eVar.video = this.videoCall;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(f8eVar, new jif(this, j3, hashSet, atomicInteger, length, str, (byte) 1));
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
            yv7.f(this.currentAccount).k(yv7.O0, 6, tL_error.text);
            hangUp(0);
        } else {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                u41.b0(T).Q(R.raw.linkbroken, 36, ki6.M0(2131751745, null)).j().s = false;
            }
            hangUp(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$57(int i, boolean z, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject == null) {
            nm.h3(new ocf(this, tL_error, str, (byte) 6));
            return;
        }
        nm.h3(new kif(this, i, (byte) 3));
        ezc ezcVar = (ezc) tLObject;
        long selfId = getSelfId();
        ArrayList A0 = gj7.A0(ezcVar, ivc.class);
        ArrayList z0 = gj7.z0(ezcVar, hvc.class);
        int size = z0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = z0.get(i2);
            i2++;
            a1c a1cVar = ((hvc) obj).call;
            ne2 ne2Var = this.groupCall;
            if (ne2Var != null) {
                ne2Var.w(j5.a(this.currentAccount), a1cVar);
            }
            ConferenceCall conferenceCall = this.conference;
            if (conferenceCall != null) {
                goe.a(conferenceCall.groupCall, a1cVar);
                conferenceCall.groupCall = a1cVar;
            }
        }
        ArrayList z02 = gj7.z0(ezcVar, mvc.class);
        int size2 = z02.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = z02.get(i3);
            i3++;
            mvc mvcVar = (mvc) obj2;
            int size3 = mvcVar.participants.size();
            int i4 = 0;
            while (true) {
                if (i4 < size3) {
                    d1c d1cVar = mvcVar.participants.get(i4);
                    if (xa7.G1(d1cVar.peer) == selfId) {
                        nm.h3(new lif(this, d1cVar, (byte) 1));
                        if (y21.a) {
                            h50.q(d1cVar.source, new StringBuilder("join source = "));
                        }
                    } else {
                        i4++;
                    }
                }
            }
        }
        ArrayList z03 = gj7.z0(ezcVar, jvc.class);
        int size4 = z03.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj3 = z03.get(i5);
            i5++;
            jvc jvcVar = (jvc) obj3;
            if (!jvcVar.presentation) {
                this.myParams = jvcVar.params;
            }
        }
        gj7.w1(this.currentAccount).f4(ezcVar, false);
        nm.h3(new c2f((Object) this, (Object) A0, z, (byte) 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$58(String str, int i, boolean z) {
        h8e h8eVar = new h8e();
        h8eVar.muted = this.micMute;
        h8eVar.video_stopped = this.videoState[0] != 2;
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall != null) {
            h8eVar.call = conferenceCall.inputGroupCall;
            h8eVar.flags |= 8;
            h8eVar.public_key = conferenceCall.getMyPublicKey();
            h8eVar.block = this.conference.getLastBlock();
        } else {
            ne2 ne2Var = this.groupCall;
            if (ne2Var != null) {
                h8eVar.call = ne2Var.h(ne2Var.a);
            }
        }
        vxb vxbVar = new vxb();
        h8eVar.params = vxbVar;
        vxbVar.data = str;
        if (!TextUtils.isEmpty(this.joinHash)) {
            h8eVar.invite_hash = this.joinHash;
            h8eVar.flags |= 2;
        }
        p5c p5cVar = this.groupCallPeer;
        if (p5cVar != null) {
            h8eVar.join_as = p5cVar;
        } else {
            z5c z5cVar = new z5c();
            h8eVar.join_as = z5cVar;
            z5cVar.user_id = b6f.h(j5.a(this.currentAccount).a).e();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(h8eVar, new ln3(i, str, this, z));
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
    public /* synthetic */ void lambda$startGroupCall$24(hvc hvcVar) {
        if (sharedInstance == null) {
            return;
        }
        a1c a1cVar = this.groupCall.b;
        a1c a1cVar2 = hvcVar.call;
        a1cVar.access_hash = a1cVar2.access_hash;
        a1cVar.id = a1cVar2.id;
        gj7 w1 = gj7.w1(this.currentAccount);
        ne2 ne2Var = this.groupCall;
        w1.o4(ne2Var.c, ne2Var);
        startGroupCall(0, null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$25(TLRPC.TL_error tL_error) {
        yv7.f(this.currentAccount).k(yv7.O0, 6, tL_error.text);
        hangUp(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startGroupCall$26(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject == null) {
            nm.h3(new mif(this, tL_error, (byte) 2));
            return;
        }
        try {
            this.groupCallBottomSheetLatch.await(800L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            tg4.g(e, true);
        }
        ezc ezcVar = (ezc) tLObject;
        int i = 0;
        while (true) {
            if (i >= ezcVar.updates.size()) {
                break;
            }
            zsc zscVar = ezcVar.updates.get(i);
            if (zscVar instanceof hvc) {
                nm.h3(new g7f((Object) this, zscVar, (byte) 27));
                break;
            }
            i++;
        }
        gj7.w1(this.currentAccount).f4(ezcVar, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startGroupCall$27() {
        yv7.e().k(yv7.w2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$28(int i) {
        this.mySource[0] = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$29(d1c d1cVar) {
        this.mySource[0] = d1cVar.source;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$30(boolean z) {
        this.groupCall.l(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startGroupCall$31(TLRPC.TL_error tL_error) {
        vub P0;
        if (!"JOIN_AS_PEER_INVALID".equals(tL_error.text)) {
            if ("GROUPCALL_SSRC_DUPLICATE_MUCH".equals(tL_error.text)) {
                createGroupInstance(0, false, false);
                return;
            }
            if ("GROUPCALL_INVALID".equals(tL_error.text) && this.chat != null) {
                gj7.w1(this.currentAccount).j3(0, this.chat.id, true);
            }
            yv7.f(this.currentAccount).k(yv7.O0, 6, tL_error.text);
            hangUp(0);
            return;
        }
        if (this.chat != null && (P0 = gj7.w1(this.currentAccount).P0(this.chat.id)) != null) {
            boolean z = P0 instanceof qvb;
            int i = P0.flags;
            if (z) {
                P0.flags = i & (-32769);
            } else {
                P0.flags = i & (-67108865);
            }
            P0.groupcall_default_join_as = null;
            y26.B1 = null;
        }
        hangUp(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$32(int i, boolean z, TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 0;
        if (tLObject == null) {
            nm.h3(new mif(this, tL_error, b));
            return;
        }
        nm.h3(new kif(this, i, b));
        ezc ezcVar = (ezc) tLObject;
        long selfId = getSelfId();
        int size = ezcVar.updates.size();
        for (int i2 = 0; i2 < size; i2++) {
            zsc zscVar = ezcVar.updates.get(i2);
            if (zscVar instanceof mvc) {
                mvc mvcVar = (mvc) zscVar;
                int size2 = mvcVar.participants.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size2) {
                        d1c d1cVar = mvcVar.participants.get(i3);
                        if (xa7.G1(d1cVar.peer) == selfId) {
                            nm.h3(new lif(this, d1cVar, b));
                            if (y21.a) {
                                h50.q(d1cVar.source, new StringBuilder("join source = "));
                            }
                        } else {
                            i3++;
                        }
                    }
                }
            } else if (zscVar instanceof jvc) {
                jvc jvcVar = (jvc) zscVar;
                if (!jvcVar.presentation) {
                    this.myParams = jvcVar.params;
                }
            }
        }
        gj7.w1(this.currentAccount).f4(ezcVar, false);
        nm.h3(new dc8((Object) this, z, (byte) 23));
        startGroupCheckShortpoll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCheckShortpoll$64(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (this.shortPollRunnable == null || sharedInstance == null || this.groupCall == null) {
            return;
        }
        if (!(tLObject instanceof ogd)) {
            if (tL_error == null || !"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                return;
            }
            stopSelf();
            return;
        }
        ogd ogdVar = (ogd) tLObject;
        gj7.w1(this.currentAccount).q4(ogdVar.users, false);
        gj7.w1(this.currentAccount).j4(ogdVar.chats, false);
        this.groupCall.w(j5.a(this.currentAccount), ogdVar.call);
        this.groupCall.l(true);
        this.shortPollRunnable = null;
        this.checkRequestId = 0;
        startGroupCheckShortpoll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCheckShortpoll$65(TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new nif(this, tLObject, tL_error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startGroupCheckShortpoll$66(TLRPC.TL_error tL_error, TLObject tLObject, l7e l7eVar) {
        boolean z;
        boolean z2;
        a1c a1cVar;
        if (this.shortPollRunnable == null || sharedInstance == null || this.groupCall == null) {
            return;
        }
        byte b = 1;
        if (this.conference != null && tL_error != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text) && this.groupCall.h(true) != null && this.groupCall.h(false) != null) {
            y7e y7eVar = new y7e();
            y7eVar.call = this.groupCall.h(false);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(y7eVar, new pif(this, b));
            return;
        }
        this.shortPollRunnable = null;
        this.checkRequestId = 0;
        if (tLObject instanceof Vector) {
            ArrayList<Integer> intArray = ((Vector) tLObject).toIntArray();
            int i = this.mySource[0];
            z2 = (i == 0 || !l7eVar.sources.contains(Integer.valueOf(i)) || intArray.contains(Integer.valueOf(this.mySource[0]))) ? false : true;
            int i2 = this.mySource[1];
            if (i2 != 0 && l7eVar.sources.contains(Integer.valueOf(i2)) && !intArray.contains(Integer.valueOf(this.mySource[1]))) {
                z = true;
            }
            z = false;
        } else {
            if (tL_error == null || tL_error.code != 400) {
                z = false;
            } else {
                int i3 = this.mySource[1];
                if (i3 == 0 || !l7eVar.sources.contains(Integer.valueOf(i3))) {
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
        if (iArr[1] == 0 && iArr[0] == 0 && ((a1cVar = this.groupCall.b) == null || !a1cVar.rtmp_stream)) {
            return;
        }
        startGroupCheckShortpoll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCheckShortpoll$67(l7e l7eVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new djf(this, tL_error, tLObject, l7eVar, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCheckShortpoll$68() {
        ne2 ne2Var;
        a1c a1cVar;
        if (this.shortPollRunnable == null || sharedInstance == null || (ne2Var = this.groupCall) == null) {
            return;
        }
        int[] iArr = this.mySource;
        int i = 0;
        if (iArr[0] == 0 && iArr[1] == 0 && ((a1cVar = ne2Var.b) == null || !a1cVar.rtmp_stream)) {
            return;
        }
        l7e l7eVar = new l7e();
        h4c h = this.groupCall.h(true);
        ne2 ne2Var2 = this.groupCall;
        if (h != null) {
            l7eVar.call = ne2Var2.h(true);
        } else {
            l7eVar.call = ne2Var2.h(false);
        }
        while (true) {
            int[] iArr2 = this.mySource;
            if (i >= iArr2.length) {
                this.checkRequestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(l7eVar, new ata(this, l7eVar, (byte) 29));
                return;
            }
            int i2 = iArr2[i];
            if (i2 != 0) {
                l7eVar.sources.add(Integer.valueOf(i2));
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOutgoingCall$10(byte[] bArr, TLObject tLObject, TLRPC.TL_error tL_error) {
        nm.h3(new k0b((uv7) this, tL_error, tLObject, (Object) bArr, (byte) 29));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startOutgoingCall$11(xl7 xl7Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        xl7 xl7Var2;
        byte b = 0;
        this.callReqId = 0;
        if (this.endCallAfterRequest) {
            callEnded();
            return;
        }
        if (tL_error != null) {
            if (y21.a) {
                tg4.d("Error on getDhConfig " + tL_error);
            }
            callFailed();
            return;
        }
        abd abdVar = (abd) tLObject;
        if (tLObject instanceof bbd) {
            byte[] bArr = abdVar.p;
            int i = abdVar.g;
            Pattern pattern = Utilities.a;
            if (!ConnectionsManager.native_isGoodPrime(bArr, i)) {
                callFailed();
                return;
            }
            byte[] bArr2 = abdVar.p;
            xl7Var.J();
            xl7Var.y = bArr2;
            int i2 = abdVar.g;
            xl7Var.J();
            xl7Var.H = i2;
            int i3 = abdVar.version;
            xl7Var.J();
            xl7Var.x = i3;
            xl7Var.J();
            int i4 = xl7Var.x;
            xl7Var.J();
            int i5 = xl7Var.H;
            xl7Var.J();
            xl7Var2 = xl7Var;
            xl7Var.a.b(new ir1((Object) xl7Var2, i4, i5, (Object) xl7Var.y, (byte) 10));
        } else {
            xl7Var2 = xl7Var;
        }
        byte[] bArr3 = new byte[256];
        for (int i6 = 0; i6 < 256; i6++) {
            bArr3[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ abdVar.random[i6]);
        }
        xl7Var2.J();
        BigInteger valueOf = BigInteger.valueOf(xl7Var2.H);
        BigInteger bigInteger = new BigInteger(1, bArr3);
        xl7Var2.J();
        byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, xl7Var2.y)).toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr4 = new byte[256];
            System.arraycopy(byteArray, 1, bArr4, 0, 256);
            byteArray = bArr4;
        }
        m8e m8eVar = new m8e();
        m8eVar.user_id = gj7.w1(this.currentAccount).u1(this.user);
        djc djcVar = new djc();
        m8eVar.protocol = djcVar;
        m8eVar.video = this.videoCall;
        djcVar.udp_p2p = true;
        djcVar.udp_reflector = true;
        djcVar.min_layer = 65;
        djcVar.max_layer = Instance.getConnectionMaxLayer();
        Collections.addAll(m8eVar.protocol.library_versions, NativeInstance.getAllVersions());
        this.g_a = byteArray;
        m8eVar.g_a_hash = Utilities.o(byteArray.length, byteArray, 0);
        m8eVar.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(m8eVar, new xif(this, bArr3, b), 65536);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startOutgoingCall$6() {
        yv7.e().k(yv7.w2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOutgoingCall$7(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (y21.a) {
            if (tL_error != null) {
                tg4.d("error on phone.discardCall: " + tL_error);
            } else {
                tg4.b("phone.discardCall " + tLObject);
            }
        }
        nm.h3(new iif(this, (byte) 26));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startOutgoingCall$8() {
        this.timeoutRunnable = null;
        t7e t7eVar = new t7e();
        d6c d6cVar = new d6c();
        t7eVar.peer = d6cVar;
        wic wicVar = this.privateCall;
        d6cVar.access_hash = wicVar.access_hash;
        d6cVar.id = wicVar.id;
        t7eVar.reason = new bjc();
        tg4.d("discardCall " + t7eVar.reason);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(t7eVar, new pif(this, (byte) 0), 65536);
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
            if (y21.a) {
                tg4.d("Error on phone.requestCall: " + tL_error);
            }
            callFailed();
            return;
        }
        this.privateCall = ((ugd) tLObject).phone_call;
        this.a_or_b = bArr;
        dispatchStateChanged(13);
        if (this.endCallAfterRequest) {
            hangUp();
            return;
        }
        if (this.pendingUpdates.size() > 0 && this.privateCall != null) {
            ArrayList<wic> arrayList = this.pendingUpdates;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                wic wicVar = arrayList.get(i2);
                i2++;
                onCallUpdated(wicVar);
            }
            this.pendingUpdates.clear();
        }
        iif iifVar = new iif(this, (byte) 21);
        this.timeoutRunnable = iifVar;
        nm.i3(iifVar, gj7.w1(this.currentAccount).e3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startRingtoneAndVibration$93(MediaPlayer mediaPlayer) {
        try {
            this.ringtonePlayer.start();
        } catch (Throwable th) {
            tg4.g(th, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startScreenCapture$60(int i) {
        this.mySource[1] = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startScreenCapture$61(ezc ezcVar) {
        if (this.tgVoip[1] != null) {
            long selfId = getSelfId();
            int size = ezcVar.updates.size();
            for (int i = 0; i < size; i++) {
                zsc zscVar = ezcVar.updates.get(i);
                if (zscVar instanceof jvc) {
                    jvc jvcVar = (jvc) zscVar;
                    if (jvcVar.presentation) {
                        this.tgVoip[1].setJoinResponsePayload(jvcVar.params.data);
                    }
                } else if (zscVar instanceof mvc) {
                    mvc mvcVar = (mvc) zscVar;
                    int size2 = mvcVar.participants.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                            d1c d1cVar = mvcVar.participants.get(i2);
                            if (xa7.G1(d1cVar.peer) == selfId) {
                                e1c e1cVar = d1cVar.presentation;
                                if (e1cVar != null) {
                                    if ((e1cVar.flags & 2) != 0) {
                                        this.mySource[1] = e1cVar.audio_source;
                                    } else {
                                        int size3 = e1cVar.source_groups.size();
                                        for (int i3 = 0; i3 < size3; i3++) {
                                            f1c f1cVar = d1cVar.presentation.source_groups.get(i3);
                                            if (f1cVar.sources.size() > 0) {
                                                this.mySource[1] = f1cVar.sources.get(0).intValue();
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
        vub P0;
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
                gj7.w1(this.currentAccount).j3(0, this.chat.id, true);
                return;
            }
        }
        if (this.chat != null && (P0 = gj7.w1(this.currentAccount).P0(this.chat.id)) != null) {
            boolean z = P0 instanceof qvb;
            int i = P0.flags;
            if (z) {
                P0.flags = i & (-32769);
            } else {
                P0.flags = i & (-67108865);
            }
            P0.groupcall_default_join_as = null;
            y26.B1 = null;
        }
        hangUp(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startScreenCapture$63(int i, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject == null) {
            nm.h3(new mif(this, tL_error, (byte) 1));
            return;
        }
        nm.h3(new kif(this, i, (byte) 4));
        ezc ezcVar = (ezc) tLObject;
        nm.h3(new g7f((Object) this, (Object) ezcVar, (byte) 26));
        gj7.w1(this.currentAccount).f4(ezcVar, false);
        startGroupCheckShortpoll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopScreenCapture$15(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            gj7.w1(this.currentAccount).f4((ezc) tLObject, false);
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
        voipAudioManager.isBluetoothAndSpeakerOnAsync(new wif(this, (byte) 0));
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
            int i2 = aje.d5;
            dz0Var.t0(i, aje.v0(null, i2, false), aje.v0(null, i2, false));
        }
        if (num != null) {
            int v0 = aje.v0(null, aje.e5, false);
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
            String str = ((vxb) tLObject).data;
            Instance.setGlobalServerConfig(str);
            sharedPreferences.edit().putString("voip_server_config", str).commit();
        }
    }

    private void loadResources() {
        CallAudioDevice.setPlayoutUsage(2);
        Utilities.e.b(new iif(this, (byte) 19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onBroadcastStateChanged, reason: merged with bridge method [inline-methods] */
    public void lambda$createGroupInstance$76(boolean z, boolean z2) {
        ne2 ne2Var;
        if (z2 || isRtmpStreamCall()) {
            return;
        }
        if (!z) {
            stopBroadcastListenerSession();
            return;
        }
        NativeInstance nativeInstance = this.tgVoip[0];
        if (this.broadcastListenerSession != null || nativeInstance == null || (ne2Var = this.groupCall) == null) {
            return;
        }
        x11 x11Var = new x11(this.currentAccount, ne2Var.h(ne2Var.a), getStreamDatacenterId(), nativeInstance, new bd8((Object) this, (Object) ne2Var, (Object) nativeInstance, (byte) 21));
        this.broadcastListenerSession = x11Var;
        byte b = 6;
        x11Var.b.post(new a6f(x11Var, org.telegram.messenger.a.o(), b));
        updateBroadcastVideoRequests();
        x11 x11Var2 = this.broadcastListenerSession;
        Handler handler = x11Var2.b;
        o11 o11Var = x11Var2.d;
        Objects.requireNonNull(o11Var);
        handler.post(new x01(o11Var, b));
    }

    private void onTgVoipStop(Instance.FinalState finalState) {
        if (this.user == null || this.privateCall == null || finalState == null) {
            return;
        }
        if (TextUtils.isEmpty(finalState.debugLog)) {
            try {
                finalState.debugLog = getStringFromFile(yhf.e(String.valueOf(this.privateCall.id)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        gj7 w1 = gj7.w1(this.currentAccount);
        VoIPDebugToSend voIPDebugToSend = w1.k1;
        if (voIPDebugToSend == null) {
            voIPDebugToSend = new VoIPDebugToSend(this.currentAccount);
            w1.k1 = voIPDebugToSend;
        }
        VoIPDebugToSend voIPDebugToSend2 = voIPDebugToSend;
        wic wicVar = this.privateCall;
        voIPDebugToSend2.push(wicVar.id, wicVar.access_hash, finalState, this.lastLogFilePath);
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
        xl7 b0 = xl7.b0(this.currentAccount);
        b0.J();
        BigInteger bigInteger = new BigInteger(1, b0.y);
        BigInteger bigInteger2 = new BigInteger(1, this.privateCall.g_b);
        if (!Utilities.x(bigInteger2, bigInteger)) {
            if (y21.a) {
                tg4.l("stopping VoIP service, bad Ga and Gb");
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
            m7e m7eVar = new m7e();
            m7eVar.g_a = this.g_a;
            m7eVar.key_fingerprint = g;
            d6c d6cVar = new d6c();
            m7eVar.peer = d6cVar;
            wic wicVar = this.privateCall;
            d6cVar.id = wicVar.id;
            d6cVar.access_hash = wicVar.access_hash;
            djc djcVar = new djc();
            m7eVar.protocol = djcVar;
            djcVar.max_layer = Instance.getConnectionMaxLayer();
            cjc cjcVar = m7eVar.protocol;
            cjcVar.min_layer = 65;
            cjcVar.udp_reflector = true;
            cjcVar.udp_p2p = true;
            Collections.addAll(cjcVar.library_versions, NativeInstance.getAllVersions());
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(m7eVar, new pif(this, (byte) 4));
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
        m7e m7eVar2 = new m7e();
        m7eVar2.g_a = this.g_a;
        m7eVar2.key_fingerprint = g2;
        d6c d6cVar2 = new d6c();
        m7eVar2.peer = d6cVar2;
        wic wicVar2 = this.privateCall;
        d6cVar2.id = wicVar2.id;
        d6cVar2.access_hash = wicVar2.access_hash;
        djc djcVar2 = new djc();
        m7eVar2.protocol = djcVar2;
        djcVar2.max_layer = Instance.getConnectionMaxLayer();
        cjc cjcVar2 = m7eVar2.protocol;
        cjcVar2.min_layer = 65;
        cjcVar2.udp_reflector = true;
        cjcVar2.udp_p2p = true;
        Collections.addAll(cjcVar2.library_versions, NativeInstance.getAllVersions());
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(m7eVar2, new pif(this, (byte) 4));
    }

    private void releaseRtmpStreamPlayer() {
        wz9 wz9Var = this.rtmpStreamPlayer;
        if (wz9Var != null) {
            xz9 xz9Var = this.rtmpStreamVideoSinks;
            ehf ehfVar = xz9Var != null ? new ehf(xz9Var, (byte) 6) : null;
            if (!wz9Var.b.post(new pz9(wz9Var, ehfVar, (byte) 1)) && ehfVar != null) {
                ehfVar.run();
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
            xz9 xz9Var = this.rtmpStreamVideoSinks;
            if (xz9Var != null) {
                xz9Var.a.remove(proxyVideoSink);
            }
        } else {
            NativeInstance nativeInstance = this.tgVoip[0];
            if (nativeInstance != null) {
                nativeInstance.removeIncomingVideoOutput(proxyVideoSink.nativeInstance);
            }
        }
        nm.h3(new iif(this, (byte) 17));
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
        Notification.Builder contentIntent = new Notification.Builder(this).setContentTitle(z ? ki6.M0(2131742742, null) : ki6.M0(2131742745, null)).setSmallIcon(R.drawable.call).setContentIntent(PendingIntent.getActivity(this, 0, intent, 33554432));
        if (Build.VERSION.SDK_INT >= 26) {
            SharedPreferences h1 = gj7.h1();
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
                    if (y21.a) {
                        tg4.b("User messed up the notification channel; deleting it and creating a proper one");
                    }
                    notificationManager.deleteNotificationChannel("incoming_calls4" + i4);
                    i4++;
                    h1.edit().putInt("calls_notification_channel", i4).commit();
                } else {
                    z2 = false;
                    if (z2) {
                        AudioAttributes build = new AudioAttributes.Builder().setContentType(4).setLegacyStreamType(2).setUsage(2).build();
                        ml.g();
                        NotificationChannel notificationChannel4 = new NotificationChannel(emb.j(i4, "incoming_calls4"), ki6.M0(2131748845, null), 4);
                        try {
                            notificationChannel4.setSound(null, build);
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                        notificationChannel4.setDescription(ki6.M0(2131748844, null));
                        notificationChannel4.enableVibration(false);
                        notificationChannel4.enableLights(false);
                        notificationChannel4.setBypassDnd(true);
                        try {
                            notificationManager.createNotificationChannel(notificationChannel4);
                        } catch (Exception e2) {
                            tg4.g(e2, true);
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
        String M0 = ki6.M0(2131742863, null);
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
        String M02 = ki6.M0(2131742949, null);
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
        if (tLObject instanceof qzc) {
            qzc qzcVar = (qzc) tLObject;
            if (!TextUtils.isEmpty(qzcVar.phone)) {
                contentIntent.addPerson("tel:" + qzcVar.phone);
            }
        }
        if (i5 >= 31) {
            Bitmap roundAvatarBitmap = getRoundAvatarBitmap(this, this.currentAccount, tLObject);
            String p = hx2.p(tLObject);
            if (TextUtils.isEmpty(p)) {
                p = "___";
            }
            contentIntent.setStyle(Notification.CallStyle.forIncomingCall(eb5.a().setName(p).setIcon(Icon.createWithAdaptiveBitmap(roundAvatarBitmap)).build(), broadcast, broadcast2));
            notification = contentIntent.build();
        } else {
            contentIntent.addAction(R.drawable.ic_call_end_white_24dp, str2, broadcast);
            contentIntent.addAction(R.drawable.call, M02, broadcast2);
            contentIntent.setContentText(str);
            RemoteViews remoteViews = new RemoteViews(getPackageName(), ki6.a0 ? R.layout.call_notification_rtl : R.layout.call_notification);
            remoteViews.setTextViewText(R.id.name, str);
            remoteViews.setViewVisibility(R.id.subtitle, 8);
            if (b6f.c() > 1) {
                qzc f = b6f.h(this.currentAccount).f();
                remoteViews.setTextViewText(R.id.title, z ? ki6.a0("VoipInVideoCallBrandingWithName", null, 2131742741, hx2.m(0, f.first_name, f.last_name)) : ki6.a0("VoipInCallBrandingWithName", null, 2131742744, hx2.m(0, f.first_name, f.last_name)));
            } else {
                remoteViews.setTextViewText(R.id.title, ki6.M0(z ? 2131742742 : 2131742745, null));
            }
            Bitmap roundAvatarBitmap2 = getRoundAvatarBitmap(this, this.currentAccount, tLObject);
            remoteViews.setTextViewText(R.id.answer_text, ki6.M0(2131742949, null));
            remoteViews.setTextViewText(R.id.decline_text, ki6.M0(2131742863, null));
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
            contentIntent.setContentTitle(ki6.M0(2131742871, null));
            if (isMicMute()) {
                i = R.drawable.voicechat_muted;
            }
            contentIntent.setSmallIcon(i);
        } else if (this.groupCall != null) {
            contentIntent.setContentTitle(ki6.M0(pe2.W(this.chat) ? 2131742740 : 2131742664, null));
            if (isMicMute()) {
                i = R.drawable.voicechat_muted;
            }
            contentIntent.setSmallIcon(i);
        } else {
            contentIntent.setContentTitle(ki6.M0(2131742710, null));
            contentIntent.setSmallIcon(R.drawable.call);
            contentIntent.setOngoing(true);
        }
        Intent intent = new Intent(this, (Class<?>) VoIPActionsReceiver.class);
        intent.setAction(getPackageName() + ".END_CALL");
        if (isConference()) {
            contentIntent.addAction(R.drawable.ic_call_end_white_24dp, ki6.M0(2131742868, null), PendingIntent.getBroadcast(this, 0, intent, 167772160));
        } else if (this.groupCall != null) {
            contentIntent.addAction(R.drawable.ic_call_end_white_24dp, ki6.M0(pe2.W(this.chat) ? 2131742916 : 2131742806, null), PendingIntent.getBroadcast(this, 0, intent, 167772160));
        } else {
            contentIntent.addAction(R.drawable.ic_call_end_white_24dp, ki6.M0(2131742857, null), PendingIntent.getBroadcast(this, 0, intent, 167772160));
        }
        contentIntent.setPriority(2);
        contentIntent.setShowWhen(false);
        if (Build.VERSION.SDK_INT >= 26) {
            contentIntent.setColor(-14143951);
            contentIntent.setColorized(true);
            xx7.c();
            contentIntent.setChannelId(xx7.n0);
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
                    tg4.g(e, true);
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
                this.groupCallPeer = gj7.q1(b6f.h(this.currentAccount).f());
            }
            byte b = 1;
            if (z) {
                j5 a = j5.a(this.currentAccount);
                this.conference = new ConferenceCall(this.currentAccount, b6f.h(a.a).e()) { // from class: org.telegram.messenger.voip.VoIPService.7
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
                ne2 ne2Var = new ne2();
                this.groupCall = ne2Var;
                ne2Var.b = new j1c();
                ne2 ne2Var2 = this.groupCall;
                a1c a1cVar = ne2Var2.b;
                a1cVar.participants_count = 0;
                a1cVar.version = 1;
                a1cVar.can_start_video = true;
                a1cVar.can_change_join_muted = true;
                a1cVar.rtmp_stream = this.isRtmpStream;
                ne2Var2.c = 0L;
                ne2Var2.C = j5.a(this.currentAccount);
                this.groupCall.y(this.groupCallPeer);
                this.groupCall.f();
                dispatchStateChanged(6);
                n7e n7eVar = new n7e();
                n7eVar.random_id = Utilities.b.nextInt();
                this.groupCallBottomSheetLatch = new CountDownLatch(1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(n7eVar, new xif(this, a, b), 65536);
                return;
            }
            if (this.conference == null) {
                int i2 = this.currentAccount;
                ConferenceCall conferenceCall = new ConferenceCall(i2, b6f.h(i2).e()) { // from class: org.telegram.messenger.voip.VoIPService.8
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
                ne2 ne2Var3 = new ne2();
                this.groupCall = ne2Var3;
                ne2Var3.a = true;
                ne2Var3.b = new j1c();
                a1c a1cVar2 = this.groupCall.b;
                a1cVar2.participants_count = 0;
                a1cVar2.version = 1;
                a1cVar2.can_start_video = true;
                a1cVar2.can_change_join_muted = true;
                a1cVar2.rtmp_stream = this.isRtmpStream;
                if (this.joinConference instanceof k4c) {
                    a1cVar2.invite_link = "https://t.me/call/" + this.joinConference.slug;
                }
                ne2 ne2Var4 = this.groupCall;
                ne2Var4.c = 0L;
                ne2Var4.C = j5.a(this.currentAccount);
                this.groupCall.y(this.groupCallPeer);
                this.groupCall.f();
                a1c a1cVar3 = this.joinConferenceCall;
                if (a1cVar3 != null) {
                    this.conference.groupCall = a1cVar3;
                    this.groupCall.w(j5.a(this.currentAccount), this.joinConferenceCall);
                    this.joinConferenceCall = null;
                }
            }
            byte b2 = 14;
            if (this.conference.groupCall == null) {
                y7e y7eVar = new y7e();
                y7eVar.call = this.joinConference;
                y7eVar.limit = 10;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(y7eVar, new uh7(this, i, str, b2));
                return;
            }
            if (str != null) {
                if (getSharedInstance() != null) {
                    if (this.groupCall == null && this.conference == null) {
                        return;
                    }
                    dispatchStateChanged(1);
                    if (y21.a) {
                        tg4.b("initital source = " + i);
                    }
                    rt1 rt1Var = new rt1((Object) this, (Object) str, i, z, (byte) 11);
                    if (z2) {
                        this.conference.reset();
                    }
                    this.conference.requestLastBlock(new g7f((Object) this, (Object) rt1Var, (byte) 28));
                    return;
                }
                return;
            }
            configureDeviceForCall();
            showNotification();
            nm.h3(new u0b(b2));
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
            lhf lhfVar = lhf.p1;
            if (lhfVar != null) {
                lhfVar.d();
            }
            mg5.O0(LaunchActivity.N1, j5.a(b6f.w0), null, null, false, null);
        }
    }

    private void startConnectingSound() {
        Utilities.e.b(new iif(this, (byte) 29));
    }

    private void startGroupCall(int i, String str, boolean z) {
        if (sharedInstance == this) {
            byte b = 2;
            if (this.createGroupCall) {
                ne2 ne2Var = new ne2();
                this.groupCall = ne2Var;
                ne2Var.b = new j1c();
                ne2 ne2Var2 = this.groupCall;
                a1c a1cVar = ne2Var2.b;
                a1cVar.participants_count = 0;
                a1cVar.version = 1;
                a1cVar.can_start_video = true;
                a1cVar.can_change_join_muted = true;
                a1cVar.rtmp_stream = this.isRtmpStream;
                ne2Var2.c = this.chat.id;
                ne2Var2.C = j5.a(this.currentAccount);
                this.groupCall.y(this.groupCallPeer);
                this.groupCall.f();
                dispatchStateChanged(6);
                o7e o7eVar = new o7e();
                o7eVar.peer = gj7.o1(this.chat);
                o7eVar.random_id = Utilities.b.nextInt();
                int i2 = this.scheduleDate;
                if (i2 != 0) {
                    o7eVar.schedule_date = i2;
                    o7eVar.flags |= 2;
                }
                o7eVar.rtmp_stream = this.isRtmpStream;
                this.groupCallBottomSheetLatch = new CountDownLatch(1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(o7eVar, new pif(this, (byte) 5), 65536);
                this.createGroupCall = false;
                return;
            }
            if (str == null) {
                if (this.groupCall == null && this.chat != null) {
                    ne2 i1 = gj7.w1(this.currentAccount).i1(this.chat.id, false, null);
                    this.groupCall = i1;
                    if (i1 != null) {
                        i1.y(this.groupCallPeer);
                    }
                }
                configureDeviceForCall();
                showNotification();
                nm.h3(new u0b((byte) 16));
                createFirstGroupInstance();
                return;
            }
            if (getSharedInstance() == null || this.groupCall == null) {
                return;
            }
            dispatchStateChanged(1);
            if (y21.a) {
                tg4.b("initital source = " + i);
            }
            h8e h8eVar = new h8e();
            h8eVar.muted = this.micMute;
            h8eVar.video_stopped = this.videoState[0] != 2;
            ne2 ne2Var3 = this.groupCall;
            h8eVar.call = ne2Var3.h(ne2Var3.a);
            vxb vxbVar = new vxb();
            h8eVar.params = vxbVar;
            vxbVar.data = str;
            if (!TextUtils.isEmpty(this.joinHash)) {
                h8eVar.invite_hash = this.joinHash;
                h8eVar.flags |= 2;
            }
            p5c p5cVar = this.groupCallPeer;
            if (p5cVar != null) {
                h8eVar.join_as = p5cVar;
            } else {
                z5c z5cVar = new z5c();
                h8eVar.join_as = z5cVar;
                z5cVar.user_id = b6f.h(j5.a(this.currentAccount).a).e();
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(h8eVar, new ge5(this, i, z, b));
        }
    }

    private void startGroupCheckShortpoll() {
        ne2 ne2Var;
        a1c a1cVar;
        if (this.shortPollRunnable != null || sharedInstance == null || (ne2Var = this.groupCall) == null) {
            return;
        }
        int[] iArr = this.mySource;
        if (iArr[0] == 0 && iArr[1] == 0 && ((a1cVar = ne2Var.b) == null || !a1cVar.rtmp_stream)) {
            return;
        }
        iif iifVar = new iif(this, (byte) 27);
        this.shortPollRunnable = iifVar;
        nm.i3(iifVar, 4000L);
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
        nm.h3(new u0b((byte) 15));
        Utilities.b.nextBytes(new byte[256]);
        yxd yxdVar = new yxd();
        yxdVar.random_length = 256;
        xl7 b0 = xl7.b0(this.currentAccount);
        b0.J();
        yxdVar.version = b0.x;
        this.callReqId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(yxdVar, new yif(this, b0, (byte) 0), 65536);
    }

    private void startRatingActivity() {
        try {
            PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) VoIPFeedbackActivity.class).putExtra("call_id", this.privateCall.id).putExtra("call_access_hash", this.privateCall.access_hash).putExtra("call_video", this.privateCall.video).putExtra("account", this.currentAccount).addFlags(805306368), 33554432).send();
        } catch (Exception e) {
            if (y21.a) {
                tg4.e("Error starting incall activity", e);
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
            if (y21.a) {
                vs8.r(this.privateCall.id, new StringBuilder("starting ringing for call "));
            }
            dispatchStateChanged(15);
            boolean z = this.notificationsDisabled;
            qzc qzcVar = this.user;
            if (!z) {
                showIncomingNotification(hx2.m(0, qzcVar.first_name, qzcVar.last_name), this.user, this.privateCall.video, 0);
                if (y21.a) {
                    tg4.b("Showing incoming call notification");
                    return;
                }
                return;
            }
            startRingtoneAndVibration(qzcVar.id);
            if (y21.a) {
                tg4.b("Starting incall activity for incoming call");
            }
            try {
                PendingIntent.getActivity(this, 12345, new Intent(this, (Class<?>) LaunchActivity.class).setAction("voip"), 33554432).send();
            } catch (Exception e) {
                if (y21.a) {
                    tg4.e("Error starting incall activity", e);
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
        SharedPreferences sharedPreferences = gj7.w1(this.currentAccount).c4;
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
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: tif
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
                tg4.g(e, true);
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
                    tg4.b("start ringtone with " + z + " " + parse);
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
            tg4.b("start ringtone with " + z + " " + parse);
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
        wz9 rtmpStreamPlayer = getRtmpStreamPlayer();
        if (rtmpStreamPlayer != null) {
            Handler handler = rtmpStreamPlayer.b;
            if (!this.rtmpStreamPlayerStarted) {
                this.rtmpStreamPlayerStarted = true;
                handler.post(new ry9(rtmpStreamPlayer, (byte) 3));
            } else if (this.rtmpStreamRejoining) {
                this.rtmpStreamRejoining = false;
                o11 o11Var = rtmpStreamPlayer.e;
                Objects.requireNonNull(o11Var);
                handler.post(new x01(o11Var, (byte) 7));
            }
        }
    }

    private void startScreenCapture(int i, String str) {
        if (getSharedInstance() == null || this.groupCall == null) {
            return;
        }
        this.mySource[1] = 0;
        i8e i8eVar = new i8e();
        ne2 ne2Var = this.groupCall;
        i8eVar.call = ne2Var.h(ne2Var.a);
        vxb vxbVar = new vxb();
        i8eVar.params = vxbVar;
        vxbVar.data = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(i8eVar, new i32(this, i, (byte) 9));
    }

    private void stopBroadcastListenerSession() {
        x11 x11Var = this.broadcastListenerSession;
        if (x11Var != null) {
            x11Var.k();
            this.broadcastListenerSession = null;
        }
        this.broadcastListenerRejoining = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBluetoothHeadsetState(boolean z) {
        if (z != this.isBtHeadsetConnected) {
            if (y21.a) {
                tg4.b("updateBluetoothHeadsetState: " + z);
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
                if (y21.a) {
                    tg4.b("SCO already active, setting audio routing");
                }
                if (!hasRtmpStream()) {
                    audioManager.setSpeakerphoneOn(false);
                    voipAudioManager.setBluetoothOn(true);
                }
            } else {
                if (y21.a) {
                    tg4.b("startBluetoothSco");
                }
                if (!hasRtmpStream()) {
                    this.needSwitchToBluetoothAfterScoActivates = true;
                    nm.i3(new ehf(voipAudioManager, (byte) 7), 500L);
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
                arrayList.add(new l11(str, num != null ? num.intValue() : 1));
            }
        }
        x11 x11Var = this.broadcastListenerSession;
        x11Var.getClass();
        x11Var.b.post(new j20(x11Var, new ArrayList(arrayList), (byte) 28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: updateConnectionState, reason: merged with bridge method [inline-methods] */
    public void lambda$createGroupInstance$75(int i, int i2, boolean z) {
        if (i == 0) {
            byte b = 5;
            byte b2 = 1;
            dispatchStateChanged((i2 == 1 || this.switchingStream) ? 3 : 5);
            if (this.switchingStream && (i2 == 0 || (i2 == 1 && z))) {
                kif kifVar = new kif(this, i, b);
                this.switchingStreamTimeoutRunnable = kifVar;
                nm.i3(kifVar, 3000L);
            }
            if (i2 == 0) {
                startGroupCheckShortpoll();
                if (!this.playedConnectedSound || this.spPlayId != 0 || this.switchingStream || this.switchingAccount) {
                    return;
                }
                Utilities.e.b(new ejf(this, b2));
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
                Utilities.e.b(new ejf(this, (byte) 2));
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
        wz9 wz9Var = this.rtmpStreamPlayer;
        if (wz9Var != null) {
            wz9Var.k(org.telegram.messenger.a.o());
        }
        x11 x11Var = this.broadcastListenerSession;
        if (x11Var != null) {
            x11Var.b.post(new a6f(x11Var, org.telegram.messenger.a.o(), (byte) 6));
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
        SharedPreferences sharedPreferences = gj7.w1(this.currentAccount).d4;
        Instance.setGlobalServerConfig(sharedPreferences.getString("voip_server_config", "{}"));
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new wxd((byte) 5), new kpa(sharedPreferences, (byte) 23));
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
                    bab.c(this.currentAccount).h(1, 0, j2);
                }
                if (j3 > 0) {
                    bab.c(this.currentAccount).f(1, 0, j3);
                }
                if (j4 > 0) {
                    bab c = bab.c(this.currentAccount);
                    NetworkInfo networkInfo = this.lastNetInfo;
                    c.h((networkInfo == null || !networkInfo.isRoaming()) ? 0 : 2, 0, j4);
                }
                if (j5 > 0) {
                    bab c2 = bab.c(this.currentAccount);
                    NetworkInfo networkInfo2 = this.lastNetInfo;
                    c2.f((networkInfo2 == null || !networkInfo2.isRoaming()) ? 0 : 2, 0, j5);
                }
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public void acceptIncomingCall() {
        updateCurrentForegroundType();
        gj7.w1(this.currentAccount).f4 = false;
        stopRinging();
        showNotification();
        configureDeviceForCall();
        startConnectingSound();
        dispatchStateChanged(12);
        nm.h3(new u0b((byte) 19));
        xl7 b0 = xl7.b0(this.currentAccount);
        yxd yxdVar = new yxd();
        yxdVar.random_length = 256;
        b0.J();
        yxdVar.version = b0.x;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(yxdVar, new yif(this, b0, (byte) 1));
    }

    public void addExtraLocalSink(VideoSink videoSink) {
        ProxyVideoSink proxyVideoSink = this.localSink[0];
        if (proxyVideoSink != null) {
            proxyVideoSink.addExtra(videoSink);
        }
    }

    public boolean addExtraRemoteSink(d1c d1cVar, boolean z, VideoSink videoSink) {
        String str = z ? d1cVar.presentationEndpoint : d1cVar.videoEndpoint;
        if (str == null || (this.tgVoip[0] == null && !isRtmpStreamCall())) {
            return false;
        }
        ProxyVideoSink proxyVideoSink = this.remoteSinks.get(str);
        if (proxyVideoSink == null) {
            proxyVideoSink = addRemoteSink(d1cVar, z, null, null);
        }
        if (proxyVideoSink == null) {
            return false;
        }
        proxyVideoSink.addExtra(videoSink);
        return true;
    }

    public ProxyVideoSink addRemoteSink(d1c d1cVar, boolean z, VideoSink videoSink, VideoSink videoSink2) {
        if (this.tgVoip[0] == null && !isRtmpStreamCall()) {
            return null;
        }
        String str = z ? d1cVar.presentationEndpoint : d1cVar.videoEndpoint;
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
        proxyVideoSink2.nativeInstance = addIncomingVideoOutput(str, z ? d1cVar.presentation : d1cVar.video, proxyVideoSink2, fj3.n(d1cVar.peer));
        return proxyVideoSink2;
    }

    public void callFailedFromConnectionService() {
        if (this.isOutgoing) {
            callFailed(Instance.ERROR_CONNECTION_SERVICE);
        } else {
            hangUp();
        }
    }

    public void checkVideoFrame(d1c d1cVar, boolean z) {
        String str = z ? d1cVar.presentationEndpoint : d1cVar.videoEndpoint;
        if (str != null) {
            if (z) {
                if (d1cVar.hasPresentationFrame != 0) {
                    return;
                }
            } else if (d1cVar.hasCameraFrame != 0) {
                return;
            }
            if (this.proxyVideoSinkLruCache.get(str) != null || (this.remoteSinks.get(str) != null && this.waitingFrameParticipant.get(str) == null)) {
                if (z) {
                    d1cVar.hasPresentationFrame = 2;
                    return;
                } else {
                    d1cVar.hasCameraFrame = 2;
                    return;
                }
            }
            if (this.waitingFrameParticipant.containsKey(str)) {
                this.waitingFrameParticipant.put(str, d1cVar);
                if (z) {
                    d1cVar.hasPresentationFrame = 1;
                    return;
                } else {
                    d1cVar.hasCameraFrame = 1;
                    return;
                }
            }
            if (z) {
                d1cVar.hasPresentationFrame = 1;
            } else {
                d1cVar.hasCameraFrame = 1;
            }
            this.waitingFrameParticipant.put(str, d1cVar);
            addRemoteSink(d1cVar, z, new 5(str, z), null);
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
        qzc qzcVar = this.user;
        this.convertingFromCallWithUserId = qzcVar != null ? qzcVar.id : 0L;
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
        nm.h3(new iif(this, (byte) 16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    public void createCaptureDevice(boolean z) {
        ?? r2;
        hhf hhfVar;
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
                yv7.f(j5.a(this.currentAccount).a).k(yv7.A2, new Object[0]);
                return;
            }
            return;
        }
        requestVideoCall(true);
        setVideoState(true, 2);
        lhf lhfVar = lhf.p1;
        if (lhfVar == null || (hhfVar = lhfVar.r0) == null) {
            return;
        }
        hhfVar.a(true, true);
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
                nm.i3(new iif(this, (byte) 25), 5000L);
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
        t7e t7eVar = new t7e();
        d6c d6cVar = new d6c();
        t7eVar.peer = d6cVar;
        wic wicVar = this.privateCall;
        d6cVar.access_hash = wicVar.access_hash;
        d6cVar.id = wicVar.id;
        t7eVar.duration = (int) (getCallDuration() / 1000);
        NativeInstance nativeInstance = this.tgVoip[0];
        t7eVar.connection_id = nativeInstance != null ? nativeInstance.getPreferredRelayId() : 0L;
        byte b3 = 3;
        if (i == 2) {
            t7eVar.reason = new zic(b2);
        } else if (i == 3) {
            t7eVar.reason = new bjc();
        } else if (i == 4) {
            t7eVar.reason = new yic();
        } else if (i != 5) {
            t7eVar.reason = new zic(b);
        } else {
            ajc ajcVar = new ajc();
            t7eVar.reason = ajcVar;
            ajcVar.slug = "";
        }
        tg4.d("discardCall " + t7eVar.reason);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(t7eVar, new pif(this, b3), 65536);
        this.onDestroyRunnable = runnable;
        callEnded();
    }

    @Override // uv7
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yv7.J2) {
            callEnded();
        }
    }

    public void editCallMember(TLObject tLObject, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Runnable runnable) {
        p5c p5cVar;
        if (tLObject == null || this.groupCall == null) {
            return;
        }
        v7e v7eVar = new v7e();
        ne2 ne2Var = this.groupCall;
        v7eVar.call = ne2Var.h(ne2Var.a);
        if (tLObject instanceof qzc) {
            qzc qzcVar = (qzc) tLObject;
            if (!n6f.D(qzcVar) || (p5cVar = this.groupCallPeer) == null) {
                v7eVar.participant = gj7.q1(qzcVar);
                if (y21.a) {
                    StringBuilder sb = new StringBuilder("edit group call part id = ");
                    sb.append(v7eVar.participant.user_id);
                    sb.append(" access_hash = ");
                    vs8.r(v7eVar.participant.user_id, sb);
                }
            } else {
                v7eVar.participant = p5cVar;
            }
        } else if (tLObject instanceof tub) {
            v7eVar.participant = gj7.o1((tub) tLObject);
            if (y21.a) {
                StringBuilder sb2 = new StringBuilder("edit group call part id = ");
                p5c p5cVar2 = v7eVar.participant;
                long j = p5cVar2.chat_id;
                if (j == 0) {
                    j = p5cVar2.channel_id;
                }
                sb2.append(j);
                sb2.append(" access_hash = ");
                vs8.r(v7eVar.participant.access_hash, sb2);
            }
        }
        if (bool != null) {
            v7eVar.muted = bool.booleanValue();
            v7eVar.flags |= 1;
        }
        if (num != null) {
            v7eVar.volume = num.intValue();
            v7eVar.flags |= 2;
        }
        if (bool3 != null) {
            v7eVar.raise_hand = bool3.booleanValue();
            v7eVar.flags |= 4;
        }
        if (bool2 != null) {
            v7eVar.video_stopped = bool2.booleanValue();
            v7eVar.flags |= 8;
        }
        if (y21.a) {
            h50.q(v7eVar.flags, new StringBuilder("edit group call flags = "));
        }
        int i = this.currentAccount;
        ConnectionsManager.getInstance(j5.a(i).a).sendRequest(v7eVar, new uh7((Object) this, i, (Object) runnable, (byte) 15));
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
        wic wicVar = this.privateCall;
        if (wicVar != null) {
            return wicVar.id;
        }
        return 0L;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public int getCallState() {
        return this.currentState;
    }

    public long getCallerId() {
        qzc qzcVar = this.user;
        if (qzcVar != null) {
            return qzcVar.id;
        }
        tub tubVar = this.chat;
        if (tubVar != null) {
            return -tubVar.id;
        }
        return 0L;
    }

    public tub getChat() {
        return this.chat;
    }

    public CallConnection getConnectionAndStartCall() {
        if (this.systemCallConnection == null) {
            if (y21.a) {
                tg4.b("creating call connection");
            }
            CallConnection callConnection = new CallConnection();
            this.systemCallConnection = callConnection;
            callConnection.setInitializing();
            if (this.isOutgoing) {
                iif iifVar = new iif(this, (byte) 6);
                this.delayedStartOutgoingCall = iifVar;
                nm.i3(iifVar, 2000L);
            }
            this.systemCallConnection.setAddress(Uri.fromParts("tel", "+99084" + this.user.id, null), 1);
            CallConnection callConnection2 = this.systemCallConnection;
            qzc qzcVar = this.user;
            callConnection2.setCallerDisplayName(hx2.m(0, qzcVar.first_name, qzcVar.last_name), 1);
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
    public a1c getGroupCall() {
        ne2 ne2Var = this.groupCall;
        if (ne2Var != null) {
            return ne2Var.b;
        }
        return null;
    }

    public CountDownLatch getGroupCallBottomSheetLatch() {
        return this.groupCallBottomSheetLatch;
    }

    public long getGroupCallID() {
        a1c a1cVar;
        ne2 ne2Var = this.groupCall;
        if (ne2Var == null || (a1cVar = ne2Var.b) == null) {
            return 0L;
        }
        return a1cVar.id;
    }

    public p5c getGroupCallPeer() {
        return this.groupCallPeer;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public ArrayList<d1c> getGroupParticipants() {
        ne2 ne2Var = this.groupCall;
        if (ne2Var != null) {
            return ne2Var.e;
        }
        return null;
    }

    public String getLastError() {
        return this.lastError;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public wic getPrivateCall() {
        return this.privateCall;
    }

    public int getRemoteAudioState() {
        return this.remoteAudioState;
    }

    public int getRemoteVideoState() {
        return this.remoteVideoState;
    }

    public long getSelfId() {
        p5c p5cVar = this.groupCallPeer;
        return p5cVar == null ? b6f.h(this.currentAccount).n : p5cVar instanceof z5c ? p5cVar.user_id : p5cVar instanceof r5c ? -p5cVar.channel_id : -p5cVar.chat_id;
    }

    public String getTitle() {
        qzc qzcVar = this.user;
        if (qzcVar != null) {
            return hx2.m(0, qzcVar.first_name, qzcVar.last_name);
        }
        tub tubVar = this.chat;
        return tubVar != null ? tubVar.title : "";
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public qzc getUser() {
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
        vub P0;
        int i2 = this.currentState;
        declineIncomingCall((i2 == 16 || (i2 == 13 && this.isOutgoing)) ? 3 : 1, runnable);
        if (this.groupCall == null || i == 2) {
            return;
        }
        if (i != 1) {
            j8e j8eVar = new j8e();
            ne2 ne2Var = this.groupCall;
            j8eVar.call = ne2Var.h(ne2Var.a);
            j8eVar.source = this.mySource[0];
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(j8eVar, new pif(this, (byte) 8));
            return;
        }
        if (this.chat != null && (P0 = gj7.w1(this.currentAccount).P0(this.chat.id)) != null) {
            P0.flags &= -2097153;
            P0.call = null;
            yv7.f(this.currentAccount).k(yv7.x2, Long.valueOf(this.chat.id), Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
        }
        u7e u7eVar = new u7e();
        ne2 ne2Var2 = this.groupCall;
        u7eVar.call = ne2Var2.h(ne2Var2.a);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(u7eVar, new pif(this, (byte) 7));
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
                    if (y21.a) {
                        tg4.e("Error while checking earpiece! ", th);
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
        wic wicVar = this.privateCall;
        if (wicVar != null) {
            return wicVar.video;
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

    public boolean isFullscreen(d1c d1cVar, boolean z) {
        if (this.currentBackgroundSink[z ? 1 : 0] != null) {
            return TextUtils.equals(this.currentBackgroundEndpointId[z ? 1 : 0], z ? d1cVar.presentationEndpoint : d1cVar.videoEndpoint);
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

    public void migrateToChat(tub tubVar) {
        this.chat = tubVar;
    }

    public boolean mutedByAdmin() {
        ne2 ne2Var = this.groupCall;
        if (ne2Var == null) {
            return false;
        }
        d1c d1cVar = (d1c) ne2Var.d.f(getSelfId());
        return (d1cVar == null || d1cVar.can_self_unmute || !d1cVar.muted || pe2.w(14, this.chat)) ? false : true;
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
    public void onCallUpdated(wic wicVar) {
        byte[] bArr;
        long g;
        if (this.user == null) {
            return;
        }
        wic wicVar2 = this.privateCall;
        if (wicVar2 == null) {
            this.pendingUpdates.add(wicVar);
            return;
        }
        if (wicVar == null) {
            return;
        }
        if (wicVar.id != wicVar2.id) {
            if (y21.a) {
                tg4.l("onCallUpdated called with wrong call id (got " + wicVar.id + ", expected " + this.privateCall.id + ")");
                return;
            }
            return;
        }
        if (wicVar.access_hash == 0) {
            wicVar.access_hash = wicVar2.access_hash;
        }
        if (y21.a) {
            tg4.b("Call updated: " + wicVar);
        }
        long j = this.privateCall.key_fingerprint;
        this.privateCall = wicVar;
        byte b = 1;
        if (wicVar instanceof gjc) {
            this.needSendDebugLog = wicVar.need_debug;
            this.needRateCall = wicVar.need_rating;
            if (y21.a) {
                tg4.b("call discarded, stopping service");
            }
            VoIPDebugToSend voIPDebugToSend = gj7.w1(this.currentAccount).k1;
            if (voIPDebugToSend != null) {
                voIPDebugToSend.done(wicVar.id, wicVar.need_debug);
            }
            xic xicVar = wicVar.reason;
            if (!(xicVar instanceof ajc)) {
                if (!(xicVar instanceof yic)) {
                    callEnded();
                    return;
                }
                dispatchStateChanged(17);
                this.playingSound = true;
                Utilities.e.b(new iif(this, b));
                nm.i3(this.afterSoundRunnable, 1500L);
                endConnectionServiceCall(1500L);
                stopSelf();
                return;
            }
            k4c k4cVar = new k4c();
            this.joinConference = k4cVar;
            k4cVar.slug = ((ajc) xicVar).slug;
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
        if (!(wicVar instanceof ejc) || this.authKey != null) {
            if ((wicVar instanceof fjc) && this.authKey == null) {
                processAcceptedCall();
                return;
            }
            if (this.currentState != 13 || wicVar.receive_date == 0) {
                return;
            }
            dispatchStateChanged(16);
            if (y21.a) {
                tg4.b("!!!!!! CALL RECEIVED");
            }
            Runnable runnable = this.connectingSoundRunnable;
            if (runnable != null) {
                nm.r(runnable);
                this.connectingSoundRunnable = null;
            }
            Utilities.e.b(new iif(this, (byte) 2));
            Runnable runnable2 = this.timeoutRunnable;
            if (runnable2 != null) {
                nm.r(runnable2);
                this.timeoutRunnable = null;
            }
            iif iifVar = new iif(this, (byte) 3);
            this.timeoutRunnable = iifVar;
            nm.i3(iifVar, gj7.w1(this.currentAccount).f3);
            return;
        }
        byte[] bArr2 = wicVar.g_a_or_b;
        if (bArr2 == null) {
            if (y21.a) {
                tg4.l("stopping VoIP service, Ga == null");
            }
            callFailed();
            return;
        }
        if (!Arrays.equals(this.g_a_hash, Utilities.o(bArr2.length, bArr2, 0))) {
            if (y21.a) {
                tg4.l("stopping VoIP service, Ga hash doesn't match");
            }
            callFailed();
            return;
        }
        this.g_a = wicVar.g_a_or_b;
        BigInteger bigInteger = new BigInteger(1, wicVar.g_a_or_b);
        xl7 b0 = xl7.b0(this.currentAccount);
        b0.J();
        BigInteger bigInteger2 = new BigInteger(1, b0.y);
        if (!Utilities.x(bigInteger, bigInteger2)) {
            if (y21.a) {
                tg4.l("stopping VoIP service, bad Ga and Gb (accepting)");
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
            if (g != wicVar.key_fingerprint) {
                initiateActualEncryptedCall();
                return;
            }
            if (y21.a) {
                tg4.l("key fingerprints don't match");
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
        if (g != wicVar.key_fingerprint) {
        }
    }

    public void onCameraFirstFrameAvailable() {
        for (int i = 0; i < this.stateListeners.size(); i++) {
            this.stateListeners.get(i).onCameraFirstFrameAvailable();
        }
    }

    public void onConnectionStateChanged(int i, boolean z) {
        nm.h3(new kif(this, i, (byte) 2));
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (y21.a) {
            tg4.b("=============== VoIPService STARTING ===============");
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
                    tg4.g(th, true);
                    this.audioDeviceCallback = null;
                }
            }
            AudioDeviceCallback audioDeviceCallback = this.audioDeviceCallback;
            if (audioDeviceCallback != null) {
                audioManager.registerAudioDeviceCallback(audioDeviceCallback, new Handler(Looper.getMainLooper()));
            }
            if (Build.VERSION.SDK_INT >= 31 && this.communicationDeviceListener == null) {
                AudioManager.OnCommunicationDeviceChangedListener onCommunicationDeviceChangedListener = new AudioManager.OnCommunicationDeviceChangedListener() { // from class: zif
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
            if (y21.a) {
                tg4.e("error initializing voip controller", e);
            }
            callFailed();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            if (callIShouldHavePutIntoIntent == null) {
                xx7.c();
                rh4.t();
                Notification.Builder showWhen = new Notification.Builder(this, xx7.n0).setContentTitle(ki6.M0(2131742935, null)).setShowWhen(false);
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
            xx7.c();
            rh4.t();
            Notification.Builder showWhen2 = new Notification.Builder(this, xx7.n0).setContentTitle(ki6.M0(2131742710, null)).setShowWhen(false);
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
        if (y21.a) {
            tg4.b("=============== VoIPService STOPPING ===============");
        }
        byte b = 1;
        stopForeground(true);
        stopRinging();
        byte b2 = 0;
        if (this.currentAccount >= 0) {
            if (org.telegram.messenger.a.x || !org.telegram.messenger.a.w) {
                gj7.w1(this.currentAccount).f4 = false;
            }
            yv7.f(this.currentAccount).n(this, yv7.J2);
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
        tg4.d("(5) set sharedInstance = null");
        Arrays.fill(this.mySource, 0);
        cancelGroupCheckShortPoll();
        nm.h3(new u0b((byte) 17));
        detachSignalingTarget();
        if (this.tgVoip[0] != null) {
            bab c = bab.c(this.currentAccount);
            int statsNetworkType = getStatsNetworkType();
            int callDuration = ((int) (getCallDuration() / 1000)) % 5;
            int[] iArr = c.n;
            iArr[statsNetworkType] = iArr[statsNetworkType] + callDuration;
            c.m();
            onTgVoipPreStop();
            if (this.tgVoip[0].isGroup()) {
                NativeInstance nativeInstance = this.tgVoip[0];
                stopBroadcastListenerSession();
                is3 is3Var = Utilities.e;
                Objects.requireNonNull(nativeInstance);
                is3Var.b(new hy9(nativeInstance, b));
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
            Utilities.e.b(new hy9(nativeInstance2, b));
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
                    is3 is3Var2 = Utilities.e;
                    ajf ajfVar = new ajf(audioManager, b2);
                    setModeRunnable = ajfVar;
                    is3Var2.b(ajfVar);
                }
                audioManager.abandonAudioFocus(this);
            }
            try {
                audioManager.unregisterMediaButtonEventReceiver(new ComponentName(this, (Class<?>) VoIPMediaButtonReceiver.class));
            } catch (Exception e) {
                tg4.g(e, true);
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
            Utilities.e.b(new iif(this, (byte) 28));
        }
        if (this.hasAudioFocus) {
            audioManager.abandonAudioFocus(this);
        }
        if (USE_CONNECTION_SERVICE) {
            if (!this.didDeleteConnectionServiceContact) {
                hx2.r(this.currentAccount).h();
            }
            CallConnection callConnection = this.systemCallConnection;
            if (callConnection != null && !this.playingSound) {
                callConnection.destroy();
            }
        }
        yhf.a = SystemClock.elapsedRealtime();
        setSinks(null, null);
        Runnable runnable3 = this.onDestroyRunnable;
        if (runnable3 != null) {
            runnable3.run();
        }
        int i2 = this.currentAccount;
        if (i2 >= 0) {
            ConnectionsManager.getInstance(i2).setAppPaused(true, false);
            if (pe2.T(this.chat)) {
                gj7.w1(this.currentAccount).q5(this.chat, this.classGuid, true, null);
            }
        }
    }

    public void onGroupCallParticipantsUpdate(mvc mvcVar) {
        ne2 ne2Var = this.groupCall;
        if (ne2Var == null || ne2Var.b.id != mvcVar.call.id) {
            return;
        }
        ne2Var.l.clear();
        this.groupCall.m.clear();
        if (this.conference != null) {
            this.groupCall.q(mvcVar, false);
            this.conference.updateParticipants(this.groupCall.e, true);
            for (int i = 0; i < this.stateListeners.size(); i++) {
                this.stateListeners.get(i).onStateChanged(getCallState());
            }
            ne2 ne2Var2 = this.groupCall;
            ne2Var2.l.addAll(this.conference.getShadyLeftParticipants(ne2Var2.e));
            ne2 ne2Var3 = this.groupCall;
            ne2Var3.m.addAll(this.conference.getShadyJoiningParticipants(ne2Var3.e));
            yv7.f(this.currentAccount).k(yv7.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
        }
        long selfId = getSelfId();
        int size = mvcVar.participants.size();
        for (int i2 = 0; i2 < size; i2++) {
            d1c d1cVar = mvcVar.participants.get(i2);
            if (d1cVar.left) {
                int i3 = d1cVar.source;
                if (i3 != 0 && i3 == this.mySource[0]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < size; i5++) {
                        d1c d1cVar2 = mvcVar.participants.get(i5);
                        if (d1cVar2.self || d1cVar2.source == this.mySource[0]) {
                            i4++;
                        }
                    }
                    if (i4 > 1) {
                        hangUp(2);
                        return;
                    }
                }
            } else if (xa7.G1(d1cVar.peer) != selfId) {
                continue;
            } else {
                int i6 = d1cVar.source;
                int i7 = this.mySource[0];
                if (i6 != i7 && i7 != 0 && i6 != 0) {
                    if (y21.a) {
                        StringBuilder sb = new StringBuilder("source mismatch my = ");
                        sb.append(this.mySource[0]);
                        sb.append(" psrc = ");
                        h50.q(d1cVar.source, sb);
                    }
                    hangUp(2);
                    return;
                }
                if (pe2.T(this.chat) && this.currentGroupModeStreaming && d1cVar.can_self_unmute) {
                    this.switchingStream = true;
                    createGroupInstance(0, false, true);
                }
                if (d1cVar.muted) {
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
    public void onGroupCallUpdated(a1c a1cVar) {
        boolean optBoolean;
        NativeInstance nativeInstance;
        x11 x11Var;
        ne2 ne2Var = this.groupCall;
        if (ne2Var != null) {
            a1c a1cVar2 = ne2Var.b;
            if (a1cVar2.id == a1cVar.id) {
                if (a1cVar2 instanceof k1c) {
                    hangUp(2);
                    return;
                }
                try {
                    if (this.myParams != null) {
                        try {
                            optBoolean = new JSONObject(this.myParams.data).optBoolean("stream");
                        } catch (Exception e) {
                            tg4.g(e, true);
                        }
                        if (this.conference != null) {
                            this.groupCall.p(a1cVar);
                        }
                        if ((this.currentState == 1 && optBoolean == this.currentGroupModeStreaming) || this.myParams == null) {
                            return;
                        }
                        boolean z = this.tgVoip[0] != null && isRtmpStreamCall();
                        nativeInstance = this.tgVoip[0];
                        if (nativeInstance != null && !z) {
                            this.lastGroupCallUpdate = a1cVar;
                            return;
                        }
                        if (this.playedConnectedSound && optBoolean != this.currentGroupModeStreaming) {
                            this.switchingStream = true;
                        }
                        this.currentGroupModeStreaming = optBoolean;
                        if (!optBoolean) {
                            a1c a1cVar3 = this.groupCall.b;
                            boolean z2 = a1cVar3 != null && a1cVar3.rtmp_stream;
                            if (nativeInstance != null) {
                                nativeInstance.prepareForStream(z2);
                            }
                            if (z2) {
                                startRtmpStreamPlayer();
                                if (this.tgVoip[0] == null) {
                                    nm.h3(new iif(this, (byte) 9));
                                }
                            } else if (this.broadcastListenerRejoining && (x11Var = this.broadcastListenerSession) != null) {
                                this.broadcastListenerRejoining = false;
                                Handler handler = x11Var.b;
                                o11 o11Var = x11Var.d;
                                Objects.requireNonNull(o11Var);
                                handler.post(new x01(o11Var, (byte) 7));
                            }
                        } else if (nativeInstance != null) {
                            nativeInstance.setJoinResponsePayload(this.myParams.data);
                        } else {
                            tg4.d("engine-free stream answered with rtc");
                        }
                        dispatchStateChanged(2);
                        return;
                    }
                    if (!optBoolean) {
                    }
                    dispatchStateChanged(2);
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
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
        this.lastGroupCallUpdate = a1cVar;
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
        yv7.e().k(yv7.P5, Boolean.valueOf(z));
    }

    public void onSignalBarCountChanged(int i) {
        nm.h3(new kif(this, i, (byte) 1));
    }

    public void onSignalingData(uwc uwcVar) {
        synchronized (this.signalingLock) {
            NativeInstance nativeInstance = this.signalingTarget;
            if (nativeInstance != null) {
                if (this.signalingTargetCallId == uwcVar.phone_call_id) {
                    nativeInstance.onSignalingDataReceive(uwcVar.data);
                }
            } else {
                if (this.pendingSignalingData.size() < 256) {
                    this.pendingSignalingData.add(uwcVar);
                }
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (sharedInstance != null) {
            if (y21.a) {
                tg4.d("Tried to start the VoIP service when it's already started");
            }
            return 2;
        }
        int intExtra = intent.getIntExtra("account", -1);
        this.currentAccount = intExtra;
        if (intExtra == -1) {
            vce.b("No account specified when starting VoIP service");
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
            this.joinConference = h4c.a(serializedData, serializedData.readInt32(true), true);
        }
        if (intent.hasExtra("mute_on_start")) {
            this.muteOnStart = Boolean.valueOf(intent.getBooleanExtra("mute_on_start", false));
        }
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("joinConferenceCall");
        if (byteArrayExtra2 != null) {
            SerializedData serializedData2 = new SerializedData(byteArrayExtra2);
            this.joinConferenceCall = a1c.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
        }
        this.inviteUsers = intent.getLongArrayExtra("inviteUsers");
        this.hasFewPeers = intent.getBooleanExtra("hasFewPeers", false);
        this.isRtmpStream = intent.getBooleanExtra("isRtmpStream", false);
        this.joinHash = intent.getStringExtra("hash");
        long longExtra3 = intent.getLongExtra("peerChannelId", 0L);
        long longExtra4 = intent.getLongExtra("peerChatId", 0L);
        long longExtra5 = intent.getLongExtra("peerUserId", 0L);
        if (longExtra4 != 0) {
            v5c v5cVar = new v5c();
            this.groupCallPeer = v5cVar;
            v5cVar.chat_id = longExtra4;
            v5cVar.access_hash = intent.getLongExtra("peerAccessHash", 0L);
        } else if (longExtra3 != 0) {
            r5c r5cVar = new r5c();
            this.groupCallPeer = r5cVar;
            r5cVar.channel_id = longExtra3;
            r5cVar.access_hash = intent.getLongExtra("peerAccessHash", 0L);
        } else if (longExtra5 != 0) {
            z5c z5cVar = new z5c();
            this.groupCallPeer = z5cVar;
            z5cVar.user_id = longExtra5;
            z5cVar.access_hash = intent.getLongExtra("peerAccessHash", 0L);
        }
        this.scheduleDate = intent.getIntExtra("scheduleDate", 0);
        this.isOutgoing = intent.getBooleanExtra("is_outgoing", false);
        this.videoCall = intent.getBooleanExtra("video_call", false);
        this.isVideoAvailable = intent.getBooleanExtra("can_video_call", false);
        this.notificationsDisabled = intent.getBooleanExtra("notifications_disabled", false);
        this.instantAccept = intent.getBooleanExtra("accept", false);
        boolean booleanExtra = intent.getBooleanExtra("openFragment", false);
        if (longExtra != 0) {
            this.user = gj7.w1(this.currentAccount).b2(Long.valueOf(longExtra));
        }
        if (longExtra2 != 0) {
            tub O0 = gj7.w1(this.currentAccount).O0(Long.valueOf(longExtra2));
            this.chat = O0;
            if (pe2.T(O0)) {
                gj7.w1(this.currentAccount).q5(this.chat, this.classGuid, false, null);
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
                    tg4.g(e, true);
                }
            }
        }
        this.isHeadsetPlugged = ((AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).isWiredHeadsetOn();
        if (this.chat != null && !this.createGroupCall && gj7.w1(this.currentAccount).i1(this.chat.id, false, null) == null) {
            tg4.l("VoIPService: trying to open group call without call " + this.chat.id);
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
            if (y21.a) {
                tg4.l("VoIPService: user == null AND chat == null");
            }
            stopSelf();
            return 2;
        }
        sharedInstance = this;
        tg4.d("(4) set sharedInstance = this");
        synchronized (sync) {
            if (setModeRunnable != null) {
                Utilities.e.a(setModeRunnable);
                setModeRunnable = null;
            }
        }
        VoIPGroupNotification.hide(this);
        if (this.joinConference != null) {
            if (!gj7.g1().getBoolean("callmiconstart", true)) {
                this.micMute = true;
            } else if (!nuh.d("android.permission.RECORD_AUDIO")) {
                this.micMute = true;
                nuh.e(new String[]{"android.permission.RECORD_AUDIO"}, new z72(new mo9(this, (byte) 29), (byte) 3));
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
                    hx2 r = hx2.r(this.currentAccount);
                    qzc qzcVar = this.user;
                    r.g(qzcVar.id, qzcVar.first_name, qzcVar.last_name);
                    telecomManager.placeCall(Uri.fromParts("tel", "+99084" + this.user.id, null), bundle);
                } else {
                    iif iifVar = new iif(this, (byte) 22);
                    this.delayedStartOutgoingCall = iifVar;
                    nm.i3(iifVar, 2000L);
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
            yv7.e().k(yv7.F2, new Object[0]);
            wic wicVar = callIShouldHavePutIntoIntent;
            this.privateCall = wicVar;
            boolean z = wicVar != null && wicVar.video;
            this.videoCall = z;
            if (z) {
                this.isVideoAvailable = true;
                if (!this.isBtHeadsetConnected && !this.isHeadsetPlugged) {
                    setAudioOutput(0);
                }
            }
            callIShouldHavePutIntoIntent = null;
            tg4.d("(3) set VoIPService.callIShouldHavePutIntoIntent = null");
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
                    lhf.n(X, this.currentAccount);
                }
            }
        }
        initializeAccountRelatedThings();
        nm.h3(new iif(this, (byte) 23));
        return 2;
    }

    public void playAllowTalkSound() {
        Utilities.e.b(new iif(this, (byte) 5));
    }

    public void playConnectedSound() {
        Utilities.e.b(new ejf(this, (byte) 3));
        this.playedConnectedSound = true;
    }

    public void playStartRecordSound() {
        Utilities.e.b(new iif(this, (byte) 4));
    }

    public void processMessageUpdate(xa7 xa7Var) {
        TLRPC.Message message;
        me2 me2Var;
        if (xa7Var == null || (message = xa7Var.k) == null || !(message.action instanceof gcc)) {
            return;
        }
        long E0 = xa7.E0(message);
        int j1 = xa7Var.j1();
        gcc gccVar = (gcc) xa7Var.k.action;
        ne2 ne2Var = this.groupCall;
        if (ne2Var == null || (me2Var = (me2) ne2Var.k.get(Long.valueOf(E0))) == null || me2Var.a != j1) {
            return;
        }
        boolean z = (gccVar.missed || gccVar.active) ? false : true;
        if (me2Var.a() != z) {
            me2Var.b = z;
            this.groupCall.k.put(Long.valueOf(E0), me2Var);
            yv7.f(this.currentAccount).k(yv7.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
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

    public void removeExtraRemoteSink(d1c d1cVar, boolean z, VideoSink videoSink) {
        String str = z ? d1cVar.presentationEndpoint : d1cVar.videoEndpoint;
        ProxyVideoSink proxyVideoSink = this.remoteSinks.get(str);
        if (proxyVideoSink != null) {
            proxyVideoSink.removeExtra(videoSink);
            if (proxyVideoSink.isUnused()) {
                this.remoteSinks.remove(str);
                removeIncomingVideoOutput(proxyVideoSink);
            }
        }
    }

    public void removeRemoteSink(d1c d1cVar, boolean z) {
        String str = z ? d1cVar.presentationEndpoint : d1cVar.videoEndpoint;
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

    public void requestFullScreen(d1c d1cVar, boolean z, boolean z2) {
        String str = z2 ? d1cVar.presentationEndpoint : d1cVar.videoEndpoint;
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
        wic wicVar = this.privateCall;
        long j = wicVar.id;
        long j2 = wicVar.access_hash;
        int i2 = this.currentAccount;
        int i3 = b6f.w0;
        v8e v8eVar = new v8e();
        v8eVar.rating = i;
        v8eVar.comment = "";
        d6c d6cVar = new d6c();
        v8eVar.peer = d6cVar;
        d6cVar.access_hash = j2;
        d6cVar.id = j;
        v8eVar.user_initiative = false;
        ConnectionsManager.getInstance(i2).sendRequest(v8eVar, new vx0(i3, (byte) 8));
    }

    public void setAudioOutput(int i) {
        CallConnection callConnection;
        if (y21.a) {
            tg4.b("setAudioOutput " + i);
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
                            tg4.g(th, true);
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

    public void setGroupCallPeer(p5c p5cVar) {
        ne2 ne2Var = this.groupCall;
        if (ne2Var != null) {
            this.groupCallPeer = p5cVar;
            ne2Var.y(p5cVar);
            vub P0 = gj7.w1(this.currentAccount).P0(this.groupCall.c);
            if (P0 != null) {
                cic cicVar = this.groupCall.J;
                P0.groupcall_default_join_as = cicVar;
                if (cicVar != null) {
                    boolean z = P0 instanceof qvb;
                    int i = P0.flags;
                    if (z) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                } else {
                    boolean z2 = P0 instanceof qvb;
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
        d1c d1cVar;
        if (this.micMute == z || this.micSwitching) {
            return;
        }
        this.micMute = z;
        ne2 ne2Var = this.groupCall;
        if (ne2Var != null) {
            if (!z3 && (d1cVar = (d1c) ne2Var.d.f(getSelfId())) != null && d1cVar.muted && !d1cVar.can_self_unmute) {
                z3 = true;
            }
            if (z3) {
                voIPService = this;
                voIPService.editCallMember(b6f.h(this.currentAccount).f(), Boolean.valueOf(z), null, null, null, null);
                is3 is3Var = Utilities.e;
                iif iifVar = new iif(voIPService, (byte) 13);
                voIPService.updateNotificationRunnable = iifVar;
                is3Var.b(iifVar);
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

    public void setParticipantVolume(d1c d1cVar, int i) {
        int i2;
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance == null) {
            wz9 wz9Var = this.rtmpStreamPlayer;
            if (wz9Var != null) {
                wz9Var.b.post(new su(wz9Var, i / 10000.0f, (byte) 6));
                return;
            }
            return;
        }
        double d = i / 10000.0d;
        nativeInstance.setVolume(d1cVar.source, d);
        e1c e1cVar = d1cVar.presentation;
        if (e1cVar == null || (i2 = e1cVar.audio_source) == 0) {
            return;
        }
        this.tgVoip[0].setVolume(i2, d);
    }

    public void setParticipantsVolume() {
        if (this.tgVoip[0] != null) {
            int m = this.groupCall.d.m();
            for (int i = 0; i < m; i++) {
                d1c d1cVar = (d1c) this.groupCall.d.n(i);
                if (!d1cVar.self && d1cVar.source != 0 && (d1cVar.can_self_unmute || !d1cVar.muted)) {
                    if (d1cVar.muted_by_you) {
                        setParticipantVolume(d1cVar, 0);
                    } else {
                        setParticipantVolume(d1cVar, pe2.H(d1cVar));
                    }
                }
            }
        }
    }

    public void setRemoteSink(VideoSink videoSink, boolean z) {
        this.remoteSink[z ? 1 : 0].setTarget(videoSink);
    }

    public void setRtmpStreamVideoOutput(vz9 vz9Var, Runnable runnable) {
        wz9 rtmpStreamPlayer = getRtmpStreamPlayer();
        if (rtmpStreamPlayer == null) {
            if (runnable != null) {
                runnable.run();
            }
        } else {
            if (vz9Var == null) {
                vz9Var = this.rtmpStreamVideoSinks;
            }
            rtmpStreamPlayer.l(vz9Var, runnable);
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
                editCallMember(b6f.h(this.currentAccount).f(), null, Boolean.valueOf(this.videoState[0] != 2), null, null, null);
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
            editCallMember(b6f.h(this.currentAccount).f(), Boolean.valueOf(!z2), Boolean.valueOf(this.videoState[0] != 2), null, null, new iif(this, (byte) 20));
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
                k8e k8eVar = new k8e();
                ne2 ne2Var = this.groupCall;
                k8eVar.call = ne2Var.h(ne2Var.a);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(k8eVar, new pif(this, (byte) 6));
                NativeInstance nativeInstance = this.tgVoip[1];
                if (nativeInstance != null) {
                    Utilities.e.b(new hy9(nativeInstance, b));
                }
                this.mySource[1] = 0;
                this.tgVoip[1] = null;
                long j = this.captureDevice[1];
                if (j != 0) {
                    NativeInstance.destroyVideoCapturer(j);
                }
                this.captureDevice[1] = 0;
                this.videoState[1] = 0;
                yv7.f(j5.a(this.currentAccount).a).k(yv7.A2, new Object[0]);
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
        nm.i3(new iif(this, (byte) 15), 500L);
    }

    public void toggleSpeakerphoneOrShowRouteSheet(Context context, boolean z, Integer num) {
        CallConnection callConnection;
        int i = 0;
        byte b = 1;
        if (isBluetoothHeadsetConnected() && hasEarpiece()) {
            dz0 h = g59.h(1, null, context, false);
            h.R = ki6.M0(2131742709, null);
            h.S = true;
            h.a0 = num;
            byte b2 = 4;
            h.Z = num != null ? (byte) 4 : (byte) 0;
            String M0 = ki6.M0(2131742944, null);
            String M02 = ki6.M0(this.isHeadsetPlugged ? 2131742946 : 2131742947, null);
            String str = this.currentBluetoothDeviceName;
            if (str == null) {
                str = ki6.M0(2131742948, null);
            }
            CharSequence[] charSequenceArr = {M0, M02, str};
            int[] iArr = {R.drawable.msg_call_speaker, this.isHeadsetPlugged ? R.drawable.calls_menu_headset : R.drawable.msg_call_earpiece, R.drawable.msg_call_bluetooth};
            s40 s40Var = new s40(this, b2);
            h.O = charSequenceArr;
            h.P = iArr;
            h.N = s40Var;
            h.setOnShowListener(new a61(h, num, b));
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
                voipAudioManager.isBluetoothAndSpeakerOnAsync(new wif(this, b));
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
        u8e u8eVar = new u8e();
        d6c d6cVar = new d6c();
        u8eVar.peer = d6cVar;
        wic wicVar = this.privateCall;
        d6cVar.access_hash = wicVar.access_hash;
        d6cVar.id = wicVar.id;
        u8eVar.data = bArr;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(u8eVar, null);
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
