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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.VoIPFeedbackActivity;
import org.telegram.ui.VoIPPermissionActivity;
import org.webrtc.MediaStreamTrack;
import org.webrtc.VideoFrame;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class VoIPService extends Service implements SensorEventListener, AudioManager.OnAudioFocusChangeListener, a38, VoIPServiceState {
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
    public static TL_phone.PhoneCall callIShouldHavePutIntoIntent;
    private static Runnable setModeRunnable;
    private static VoIPService sharedInstance;
    private byte[] a_or_b;
    private boolean audioConfigured;
    private AudioDeviceCallback audioDeviceCallback;
    private byte[] authKey;
    private boolean bluetoothScoActive;
    private boolean bluetoothScoConnecting;
    private boolean broadcastListenerRejoining;
    private z21 broadcastListenerSession;
    private BluetoothAdapter btAdapter;
    private int callDiscardReason;
    private int callReqId;
    private long callStartTime;
    private TLRPC.Chat chat;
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
    public wg2 groupCall;
    private volatile CountDownLatch groupCallBottomSheetLatch;
    private TLRPC.InputPeer groupCallPeer;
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
    private TLRPC.InputGroupCall joinConference;
    private TLRPC.GroupCall joinConferenceCall;
    private String joinHash;
    private long keyFingerprint;
    private String lastError;
    private int lastForegroundType;
    private TLRPC.GroupCall lastGroupCallUpdate;
    private String lastLogFilePath;
    private NetworkInfo lastNetInfo;
    private SensorEvent lastSensorEvent;
    private long lastTypingTimeSend;
    private Boolean mHasEarpiece;
    private boolean micMute;
    public boolean micSwitching;
    private Boolean muteOnStart;
    private l2c myParams;
    private boolean needPlayEndSound;
    private boolean needRateCall;
    private boolean needSendDebugLog;
    private boolean needSwitchToBluetoothAfterScoActivates;
    private boolean notificationsDisabled;
    private Runnable onDestroyRunnable;
    private boolean playedConnectedSound;
    private boolean playingSound;
    private Instance.TrafficStats prevTrafficStats;
    public TL_phone.PhoneCall privateCall;
    private PowerManager.WakeLock proximityWakelock;
    private boolean reconnectScreenCapture;
    private MediaPlayer ringtonePlayer;
    private l9a rtmpStreamPlayer;
    private boolean rtmpStreamPlayerStarted;
    private boolean rtmpStreamRejoining;
    private m9a rtmpStreamVideoSinks;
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
    private TLRPC.User user;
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
    private final ArrayList<sdc> pendingSignalingData = new ArrayList<>();
    private long[] captureDevice = new long[2];
    private int[] videoState = {0, 0};
    private int remoteAudioState = 1;
    private int audioRouteToSet = 2;
    public final SharedUIParams sharedUIParams = new SharedUIParams();
    private ArrayList<TL_phone.PhoneCall> pendingUpdates = new ArrayList<>();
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
                mk4.g(th, true);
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
                if (a41.a) {
                    mk4.d("bt headset state = " + intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0));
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
            if (a41.a) {
                mk4.d("Bluetooth SCO state updated: " + intExtra);
            }
            if (intExtra == 0 && VoIPService.this.isBtHeadsetConnected && (Build.VERSION.SDK_INT < 31 ? !(VoIPService.this.btAdapter.isEnabled() && o3h.d("android.permission.BLUETOOTH_CONNECT") && VoIPService.this.btAdapter.getProfileConnectionState(1) == 2) : VoipAudioManager.get().findBluetoothDevice() == null)) {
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
    private final HashMap<String, TLRPC.GroupCallParticipant> waitingFrameParticipant = new HashMap<>();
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
    private final Runnable destroyConvertingRunnable = new sse(this, 1);

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                    if (a41.a) {
                        mk4.e("Error setting audio more to normal", e);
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
            jv3 jv3Var = Utilities.e;
            e eVar = new e(audioManager, (byte) 1);
            VoIPService.setModeRunnable = eVar;
            jv3Var.b(eVar);
        }
    }

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                an.i3(this, 100L);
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

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    class 5 implements VideoSink {
        final /* synthetic */ String val$endpointId;
        final /* synthetic */ boolean val$screencast;

        public 5(String str, boolean z) {
            this.val$endpointId = str;
            this.val$screencast = z;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onFrame$0(String str, VideoSink videoSink, boolean z) {
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) VoIPService.this.waitingFrameParticipant.remove(str);
            ProxyVideoSink proxyVideoSink = (ProxyVideoSink) VoIPService.this.remoteSinks.get(str);
            if (proxyVideoSink != null && proxyVideoSink.target == videoSink && proxyVideoSink.hasExtras()) {
                proxyVideoSink.setTarget(null);
            } else if (proxyVideoSink != null && proxyVideoSink.target == videoSink) {
                VoIPService.this.proxyVideoSinkLruCache.put(str, proxyVideoSink);
                VoIPService.this.remoteSinks.remove(str);
                proxyVideoSink.setTarget(null);
            }
            if (groupCallParticipant != null) {
                if (z) {
                    groupCallParticipant.hasPresentationFrame = 2;
                } else {
                    groupCallParticipant.hasCameraFrame = 2;
                }
            }
            wg2 wg2Var = VoIPService.this.groupCall;
            if (wg2Var != null) {
                wg2Var.D();
            }
        }

        @Override // org.webrtc.VideoSink
        public void onFrame(VideoFrame videoFrame) {
            if (videoFrame == null || videoFrame.getBuffer().getHeight() == 0 || videoFrame.getBuffer().getWidth() == 0) {
                return;
            }
            final String str = this.val$endpointId;
            final boolean z = this.val$screencast;
            an.h3(new Runnable() { // from class: org.telegram.messenger.voip.f
                @Override // java.lang.Runnable
                public final void run() {
                    VoIPService.5.this.lambda$onFrame$0(str, this, z);
                }
            });
        }
    }

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    class 6 implements e9a {
        final /* synthetic */ wg2 val$call;

        public 6(wg2 wg2Var) {
            this.val$call = wg2Var;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onRejoinRequested$1(wg2 wg2Var) {
            VoIPService voIPService = VoIPService.this;
            if (voIPService.groupCall == wg2Var) {
                voIPService.rtmpStreamRejoining = true;
                VoIPService.this.createGroupInstance(0, false, true);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onStreamChannels$0(wg2 wg2Var, ArrayList arrayList) {
            if (VoIPService.this.groupCall != wg2Var || wg2Var.B || arrayList.isEmpty()) {
                return;
            }
            wg2Var.g(arrayList);
            wg2Var.B = true;
        }

        @Override // e9a
        public void onRejoinRequested() {
            final wg2 wg2Var = this.val$call;
            an.h3(new Runnable() { // from class: org.telegram.messenger.voip.g
                @Override // java.lang.Runnable
                public final void run() {
                    VoIPService.6.this.lambda$onRejoinRequested$1(wg2Var);
                }
            });
        }

        @Override // e9a
        public void onStreamChannels(final ArrayList<m3c> arrayList) {
            final wg2 wg2Var = this.val$call;
            an.h3(new Runnable() { // from class: org.telegram.messenger.voip.h
                @Override // java.lang.Runnable
                public final void run() {
                    VoIPService.6.this.lambda$onStreamChannels$0(wg2Var, arrayList);
                }
            });
        }
    }

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
            if (a41.a) {
                mk4.b("ConnectionService call audio state changed: " + callAudioState);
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
            if (a41.a) {
                mk4.b("ConnectionService onCallEvent " + str);
            }
        }

        @Override // android.telecom.Connection
        public void onDisconnect() {
            if (a41.a) {
                mk4.b("ConnectionService onDisconnect");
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
            if (a41.a) {
                mk4.b("onSlience");
            }
            VoIPService.this.stopRinging();
        }

        @Override // android.telecom.Connection
        public void onStateChanged(int i) {
            super.onStateChanged(i);
            if (a41.a) {
                mk4.b("ConnectionService onStateChanged " + Connection.stateToString(i));
            }
            if (i == 4) {
                b03.r(VoIPService.this.currentAccount).h();
                VoIPService.this.didDeleteConnectionServiceContact = true;
            }
        }
    }

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    public static class ProxyVideoSink implements VideoSink {
        private VideoSink background;
        private final ArrayList<VideoSink> extras = new ArrayList<>(1);
        private long nativeInstance;
        private VideoSink target;

        private static void setParentSink(VideoSink videoSink, VideoSink videoSink2) {
            if (videoSink instanceof rqd) {
                ((rqd) videoSink).setParentSink(videoSink2);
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

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    public static class RequestedParticipant {
        public int audioSsrc;
        public TLRPC.GroupCallParticipant participant;
        public long userId;

        public RequestedParticipant(TLRPC.GroupCallParticipant groupCallParticipant, int i) {
            this.participant = groupCallParticipant;
            this.audioSsrc = i;
            this.userId = groupCallParticipant == null ? 0L : dm3.n(groupCallParticipant.peer);
        }
    }

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
    public static class SharedUIParams {
        public boolean cameraAlertWasShowed;
        public boolean tapToVideoTooltipWasShowed;
        public boolean wasVideoCall;
    }

    /* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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
                if (a41.a) {
                    mk4.e("Error starting permission activity", e);
                    return;
                }
                return;
            }
        }
        acceptIncomingCall();
        try {
            PendingIntent.getActivity(this, 0, new Intent(this, getUIActivityClass()).setAction("voip"), 33554432).send();
        } catch (Exception e2) {
            if (a41.a) {
                mk4.e("Error starting incall activity", e2);
            }
        }
    }

    private void acknowledgeCall(boolean z) {
        TL_phone.PhoneCall phoneCall = this.privateCall;
        if (phoneCall == null) {
            if (a41.a) {
                mk4.l("Call is null, wtf");
            }
            stopSelf();
            return;
        }
        if (phoneCall instanceof TL_phone.TL_phoneCallDiscarded) {
            if (a41.a) {
                mk4.l("Call " + this.privateCall.id + " was discarded before the service started, stopping");
            }
            stopSelf();
            return;
        }
        if (ach.b() && !ach.a() && ((KeyguardManager) getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            if (a41.a) {
                mk4.d("MIUI: no permission to show when locked but the screen is locked. ¯\\_(ツ)_/¯");
            }
            stopSelf();
            return;
        }
        ngd ngdVar = new ngd();
        o4c o4cVar = new o4c();
        ngdVar.peer = o4cVar;
        TL_phone.PhoneCall phoneCall2 = this.privateCall;
        o4cVar.id = phoneCall2.id;
        o4cVar.access_hash = phoneCall2.access_hash;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(ngdVar, new pb1((byte) 12, this, z), 65536);
    }

    private PhoneAccountHandle addAccountToTelecomManager() {
        TelecomManager telecomManager = (TelecomManager) getSystemService("telecom");
        TLRPC.User f = mfe.h(this.currentAccount).f();
        PhoneAccountHandle phoneAccountHandle = new PhoneAccountHandle(new ComponentName(this, (Class<?>) TelegramConnectionService.class), String.valueOf(f.id));
        telecomManager.registerPhoneAccount(new PhoneAccount.Builder(phoneAccountHandle, b03.m(0, f.first_name, f.last_name)).setCapabilities(2048).setIcon(Icon.createWithResource(this, R.drawable.ic_launcher_dr)).setHighlightColor(-13851168).addSupportedUriScheme("sip").build());
        return phoneAccountHandle;
    }

    private long addIncomingVideoOutput(String str, TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo, ProxyVideoSink proxyVideoSink, long j) {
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
        long addIncomingVideoOutput = nativeInstance.addIncomingVideoOutput(1, str, createSsrcGroups(tL_groupCallParticipantVideo), proxyVideoSink, j);
        an.h3(new wre(this, (byte) 17));
        return addIncomingVideoOutput;
    }

    private void attachSignalingTarget(NativeInstance nativeInstance, long j) {
        synchronized (this.signalingLock) {
            this.signalingTarget = nativeInstance;
            this.signalingTargetCallId = j;
            int size = this.pendingSignalingData.size();
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                sdc sdcVar = this.pendingSignalingData.get(i2);
                if (sdcVar.phone_call_id == j) {
                    nativeInstance.onSignalingDataReceive(sdcVar.data);
                    i++;
                }
            }
            if (a41.a && !this.pendingSignalingData.isEmpty()) {
                mk4.b("delivered " + i + " of " + this.pendingSignalingData.size() + " signaling packets received before the call instance existed");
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
            TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.groupCall.p.get(iArr[i]);
            if (groupCallParticipant == null && (groupCallParticipant = (TLRPC.GroupCallParticipant) this.groupCall.q.get(iArr[i])) == null) {
                groupCallParticipant = (TLRPC.GroupCallParticipant) this.groupCall.r.get(iArr[i]);
            }
            if (groupCallParticipant != null && vh7.F1(groupCallParticipant.peer) != selfId && groupCallParticipant.source != 0) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(new RequestedParticipant(groupCallParticipant, iArr[i]));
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
                    nativeInstanceArr[0].setVolume(requestedParticipant.audioSsrc, yg2.H(r0) / 10000.0d);
                }
            }
        }
    }

    private void callEnded() {
        if (a41.a) {
            mk4.b("Call " + getCallID() + " ended");
        }
        this.isCallEnded = true;
        if (this.groupCall != null && (!this.playedConnectedSound || this.onDestroyRunnable != null)) {
            this.needPlayEndSound = false;
        }
        an.h3(new wre(this, (byte) 7));
        Utilities.e.b(new wre(this, (byte) 8));
        Runnable runnable = this.connectingSoundRunnable;
        if (runnable != null) {
            an.r(runnable);
            this.connectingSoundRunnable = null;
        }
        int i = 700;
        if (this.needPlayEndSound) {
            this.playingSound = true;
            if (this.groupCall == null) {
                Utilities.e.b(new wre(this, (byte) 9));
            } else {
                Utilities.e.c(new wre(this, (byte) 10), 100L);
                i = 500;
            }
            an.i3(this.afterSoundRunnable, i);
        }
        Runnable runnable2 = this.timeoutRunnable;
        if (runnable2 != null) {
            an.r(runnable2);
            this.timeoutRunnable = null;
        }
        endConnectionServiceCall(this.needPlayEndSound ? i : 0L);
        stopSelf();
    }

    private void callFailed(String str) {
        CallConnection callConnection;
        if (this.privateCall != null) {
            if (a41.a) {
                mk4.b("Discarding failed call");
            }
            vfd vfdVar = new vfd();
            o4c o4cVar = new o4c();
            vfdVar.peer = o4cVar;
            TL_phone.PhoneCall phoneCall = this.privateCall;
            o4cVar.access_hash = phoneCall.access_hash;
            o4cVar.id = phoneCall.id;
            vfdVar.duration = (int) (getCallDuration() / 1000);
            NativeInstance nativeInstance = this.tgVoip[0];
            vfdVar.connection_id = nativeInstance != null ? nativeInstance.getPreferredRelayId() : 0L;
            vfdVar.reason = new TLRPC.TL_phoneCallDiscardReasonDisconnect();
            mk4.d("discardCall " + vfdVar.reason);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(vfdVar, new cj2((byte) 13));
        }
        try {
            throw new Exception("Call " + getCallID() + " failed with error: " + str);
        } catch (Exception e) {
            mk4.g(e, true);
            this.lastError = str;
            an.h3(new wre(this, (byte) 5));
            if (TextUtils.equals(str, Instance.ERROR_LOCALIZED) && this.soundPool != null) {
                this.playingSound = true;
                Utilities.e.b(new wre(this, (byte) 6));
                an.i3(this.afterSoundRunnable, 1000L);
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
                an.r(runnable);
                this.shortPollRunnable = null;
            }
        }
    }

    private void checkIsNear(boolean z) {
        if (z != this.isProximityNear) {
            if (a41.a) {
                mk4.b("proximity " + z);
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
                mk4.g(e, true);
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
            if (!o3h.d("android.permission.BLUETOOTH_CONNECT") || selectedRoute.getDeviceType() != 3) {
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
            mk4.g(th, true);
        }
    }

    public static int compareLibraryVersions(String str, String str2) {
        String[] split = str == null ? new String[0] : str.split("\\.");
        String[] split2 = str2 == null ? new String[0] : str2.split("\\.");
        int max = Math.max(split.length, split2.length);
        int i = 0;
        while (i < max) {
            int intValue = i < split.length ? Utilities.z(split[i]).intValue() : 0;
            int intValue2 = i < split2.length ? Utilities.z(split2[i]).intValue() : 0;
            if (intValue != intValue2) {
                return Integer.compare(intValue, intValue2);
            }
            i++;
        }
        return 0;
    }

    private void configureDeviceForCall() {
        if (a41.a) {
            w50.q(this.audioRouteToSet, new StringBuilder("configureDeviceForCall, route to set = "));
        }
        byte b = 1;
        CallAudioDevice.setPlayoutUsage(hasRtmpStream() ? 1 : 2);
        this.needPlayEndSound = true;
        AudioManager audioManager = (AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        if (!USE_CONNECTION_SERVICE) {
            Utilities.e.b(new rse(this, audioManager, b));
        }
        SensorManager sensorManager = (SensorManager) getSystemService("sensor");
        Sensor defaultSensor = sensorManager.getDefaultSensor(8);
        if (defaultSensor != null) {
            try {
                this.proximityWakelock = ((PowerManager) getSystemService("power")).newWakeLock(32, "telegram-voip-prx");
                sensorManager.registerListener(this, defaultSensor, 3);
            } catch (Exception e) {
                if (a41.a) {
                    mk4.e("Error initializing proximity sensor", e);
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
            OpusDred.whenReadyForGroupCall(this.currentAccount, new wre(this, (byte) 24));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createGroupInstance(int i, boolean z, boolean z2) {
        boolean z3;
        String valueOf;
        TLRPC.GroupCall groupCall;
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
                startGroupCall(nextInt, kl4.p(nextInt, "{\"fingerprints\": [], \"ufrag\": \"\", \"pwd\": \"\", \"ssrc\": ", ", \"ssrc-groups\": []}"), true);
                return;
            }
        } else if (!this.wasConnected) {
            this.reconnectScreenCapture = true;
            return;
        }
        if (this.tgVoip[i] == null) {
            wg2 wg2Var = this.groupCall;
            if (wg2Var != null) {
                valueOf = String.valueOf(wg2Var.b.id);
            } else {
                TLRPC.InputGroupCall inputGroupCall = this.joinConference;
                valueOf = inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug ? inputGroupCall.slug : inputGroupCall instanceof TLRPC.TL_inputGroupCall ? String.valueOf(inputGroupCall.id) : "0";
            }
            boolean[] zArr = {z2};
            boolean z4 = a41.a;
            String d = lre.d("voip_" + i + "_" + valueOf);
            NativeInstance[] nativeInstanceArr = this.tgVoip;
            long j = this.captureDevice[i];
            boolean z5 = i == 1;
            boolean z6 = i == 0 && pxa.E0;
            wg wgVar = new wg((Object) this, i, (Object) zArr, (byte) 21);
            qse qseVar = new qse(this, i);
            qse qseVar2 = new qse(this, i);
            boolean z7 = this.conference != null;
            wg2 wg2Var2 = this.groupCall;
            nativeInstanceArr[i] = NativeInstance.makeGroup(d, j, z5, z6, wgVar, qseVar, qseVar2, z7, (wg2Var2 == null || (groupCall = wg2Var2.b) == null || !groupCall.rtmp_stream) ? CallAudioDevice.getMode(this.currentAccount) : CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.currentAccount), i == 1 ? OpusDred.GroupSettings.NONE : OpusDred.forGroupCall(this.currentAccount));
            this.tgVoip[i].setOnStateUpdatedListener(new qse(this, i));
            if (i == 0) {
                this.tgVoip[i].setBroadcastStateCallback(new gse(this));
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

    private NativeInstance.SsrcGroup[] createSsrcGroups(TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo) {
        if (tL_groupCallParticipantVideo.source_groups.isEmpty()) {
            return null;
        }
        int size = tL_groupCallParticipantVideo.source_groups.size();
        NativeInstance.SsrcGroup[] ssrcGroupArr = new NativeInstance.SsrcGroup[size];
        for (int i = 0; i < size; i++) {
            ssrcGroupArr[i] = new NativeInstance.SsrcGroup();
            l3c l3cVar = tL_groupCallParticipantVideo.source_groups.get(i);
            NativeInstance.SsrcGroup ssrcGroup = ssrcGroupArr[i];
            ssrcGroup.semantics = l3cVar.semantics;
            ssrcGroup.ssrcs = new int[l3cVar.sources.size()];
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    iArr[i2] = l3cVar.sources.get(i2).intValue();
                    i2++;
                }
            }
        }
        return ssrcGroupArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void destroyConverting() {
        an.r(this.destroyConvertingRunnable);
        if (this.convertingVoip != null) {
            mk4.e("destroyConverting!!", new Exception());
            this.callStartTime = 0L;
            ilb c = ilb.c(this.currentAccount);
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
        if (a41.a) {
            mk4.b("== Call " + getCallID() + " state changed to " + i + " ==");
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
            wre wreVar = new wre(this, (byte) 0);
            if (j > 0) {
                an.i3(wreVar, j);
            } else {
                wreVar.run();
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
            mk4.g(th, true);
        }
    }

    private NetworkInfo getActiveNetworkInfo() {
        return ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
    }

    private static int getCurrentForegroundType(ContextWrapper contextWrapper, boolean z) {
        if (Build.VERSION.SDK_INT < 29) {
            return e38.C3;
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
        return EncryptionKeyEmojifier.emojifyForCall(Utilities.o(byteArrayOutputStream.size(), byteArrayOutputStream.toByteArray()));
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
            mk4.g(th, true);
        }
        if (!(tLObject instanceof TLRPC.User)) {
            TLRPC.Chat chat = (TLRPC.Chat) tLObject;
            if (chat != null && (chatPhoto = chat.photo) != null && chatPhoto.photo_small != null) {
                BitmapDrawable y = nz5.z().y(chat.photo.photo_small);
                if (y != null) {
                    bitmap = y.getBitmap().copy(Bitmap.Config.ARGB_8888, true);
                } else {
                    try {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inMutable = true;
                        hk4.I(i);
                        bitmap = BitmapFactory.decodeFile(hk4.M(chat.photo.photo_small, null, true, true).toString(), options);
                    } catch (Throwable th2) {
                        mk4.g(th2, true);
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
        TLRPC.User user = (TLRPC.User) tLObject;
        TLRPC.UserProfilePhoto userProfilePhoto = user.photo;
        if (userProfilePhoto != null && userProfilePhoto.photo_small != null) {
            BitmapDrawable y2 = nz5.z().y(user.photo.photo_small);
            if (y2 != null) {
                bitmap = y2.getBitmap().copy(Bitmap.Config.ARGB_8888, true);
            } else {
                try {
                    BitmapFactory.Options options2 = new BitmapFactory.Options();
                    options2.inMutable = true;
                    hk4.I(i);
                    bitmap = BitmapFactory.decodeFile(hk4.M(user.photo.photo_small, null, true, true).toString(), options2);
                } catch (Throwable th3) {
                    mk4.g(th3, true);
                }
            }
        }
        if (bitmap == null) {
            ord.Q(context);
            je0 je0Var = tLObject instanceof TLRPC.User ? new je0(0, (TLRPC.User) tLObject) : new je0((TLRPC.Chat) tLObject);
            bitmap = Bitmap.createBitmap(an.M(42.0f), an.M(42.0f), Bitmap.Config.ARGB_8888);
            je0Var.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
            je0Var.draw(new Canvas(bitmap));
        }
        Canvas canvas2 = new Canvas(bitmap);
        Path path2 = new Path();
        path2.addCircle(bitmap.getWidth() / 2, bitmap.getHeight() / 2, bitmap.getWidth() / 2, Path.Direction.CW);
        path2.toggleInverseFillType();
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        canvas2.drawPath(path2, paint2);
        return bitmap;
        mk4.g(th, true);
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

    private l9a getRtmpStreamPlayer() {
        if (this.rtmpStreamPlayer == null && isRtmpStreamCall()) {
            wg2 wg2Var = this.groupCall;
            l9a l9aVar = new l9a(this.currentAccount, wg2Var.h(wg2Var.a), getStreamDatacenterId(), new 6(wg2Var));
            this.rtmpStreamPlayer = l9aVar;
            l9aVar.k(org.telegram.messenger.a.o());
            m9a m9aVar = new m9a();
            this.rtmpStreamVideoSinks = m9aVar;
            this.rtmpStreamPlayer.l(m9aVar, null);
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
        TLRPC.GroupCall groupCall;
        int i;
        wg2 wg2Var = this.groupCall;
        return (wg2Var == null || (groupCall = wg2Var.b) == null || (groupCall.flags & 16) == 0 || (i = groupCall.stream_dc_id) == 0) ? ConnectionsManager.DEFAULT_DATACENTER_ID : i;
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
        e38.f(this.currentAccount).a(this, e38.J2);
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
            an.r(runnable);
            this.timeoutRunnable = null;
        }
        try {
            if (a41.a) {
                mk4.b("InitCall: keyID=" + this.keyFingerprint);
            }
            sharedPreferences = kq7.w1(this.currentAccount).c4;
            Set<String> stringSet = sharedPreferences.getStringSet("calls_access_hashes", null);
            hashSet = stringSet != null ? new HashSet(stringSet) : new HashSet();
            hashSet.add(this.privateCall.id + " " + this.privateCall.access_hash + " " + System.currentTimeMillis());
        } catch (Exception e) {
            if (a41.a) {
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
            if (a41.a) {
                mk4.e("error starting call", e);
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
        SharedPreferences g1 = kq7.g1();
        kq7 w1 = kq7.w1(this.currentAccount);
        double d = w1.g3 / 1000.0d;
        double d2 = w1.h3 / 1000.0d;
        int convertDataSavingMode = convertDataSavingMode(g1.getInt("VoipDataSaving", lre.c()));
        Instance.ServerConfig globalServerConfig = Instance.getGlobalServerConfig();
        boolean z3 = (z && globalServerConfig.useSystemAec) ? false : true;
        boolean z4 = (z2 && globalServerConfig.useSystemNs) ? false : true;
        boolean z5 = a41.a;
        String d3 = lre.d("voip" + this.privateCall.id);
        String e2 = lre.e("" + this.privateCall.id);
        TL_phone.PhoneCall phoneCall = this.privateCall;
        boolean z6 = phoneCall.p2p_allowed;
        boolean z7 = globalServerConfig.enableStunMarking;
        int i3 = phoneCall.protocol.max_layer;
        l2c l2cVar = phoneCall.custom_parameters;
        Instance.Config config = new Instance.Config(d, d2, convertDataSavingMode, z6, z3, z4, true, false, z7, d3, e2, i3, l2cVar != null ? l2cVar.data : "");
        this.lastLogFilePath = d3;
        String absolutePath = new File(org.telegram.messenger.a.b.getCacheDir(), "voip_persistent_state.json").getAbsolutePath();
        boolean z8 = g1.getBoolean("dbg_force_tcp_in_calls", false);
        int i4 = z8 ? 3 : 2;
        int size = this.privateCall.connections.size();
        Instance.Endpoint[] endpointArr = new Instance.Endpoint[size];
        ArrayList arrayList = new ArrayList();
        int i5 = 0;
        while (i5 < size) {
            TLRPC.PhoneConnection phoneConnection = this.privateCall.connections.get(i5);
            int i6 = i;
            int i7 = i2;
            boolean z9 = z8;
            endpointArr[i5] = new Instance.Endpoint(phoneConnection instanceof TLRPC.TL_phoneConnectionWebrtc, phoneConnection.id, phoneConnection.ip, phoneConnection.ipv6, phoneConnection.port, i4, phoneConnection.peer_tag, phoneConnection.turn, phoneConnection.stun, phoneConnection.username, phoneConnection.password, phoneConnection.tcp);
            if (phoneConnection instanceof TLRPC.TL_phoneConnection) {
                arrayList.add(Long.valueOf(((TLRPC.TL_phoneConnection) phoneConnection).id));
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
            an.h3(new wre(this, (byte) 18));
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
        this.tgVoip[0] = Instance.makeInstance(this.privateCall.protocol.library_versions.get(0), config, absolutePath, endpointArr, null, getNetworkType(), encryptionKey, this.remoteSink[0], this.captureDevice[0], new gse(this), CallAudioDevice.getMode(this.currentAccount), OpusDred.weightsForPrivateCall(this.currentAccount));
        this.tgVoip[0].setOnStateUpdatedListener(new gse(this));
        this.tgVoip[0].setOnSignalBarsUpdatedListener(new gse(this));
        this.tgVoip[0].setOnSignalDataListener(new gse(this));
        this.tgVoip[0].setOnRemoteMediaStateUpdatedListener(new gse(this));
        this.tgVoip[0].setMuteMicrophone(this.micMute);
        attachSignalingTarget(this.tgVoip[0], this.privateCall.id);
        if (z11 != this.isVideoAvailable) {
            this.isVideoAvailable = z11;
            for (int i12 = 0; i12 < this.stateListeners.size(); i12++) {
                this.stateListeners.get(i12).onVideoAvailableChange(this.isVideoAvailable);
            }
        }
        an.i3(new Runnable() { // from class: org.telegram.messenger.voip.VoIPService.9
            @Override // java.lang.Runnable
            public void run() {
                if (VoIPService.this.tgVoip[0] != null) {
                    VoIPService voIPService = VoIPService.this;
                    voIPService.updateTrafficStats(voIPService.tgVoip[0], null);
                    an.i3(this, 5000L);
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
        TLRPC.GroupCall groupCall;
        wg2 wg2Var = this.groupCall;
        return (wg2Var == null || (groupCall = wg2Var.b) == null || !groupCall.rtmp_stream) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$acceptIncomingCall$100(at7 at7Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tL_error != null) {
            callFailed();
            return;
        }
        mlc mlcVar = (mlc) tLObject;
        if (tLObject instanceof nlc) {
            byte[] bArr = mlcVar.p;
            int i = mlcVar.g;
            Pattern pattern = Utilities.a;
            if (!ConnectionsManager.native_isGoodPrime(bArr, i)) {
                if (a41.a) {
                    mk4.d("stopping VoIP service, bad prime");
                }
                callFailed();
                return;
            }
            byte[] bArr2 = mlcVar.p;
            at7Var.J();
            at7Var.y = bArr2;
            int i2 = mlcVar.g;
            at7Var.J();
            at7Var.H = i2;
            int i3 = mlcVar.version;
            at7Var.J();
            at7Var.x = i3;
            at7 b0 = at7.b0(this.currentAccount);
            at7Var.J();
            int i4 = at7Var.x;
            at7Var.J();
            int i5 = at7Var.H;
            at7Var.J();
            b0.a.b(new us1((Object) b0, i4, i5, (Object) at7Var.y, (byte) 10));
        }
        byte[] bArr3 = new byte[256];
        for (int i6 = 0; i6 < 256; i6++) {
            bArr3[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ mlcVar.random[i6]);
        }
        if (this.privateCall == null) {
            if (a41.a) {
                mk4.d("call is null");
            }
            callFailed();
            return;
        }
        this.a_or_b = bArr3;
        at7Var.J();
        BigInteger valueOf = BigInteger.valueOf(at7Var.H);
        at7Var.J();
        BigInteger modPow = valueOf.modPow(new BigInteger(1, bArr3), new BigInteger(1, at7Var.y));
        this.g_a_hash = this.privateCall.g_a_hash;
        byte[] byteArray = modPow.toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr4 = new byte[256];
            System.arraycopy(byteArray, 1, bArr4, 0, 256);
            byteArray = bArr4;
        }
        mfd mfdVar = new mfd();
        mfdVar.g_b = byteArray;
        o4c o4cVar = new o4c();
        mfdVar.peer = o4cVar;
        TL_phone.PhoneCall phoneCall = this.privateCall;
        o4cVar.id = phoneCall.id;
        o4cVar.access_hash = phoneCall.access_hash;
        TL_phone.TL_phoneCallProtocol tL_phoneCallProtocol = new TL_phone.TL_phoneCallProtocol();
        mfdVar.protocol = tL_phoneCallProtocol;
        tL_phoneCallProtocol.udp_reflector = true;
        tL_phoneCallProtocol.udp_p2p = true;
        tL_phoneCallProtocol.min_layer = 65;
        tL_phoneCallProtocol.max_layer = Instance.getConnectionMaxLayer();
        Collections.addAll(mfdVar.protocol.library_versions, NativeInstance.getAllVersions());
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(mfdVar, new ese(this, (byte) 2), 65536);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$acceptIncomingCall$97() {
        e38.e().k(e38.w2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acceptIncomingCall$98(TLRPC.TL_error tL_error, TLObject tLObject) {
        if (tL_error != null) {
            if (a41.a) {
                mk4.d("Error on phone.acceptCall: " + tL_error);
            }
            callFailed();
            return;
        }
        if (a41.a) {
            mk4.l("accept call ok! " + tLObject);
        }
        TL_phone.PhoneCall phoneCall = ((kpc) tLObject).phone_call;
        this.privateCall = phoneCall;
        if (phoneCall instanceof TL_phone.TL_phoneCallDiscarded) {
            onCallUpdated(phoneCall);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acceptIncomingCall$99(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new dse(this, tL_error, tLObject, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acknowledgeCall$12(TLObject tLObject, TLRPC.TL_error tL_error, boolean z) {
        if (sharedInstance != null) {
            if (a41.a) {
                mk4.l("receivedCall response = " + tLObject);
            }
            if (tL_error != null) {
                if (a41.a) {
                    mk4.d("error on receivedCall: " + tL_error);
                }
                stopSelf();
                return;
            }
            if (USE_CONNECTION_SERVICE) {
                b03 r = b03.r(this.currentAccount);
                TLRPC.User user = this.user;
                r.g(user.id, user.first_name, user.last_name);
                ((TelecomManager) getSystemService("telecom")).addNewIncomingCall(addAccountToTelecomManager(), de9.i(1, "call_type"));
            }
            if (z) {
                startRinging();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$acknowledgeCall$13(boolean z, TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new np7((Object) this, tLObject, (Object) tL_error, z, (byte) 20));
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
            if (a41.a) {
                mk4.d("error on phone.discardCall: " + tL_error);
                return;
            }
            return;
        }
        if (a41.a) {
            mk4.b("phone.discardCall " + tLObject);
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
                        mk4.g(th, true);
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
            mk4.g(e, true);
        }
        if (!hasRtmpStream()) {
            audioManager.setMode(3);
            an.h3(new rse(this, audioManager, (byte) 0));
        } else {
            audioManager.setMode(0);
            VoipAudioManager.get().setBluetoothOn(false);
            an.h3(new wbb((byte) 19));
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
        wg2 wg2Var;
        boolean z;
        int i2;
        TLRPC.GroupCallParticipant groupCallParticipant;
        fv6 fv6Var;
        long j;
        long j2;
        boolean z2;
        int i3;
        if (sharedInstance == null || (wg2Var = this.groupCall) == null || i != 0) {
            return;
        }
        ug2 ug2Var = wg2Var.Q;
        fv6 fv6Var2 = wg2Var.P;
        int currentTime = ConnectionsManager.getInstance(wg2Var.C.a).getCurrentTime();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long uptimeMillis = SystemClock.uptimeMillis();
        int i4 = 1;
        int i5 = 0;
        e38.f(wg2Var.C.a).k(e38.C2, Long.valueOf(elapsedRealtime));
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
                groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(wg2Var.i());
            } else {
                i2 = i5;
                groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.p.get(i6);
            }
            if (groupCallParticipant != null) {
                boolean z5 = zArr[i2];
                groupCallParticipant.hasVoice = z5;
                z2 = z4;
                if (z5 || elapsedRealtime - groupCallParticipant.lastVoiceUpdateTime > 500) {
                    groupCallParticipant.hasVoiceDelayed = z5;
                    groupCallParticipant.lastVoiceUpdateTime = elapsedRealtime;
                }
                long F1 = vh7.F1(groupCallParticipant.peer);
                float f = fArr[i2];
                j = elapsedRealtime;
                if (f > 0.1f) {
                    if (zArr[i2] && groupCallParticipant.lastTypingDate + 1 < currentTime) {
                        if (j != groupCallParticipant.lastVisibleDate) {
                            groupCallParticipant.active_date = currentTime;
                        }
                        groupCallParticipant.lastTypingDate = currentTime;
                        z = true;
                    }
                    groupCallParticipant.lastSpeakTime = uptimeMillis;
                    groupCallParticipant.amplitude = f;
                    if (fv6Var2.g(F1, null) == null) {
                        k5 k5Var = wg2Var.C;
                        if (F1 > 0) {
                            TLRPC.User b2 = kq7.w1(k5Var.a).b2(Long.valueOf(F1));
                            StringBuilder o = g19.o(F1, "add to current speaking ", " ");
                            o.append(b2 == null ? null : b2.first_name);
                            Log.d("GroupCall", o.toString());
                            j2 = uptimeMillis;
                        } else {
                            j2 = uptimeMillis;
                            TLRPC.Chat O0 = kq7.w1(k5Var.a).O0(Long.valueOf(-F1));
                            StringBuilder o2 = g19.o(F1, "add to current speaking ", " ");
                            o2.append(O0 == null ? null : O0.title);
                            Log.d("GroupCall", o2.toString());
                        }
                        fv6Var2.k(F1, groupCallParticipant);
                        z2 = true;
                    } else {
                        j2 = uptimeMillis;
                    }
                    fv6Var = fv6Var2;
                    i3 = currentTime;
                } else {
                    j2 = uptimeMillis;
                    if (j2 - groupCallParticipant.lastSpeakTime < 500 || fv6Var2.g(F1, null) == null) {
                        fv6Var = fv6Var2;
                        i3 = currentTime;
                    } else {
                        fv6Var2.l(F1);
                        k5 k5Var2 = wg2Var.C;
                        if (F1 > 0) {
                            TLRPC.User b22 = kq7.w1(k5Var2.a).b2(Long.valueOf(F1));
                            StringBuilder o3 = g19.o(F1, "remove from speaking ", " ");
                            o3.append(b22 == null ? null : b22.first_name);
                            Log.d("GroupCall", o3.toString());
                            fv6Var = fv6Var2;
                            i3 = currentTime;
                        } else {
                            kq7 w1 = kq7.w1(k5Var2.a);
                            fv6Var = fv6Var2;
                            i3 = currentTime;
                            TLRPC.Chat O02 = w1.O0(Long.valueOf(-F1));
                            StringBuilder o4 = g19.o(F1, "remove from speaking ", " ");
                            o4.append(O02 == null ? null : O02.title);
                            Log.d("GroupCall", o4.toString());
                        }
                        z2 = true;
                    }
                    groupCallParticipant.amplitude = 0.0f;
                }
            } else {
                fv6Var = fv6Var2;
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
            fv6Var2 = fv6Var;
            currentTime = i3;
            elapsedRealtime = j;
            uptimeMillis = j2;
        }
        fv6 fv6Var3 = fv6Var2;
        boolean z6 = z4;
        ArrayList arrayList3 = arrayList;
        if (arrayList3 != null) {
            wg2Var.m(arrayList3, false, null);
        }
        if (z) {
            wg2Var.B();
            e38.f(wg2Var.C.a).k(e38.x2, Long.valueOf(wg2Var.c), Long.valueOf(wg2Var.b.id), Boolean.FALSE);
        }
        if (z6) {
            if (fv6Var3.m() > 0) {
                an.r(ug2Var);
                an.i3(ug2Var, 550L);
            }
            e38.f(wg2Var.C.a).k(e38.z2, Long.valueOf(wg2Var.c), Long.valueOf(wg2Var.b.id), Boolean.FALSE);
        }
        float f2 = 0.0f;
        boolean z7 = false;
        int i7 = 0;
        while (i7 < iArr.length) {
            if (iArr[i7] == 0) {
                if (this.chat != null && this.lastTypingTimeSend < SystemClock.uptimeMillis() - 5000 && fArr[i7] > 0.1f && zArr[i7]) {
                    this.lastTypingTimeSend = SystemClock.uptimeMillis();
                    pbd pbdVar = new pbd();
                    pbdVar.action = new TLRPC.TL_speakingInGroupCallAction();
                    pbdVar.peer = kq7.p1(this.chat);
                    ConnectionsManager.getInstance(this.currentAccount).sendRequest(pbdVar, new cj2((byte) 12));
                }
                e38 e = e38.e();
                Object[] objArr = new Object[i4];
                objArr[0] = Float.valueOf(fArr[i7]);
                e.k(e38.W4, objArr);
            } else {
                f2 = Math.max(f2, fArr[i7]);
                z7 = true;
            }
            i7++;
            i4 = 1;
        }
        if (z7) {
            e38.e().k(e38.X4, Float.valueOf(f2));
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
        wg2 wg2Var;
        if (sharedInstance == null || (wg2Var = this.groupCall) == null || i != 0) {
            return;
        }
        hv0 hv0Var = new hv0((Object) this, j, (Object) iArr, (byte) 12);
        ArrayList arrayList = null;
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (wg2Var.p.get(iArr[i2]) == null && wg2Var.q.get(iArr[i2]) == null && wg2Var.r.get(iArr[i2]) == null) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(Long.valueOf(iArr[i2]));
            }
        }
        if (arrayList != null) {
            wg2Var.m(arrayList, false, hv0Var);
        } else {
            ((VoIPService) hv0Var.c).lambda$createGroupInstance$73(hv0Var.b, (int[]) hv0Var.d, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$createGroupInstance$77(boolean z, boolean z2) {
        an.h3(new j64(this, z, z2, (byte) 3));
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
            if (a41.a) {
                mk4.d("error on phone.discardCall: " + tL_error);
                return;
            }
            return;
        }
        if (tLObject instanceof TLRPC.TL_updates) {
            kq7.w1(this.currentAccount).f4((TLRPC.TL_updates) tLObject, false);
        }
        if (a41.a) {
            mk4.b("phone.discardCall " + tLObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$editCallMember$87(int i, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            kq7.w1(k5.a(i).a).f4((TLRPC.Updates) tLObject, false);
        } else if (tL_error != null && "GROUPCALL_VIDEO_TOO_MUCH".equals(tL_error.text)) {
            this.groupCall.t();
        }
        if (runnable != null) {
            an.h3(runnable);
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
        if (tLObject instanceof TLRPC.TL_updates) {
            kq7.w1(this.currentAccount).f4((TLRPC.TL_updates) tLObject, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$hangUp$5(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject instanceof TLRPC.TL_updates) {
            kq7.w1(this.currentAccount).f4((TLRPC.TL_updates) tLObject, false);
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
        e38.e().k(e38.W4, Float.valueOf(Math.max(fArr[0], NativeInstance.getOwnAudioLevel())));
        e38.e().k(e38.X4, Float.valueOf(fArr[1]));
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
        an.h3(new av((Object) this, i, i2, (byte) 19));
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
    public /* synthetic */ void lambda$onBroadcastStateChanged$17(wg2 wg2Var, NativeInstance nativeInstance) {
        if (this.groupCall == wg2Var && this.tgVoip[0] == nativeInstance) {
            this.broadcastListenerRejoining = true;
            createGroupInstance(0, false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onBroadcastStateChanged$18(wg2 wg2Var, NativeInstance nativeInstance) {
        an.h3(new yle(this, wg2Var, nativeInstance, (byte) 8));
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
        if (i == 4) {
            callFailed();
            return;
        }
        byte b = 5;
        byte b2 = 1;
        if (i == 3) {
            Runnable runnable = this.connectingSoundRunnable;
            if (runnable != null) {
                an.r(runnable);
                this.connectingSoundRunnable = null;
            }
            Utilities.e.b(new sse(this, b));
            if (this.groupCall == null && !this.wasEstablished) {
                this.wasEstablished = true;
                if (!this.isProximityNear && !this.privateCall.video) {
                    try {
                        LaunchActivity.R().getFragmentView().performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                }
                an.i3(new Runnable() { // from class: org.telegram.messenger.voip.VoIPService.12
                    @Override // java.lang.Runnable
                    public void run() {
                        if (VoIPService.this.tgVoip[0] != null) {
                            ilb c = ilb.c(VoIPService.this.currentAccount);
                            int statsNetworkType = VoIPService.this.getStatsNetworkType();
                            int[] iArr = c.n;
                            iArr[statsNetworkType] = iArr[statsNetworkType] + 5;
                            c.m();
                            an.i3(this, 5000L);
                        }
                    }
                }, 5000L);
                boolean z = this.isOutgoing;
                int i2 = this.currentAccount;
                if (z) {
                    ilb.c(i2).i(getStatsNetworkType(), 0, 1);
                } else {
                    ilb.c(i2).g(getStatsNetworkType(), 0, 1);
                }
            }
        }
        if (i == 5 && !this.isCallEnded) {
            Utilities.e.b(new wre(this, b2));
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
        e38.e().k(e38.E2, new Object[0]);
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
                if (a41.a) {
                    mk4.e("Error setting audio more to normal", e);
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
        e38.f(this.currentAccount).k(e38.V4, new Object[0]);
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
            this.privateCall = ((kpc) tLObject).phone_call;
            initiateActualEncryptedCall();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$processAcceptedCall$23(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new dse(this, tL_error, tLObject, (byte) 1));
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
    public void lambda$startConferenceGroupCall$34(TLObject tLObject, k5 k5Var, TLRPC.TL_error tL_error) {
        boolean z = tLObject instanceof TLRPC.Updates;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        if (!z) {
            if (!(tLObject instanceof TL_phone.groupCall)) {
                e38.f(this.currentAccount).k(e38.O0, 6, tL_error.text);
                hangUp(0);
                return;
            }
            try {
                this.groupCallBottomSheetLatch.await(800L, timeUnit);
            } catch (InterruptedException e) {
                mk4.g(e, true);
            }
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            this.groupCall.v(k5Var, 0L, groupcall);
            this.groupCall.l(true);
            kq7.w1(this.currentAccount).o4(0L, this.groupCall);
            this.conference.inputGroupCall = new TLRPC.TL_inputGroupCall();
            ConferenceCall conferenceCall = this.conference;
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            TLRPC.GroupCall groupCall = groupcall.call;
            inputGroupCall.id = groupCall.id;
            inputGroupCall.access_hash = groupCall.access_hash;
            conferenceCall.groupCall = groupCall;
            startConferenceGroupCall(false, 0, null, false);
            HashSet<Long> hashSet = this.inviteUsersToConference;
            if (hashSet != null) {
                Iterator<Long> it = hashSet.iterator();
                while (it.hasNext()) {
                    long longValue = it.next().longValue();
                    wg2 wg2Var = this.groupCall;
                    if (wg2Var != null) {
                        wg2Var.a(longValue);
                    }
                }
            }
            yqe yqeVar = yqe.p1;
            if (yqeVar != null) {
                yqeVar.d();
            }
            pl5.O0(LaunchActivity.N1, k5.a(this.currentAccount), null, null, false, null);
            return;
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        kq7.w1(this.currentAccount).q4(updates.users, false);
        kq7.w1(this.currentAccount).j4(updates.chats, false);
        ArrayList A0 = kq7.A0(updates, fcc.class);
        int size = A0.size();
        TLRPC.GroupCall groupCall2 = null;
        int i = 0;
        while (i < size) {
            Object obj = A0.get(i);
            i++;
            groupCall2 = ((fcc) obj).call;
        }
        if (groupCall2 != null) {
            try {
                this.groupCallBottomSheetLatch.await(800L, timeUnit);
            } catch (InterruptedException e2) {
                mk4.g(e2, true);
            }
            this.groupCall.w(k5Var, groupCall2);
            this.groupCall.l(true);
            kq7.w1(this.currentAccount).o4(0L, this.groupCall);
            this.conference.inputGroupCall = new TLRPC.TL_inputGroupCall();
            ConferenceCall conferenceCall2 = this.conference;
            TLRPC.InputGroupCall inputGroupCall2 = conferenceCall2.inputGroupCall;
            inputGroupCall2.id = groupCall2.id;
            inputGroupCall2.access_hash = groupCall2.access_hash;
            fxd.a(conferenceCall2.groupCall, groupCall2);
            conferenceCall2.groupCall = groupCall2;
            startConferenceGroupCall(false, 0, null, false);
            HashSet<Long> hashSet2 = this.inviteUsersToConference;
            if (hashSet2 != null) {
                Iterator<Long> it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    long longValue2 = it2.next().longValue();
                    wg2 wg2Var2 = this.groupCall;
                    if (wg2Var2 != null) {
                        wg2Var2.a(longValue2);
                    }
                }
            }
            yqe yqeVar2 = yqe.p1;
            if (yqeVar2 != null) {
                yqeVar2.d();
            }
            pl5.O0(LaunchActivity.N1, k5.a(this.currentAccount), null, null, false, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$35(k5 k5Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new nbb((Object) this, (Object) tLObject, (Object) k5Var, (Object) tL_error, (byte) 28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$36(TLObject tLObject, int i, String str, TLRPC.TL_error tL_error) {
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error != null) {
                e38.f(this.currentAccount).k(e38.O0, 6, tL_error.text);
                hangUp(0);
                return;
            }
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        kq7.w1(this.currentAccount).q4(groupcall.users, false);
        kq7.w1(this.currentAccount).j4(groupcall.chats, false);
        this.groupCall.v(k5.a(this.currentAccount), 0L, groupcall);
        ConferenceCall conferenceCall = this.conference;
        conferenceCall.groupCall = groupcall.call;
        conferenceCall.inputGroupCall = this.joinConference;
        startConferenceGroupCall(false, i, str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$37(int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new lmb((byte) 4, i, (Object) this, (Object) tLObject, (Object) tL_error, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$38() {
        e38.e().k(e38.w2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$39(int i) {
        this.mySource[0] = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$40(TLRPC.GroupCallParticipant groupCallParticipant) {
        this.mySource[0] = groupCallParticipant.source;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$41(TLRPC.Updates updates, long j) {
        int i;
        x9c x9cVar = updates.update;
        if (x9cVar instanceof edc) {
            TLRPC.Message message = ((edc) x9cVar).message;
            if (message != null && (message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                i = message.id;
            }
            i = 0;
        } else if (x9cVar instanceof scc) {
            i = ((scc) x9cVar).id;
        } else {
            if (updates.updates != null) {
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    x9c x9cVar2 = updates.updates.get(i2);
                    if (x9cVar2 instanceof edc) {
                        TLRPC.Message message2 = ((edc) x9cVar2).message;
                        if (message2 != null && (message2.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                            i = message2.id;
                            break;
                        }
                    } else {
                        if (x9cVar2 instanceof scc) {
                            i = ((scc) x9cVar2).id;
                            break;
                        }
                    }
                }
            }
            i = 0;
        }
        wg2 wg2Var = this.groupCall;
        if (wg2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = wg2Var.k;
        Long valueOf = Long.valueOf(j);
        vg2 vg2Var = new vg2();
        vg2Var.a = i;
        vg2Var.b = true;
        vg2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, vg2Var);
        e38.f(this.currentAccount).k(e38.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$42(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        kh6 kh6Var = new kh6(34, this.currentAccount, new ta3(), T.getContext(), T);
        kh6Var.p1(null, arrayList, arrayList2, arrayList3, str);
        kh6Var.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$43(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, Runnable runnable) {
        if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            for (int i = 0; i < Math.min(arrayList.size(), vector.objects.size()); i++) {
                if (vector.objects.get(i) instanceof TL_account.requirementToContactPremium) {
                    arrayList2.add(Long.valueOf(((TLRPC.User) arrayList.get(i)).id));
                }
            }
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$44(ArrayList arrayList, ArrayList arrayList2, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new cse(tLObject, arrayList, arrayList2, runnable, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$45(HashSet hashSet, String str) {
        sjd sjdVar = new sjd();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            wg2 wg2Var = this.groupCall;
            if (wg2Var != null) {
                wg2Var.u(longValue);
            }
            arrayList.add(kq7.w1(this.currentAccount).b2(l));
            ArrayList<TLRPC.InputUser> arrayList4 = sjdVar.id;
            kq7 w1 = kq7.w1(this.currentAccount);
            arrayList4.add(w1.u1(w1.b2(l)));
        }
        fse fseVar = new fse(this, arrayList, arrayList2, arrayList3, str, (byte) 1);
        if (mfe.h(this.currentAccount).p()) {
            fseVar.run();
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(sjdVar, new v1e(arrayList, arrayList2, fseVar, (byte) 4));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$46(long j, HashSet hashSet, AtomicInteger atomicInteger, int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        VoIPService voIPService;
        if (tLObject instanceof TLRPC.Updates) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            kq7.w1(this.currentAccount).f4(updates, false);
            voIPService = this;
            an.h3(new ise(voIPService, updates, j, (byte) 1));
        } else {
            voIPService = this;
            if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
                hashSet.add(Long.valueOf(j));
            }
        }
        if (atomicInteger.incrementAndGet() != i || hashSet.isEmpty()) {
            return;
        }
        an.h3(new jse(voIPService, hashSet, str, (byte) 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$47(TLObject tLObject, TL_phone.PhoneCall phoneCall, zfd zfdVar) {
        if (tLObject instanceof fpc) {
            fpc fpcVar = (fpc) tLObject;
            Uri parse = Uri.parse(fpcVar.link);
            boolean z = true;
            String str = parse.getPathSegments().get(parse.getPathSegments().size() - 1);
            vfd vfdVar = new vfd();
            o4c o4cVar = new o4c();
            vfdVar.peer = o4cVar;
            o4cVar.access_hash = phoneCall.access_hash;
            o4cVar.id = phoneCall.id;
            TLRPC.TL_phoneCallDiscardReasonMigrateConferenceCall tL_phoneCallDiscardReasonMigrateConferenceCall = new TLRPC.TL_phoneCallDiscardReasonMigrateConferenceCall();
            vfdVar.reason = tL_phoneCallDiscardReasonMigrateConferenceCall;
            tL_phoneCallDiscardReasonMigrateConferenceCall.slug = str;
            vfdVar.duration = (int) (getCallDuration() / 1000);
            vfdVar.connection_id = 0L;
            vfdVar.video = this.inviteUsersToConferenceVideo;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(vfdVar, null);
            String str2 = fpcVar.link;
            int size = this.inviteUsersToConference.size();
            AtomicInteger atomicInteger = new AtomicInteger(0);
            HashSet hashSet = new HashSet();
            Iterator<Long> it = this.inviteUsersToConference.iterator();
            while (it.hasNext()) {
                Long next = it.next();
                long longValue = next.longValue();
                hgd hgdVar = new hgd();
                kq7 w1 = kq7.w1(this.currentAccount);
                hgdVar.user_id = w1.u1(w1.b2(next));
                hgdVar.call = zfdVar.call;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(hgdVar, new bse(this, longValue, hashSet, atomicInteger, size, str2, (byte) 1));
                z = z;
            }
            this.privateCall = null;
            e38 f = e38.f(this.currentAccount);
            Long valueOf = Long.valueOf(this.groupCall.b.id);
            Object[] objArr = new Object[3];
            objArr[0] = 0L;
            objArr[z ? 1 : 0] = valueOf;
            objArr[2] = Boolean.FALSE;
            f.k(e38.x2, objArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$48(TL_phone.PhoneCall phoneCall, zfd zfdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new ose(this, tLObject, phoneCall, zfdVar, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$49(TLRPC.Updates updates, long j) {
        int i;
        x9c x9cVar = updates.update;
        if (x9cVar instanceof edc) {
            TLRPC.Message message = ((edc) x9cVar).message;
            if (message != null && (message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                i = message.id;
            }
            i = 0;
        } else if (x9cVar instanceof scc) {
            i = ((scc) x9cVar).id;
        } else {
            if (updates.updates != null) {
                for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                    x9c x9cVar2 = updates.updates.get(i2);
                    if (x9cVar2 instanceof edc) {
                        TLRPC.Message message2 = ((edc) x9cVar2).message;
                        if (message2 != null && (message2.action instanceof TLRPC.TL_messageActionConferenceCall)) {
                            i = message2.id;
                            break;
                        }
                    } else {
                        if (x9cVar2 instanceof scc) {
                            i = ((scc) x9cVar2).id;
                            break;
                        }
                    }
                }
            }
            i = 0;
        }
        wg2 wg2Var = this.groupCall;
        if (wg2Var == null || i == 0) {
            return;
        }
        HashMap hashMap = wg2Var.k;
        Long valueOf = Long.valueOf(j);
        vg2 vg2Var = new vg2();
        vg2Var.a = i;
        vg2Var.b = true;
        vg2Var.c = System.currentTimeMillis();
        hashMap.put(valueOf, vg2Var);
        e38.f(this.currentAccount).k(e38.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$50(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, String str) {
        org.telegram.ui.ActionBar.e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        kh6 kh6Var = new kh6(34, this.currentAccount, new ta3(), T.getContext(), T);
        kh6Var.p1(null, arrayList, arrayList2, arrayList3, str);
        kh6Var.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$51(TLObject tLObject, ArrayList arrayList, ArrayList arrayList2, Runnable runnable) {
        if (tLObject instanceof Vector) {
            Vector vector = (Vector) tLObject;
            for (int i = 0; i < Math.min(arrayList.size(), vector.objects.size()); i++) {
                if (vector.objects.get(i) instanceof TL_account.requirementToContactPremium) {
                    arrayList2.add(Long.valueOf(((TLRPC.User) arrayList.get(i)).id));
                }
            }
        }
        runnable.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startConferenceGroupCall$52(ArrayList arrayList, ArrayList arrayList2, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new cse(tLObject, arrayList, arrayList2, runnable, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$53(HashSet hashSet, String str) {
        sjd sjdVar = new sjd();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            Long l = (Long) it.next();
            long longValue = l.longValue();
            wg2 wg2Var = this.groupCall;
            if (wg2Var != null) {
                wg2Var.u(longValue);
            }
            arrayList.add(kq7.w1(this.currentAccount).b2(l));
            ArrayList<TLRPC.InputUser> arrayList4 = sjdVar.id;
            kq7 w1 = kq7.w1(this.currentAccount);
            arrayList4.add(w1.u1(w1.b2(l)));
        }
        fse fseVar = new fse(this, arrayList, arrayList2, arrayList3, str, (byte) 0);
        if (mfe.h(this.currentAccount).p()) {
            fseVar.run();
        } else {
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(sjdVar, new v1e(arrayList, arrayList2, fseVar, (byte) 3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$54(long j, HashSet hashSet, AtomicInteger atomicInteger, int i, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 0;
        if (tLObject instanceof TLRPC.Updates) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            kq7.w1(this.currentAccount).f4(updates, false);
            an.h3(new ise(this, updates, j, (byte) 0));
        } else if (tL_error != null && "USER_PRIVACY_RESTRICTED".equalsIgnoreCase(tL_error.text)) {
            hashSet.add(Long.valueOf(j));
        }
        if (atomicInteger.incrementAndGet() != i || hashSet.isEmpty()) {
            return;
        }
        an.h3(new jse(this, hashSet, str, b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$55(ArrayList arrayList, boolean z) {
        boolean z2;
        byte b;
        TL_phone.PhoneCall phoneCall;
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
            this.conference.applyUpdate(0, (gcc) obj, true, null);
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
        an.i3(this.destroyConvertingRunnable, 5000L);
        if (this.inviteUsersToConference != null && (phoneCall = this.privateCall) != null && this.groupCall != null) {
            zfd zfdVar = new zfd();
            TLRPC.TL_inputGroupCall tL_inputGroupCall = new TLRPC.TL_inputGroupCall();
            zfdVar.call = tL_inputGroupCall;
            TLRPC.GroupCall groupCall = this.groupCall.b;
            tL_inputGroupCall.id = groupCall.id;
            tL_inputGroupCall.access_hash = groupCall.access_hash;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(zfdVar, new v1e(this, phoneCall, zfdVar, b));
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
                e38 f = e38.f(this.currentAccount);
                Long valueOf = Long.valueOf(j2);
                Long valueOf2 = Long.valueOf(this.groupCall.b.id);
                Object[] objArr = new Object[3];
                objArr[0] = valueOf;
                objArr[z3 ? 1 : 0] = valueOf2;
                objArr[2] = Boolean.FALSE;
                f.k(e38.x2, objArr);
                return;
            }
            long j3 = jArr2[i3];
            this.groupCall.a(j3);
            hgd hgdVar = new hgd();
            wg2 wg2Var = this.groupCall;
            hgdVar.call = wg2Var.h(wg2Var.a);
            hgdVar.user_id = kq7.w1(this.currentAccount).s1(j3);
            hgdVar.video = this.videoCall;
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(hgdVar, new bse(this, j3, hashSet, atomicInteger, length, str, (byte) 0));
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
            e38.f(this.currentAccount).k(e38.O0, 6, tL_error.text);
            hangUp(0);
        } else {
            org.telegram.ui.ActionBar.e T = LaunchActivity.T();
            if (T != null) {
                x51.b0(T).Q(R.raw.linkbroken, 36, qo6.M0(2131751745, null)).j().s = false;
            }
            hangUp(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startConferenceGroupCall$57(int i, boolean z, String str, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject == null) {
            an.h3(new yle(this, tL_error, str, (byte) 7));
            return;
        }
        an.h3(new xre(this, i, (byte) 3));
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        long selfId = getSelfId();
        ArrayList A0 = kq7.A0(updates, gcc.class);
        ArrayList z0 = kq7.z0(updates, fcc.class);
        int size = z0.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = z0.get(i2);
            i2++;
            TLRPC.GroupCall groupCall = ((fcc) obj).call;
            wg2 wg2Var = this.groupCall;
            if (wg2Var != null) {
                wg2Var.w(k5.a(this.currentAccount), groupCall);
            }
            ConferenceCall conferenceCall = this.conference;
            if (conferenceCall != null) {
                fxd.a(conferenceCall.groupCall, groupCall);
                conferenceCall.groupCall = groupCall;
            }
        }
        ArrayList z02 = kq7.z0(updates, kcc.class);
        int size2 = z02.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = z02.get(i3);
            i3++;
            kcc kccVar = (kcc) obj2;
            int size3 = kccVar.participants.size();
            int i4 = 0;
            while (true) {
                if (i4 < size3) {
                    TLRPC.GroupCallParticipant groupCallParticipant = kccVar.participants.get(i4);
                    if (vh7.F1(groupCallParticipant.peer) == selfId) {
                        an.h3(new yre(this, groupCallParticipant, (byte) 1));
                        if (a41.a) {
                            w50.q(groupCallParticipant.source, new StringBuilder("join source = "));
                        }
                    } else {
                        i4++;
                    }
                }
            }
        }
        ArrayList z03 = kq7.z0(updates, hcc.class);
        int size4 = z03.size();
        int i5 = 0;
        while (i5 < size4) {
            Object obj3 = z03.get(i5);
            i5++;
            hcc hccVar = (hcc) obj3;
            if (!hccVar.presentation) {
                this.myParams = hccVar.params;
            }
        }
        kq7.w1(this.currentAccount).f4(updates, false);
        an.h3(new jbe((Object) this, (Object) A0, z, (byte) 5));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startConferenceGroupCall$58(String str, int i, boolean z) {
        jgd jgdVar = new jgd();
        jgdVar.muted = this.micMute;
        jgdVar.video_stopped = this.videoState[0] != 2;
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall != null) {
            jgdVar.call = conferenceCall.inputGroupCall;
            jgdVar.flags |= 8;
            jgdVar.public_key = conferenceCall.getMyPublicKey();
            jgdVar.block = this.conference.getLastBlock();
        } else {
            wg2 wg2Var = this.groupCall;
            if (wg2Var != null) {
                jgdVar.call = wg2Var.h(wg2Var.a);
            }
        }
        l2c l2cVar = new l2c();
        jgdVar.params = l2cVar;
        l2cVar.data = str;
        if (!TextUtils.isEmpty(this.joinHash)) {
            jgdVar.invite_hash = this.joinHash;
            jgdVar.flags |= 2;
        }
        TLRPC.InputPeer inputPeer = this.groupCallPeer;
        if (inputPeer != null) {
            jgdVar.join_as = inputPeer;
        } else {
            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
            jgdVar.join_as = tL_inputPeerUser;
            tL_inputPeerUser.user_id = mfe.h(k5.a(this.currentAccount).a).e();
        }
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(jgdVar, new lq3(i, str, this, z));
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
            an.i3(r0, 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$24(fcc fccVar) {
        if (sharedInstance == null) {
            return;
        }
        TLRPC.GroupCall groupCall = this.groupCall.b;
        TLRPC.GroupCall groupCall2 = fccVar.call;
        groupCall.access_hash = groupCall2.access_hash;
        groupCall.id = groupCall2.id;
        kq7 w1 = kq7.w1(this.currentAccount);
        wg2 wg2Var = this.groupCall;
        w1.o4(wg2Var.c, wg2Var);
        startGroupCall(0, null, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$25(TLRPC.TL_error tL_error) {
        e38.f(this.currentAccount).k(e38.O0, 6, tL_error.text);
        hangUp(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startGroupCall$26(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject == null) {
            an.h3(new zre(this, tL_error, (byte) 2));
            return;
        }
        try {
            this.groupCallBottomSheetLatch.await(800L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            mk4.g(e, true);
        }
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        byte b = 0;
        int i = 0;
        while (true) {
            if (i >= updates.updates.size()) {
                break;
            }
            x9c x9cVar = updates.updates.get(i);
            if (x9cVar instanceof fcc) {
                an.h3(new lse(this, (fcc) x9cVar, b));
                break;
            }
            i++;
        }
        kq7.w1(this.currentAccount).f4(updates, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startGroupCall$27() {
        e38.e().k(e38.w2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$28(int i) {
        this.mySource[0] = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$29(TLRPC.GroupCallParticipant groupCallParticipant) {
        this.mySource[0] = groupCallParticipant.source;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$30(boolean z) {
        this.groupCall.l(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startGroupCall$31(TLRPC.TL_error tL_error) {
        TLRPC.ChatFull P0;
        if (!"JOIN_AS_PEER_INVALID".equals(tL_error.text)) {
            if ("GROUPCALL_SSRC_DUPLICATE_MUCH".equals(tL_error.text)) {
                createGroupInstance(0, false, false);
                return;
            }
            if ("GROUPCALL_INVALID".equals(tL_error.text) && this.chat != null) {
                kq7.w1(this.currentAccount).j3(0, this.chat.id, true);
            }
            e38.f(this.currentAccount).k(e38.O0, 6, tL_error.text);
            hangUp(0);
            return;
        }
        if (this.chat != null && (P0 = kq7.w1(this.currentAccount).P0(this.chat.id)) != null) {
            boolean z = P0 instanceof TLRPC.TL_chatFull;
            int i = P0.flags;
            if (z) {
                P0.flags = i & (-32769);
            } else {
                P0.flags = i & (-67108865);
            }
            P0.groupcall_default_join_as = null;
            v86.B1 = null;
        }
        hangUp(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCall$32(int i, boolean z, TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = 0;
        if (tLObject == null) {
            an.h3(new zre(this, tL_error, b));
            return;
        }
        an.h3(new xre(this, i, b));
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        long selfId = getSelfId();
        int size = updates.updates.size();
        for (int i2 = 0; i2 < size; i2++) {
            x9c x9cVar = updates.updates.get(i2);
            if (x9cVar instanceof kcc) {
                kcc kccVar = (kcc) x9cVar;
                int size2 = kccVar.participants.size();
                int i3 = 0;
                while (true) {
                    if (i3 < size2) {
                        TLRPC.GroupCallParticipant groupCallParticipant = kccVar.participants.get(i3);
                        if (vh7.F1(groupCallParticipant.peer) == selfId) {
                            an.h3(new yre(this, groupCallParticipant, b));
                            if (a41.a) {
                                w50.q(groupCallParticipant.source, new StringBuilder("join source = "));
                            }
                        } else {
                            i3++;
                        }
                    }
                }
            } else if (x9cVar instanceof hcc) {
                hcc hccVar = (hcc) x9cVar;
                if (!hccVar.presentation) {
                    this.myParams = hccVar.params;
                }
            }
        }
        kq7.w1(this.currentAccount).f4(updates, false);
        an.h3(new vc8((byte) 24, (Object) this, z));
        startGroupCheckShortpoll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCheckShortpoll$64(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (this.shortPollRunnable == null || sharedInstance == null || this.groupCall == null) {
            return;
        }
        if (!(tLObject instanceof TL_phone.groupCall)) {
            if (tL_error == null || !"GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                return;
            }
            stopSelf();
            return;
        }
        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
        kq7.w1(this.currentAccount).q4(groupcall.users, false);
        kq7.w1(this.currentAccount).j4(groupcall.chats, false);
        this.groupCall.w(k5.a(this.currentAccount), groupcall.call);
        this.groupCall.l(true);
        this.shortPollRunnable = null;
        this.checkRequestId = 0;
        startGroupCheckShortpoll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCheckShortpoll$65(TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new dse(this, tLObject, tL_error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startGroupCheckShortpoll$66(TLRPC.TL_error tL_error, TLObject tLObject, nfd nfdVar) {
        boolean z;
        boolean z2;
        TLRPC.GroupCall groupCall;
        if (this.shortPollRunnable == null || sharedInstance == null || this.groupCall == null) {
            return;
        }
        byte b = 1;
        if (this.conference != null && tL_error != null && "GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text) && this.groupCall.h(true) != null && this.groupCall.h(false) != null) {
            agd agdVar = new agd();
            agdVar.call = this.groupCall.h(false);
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(agdVar, new ese(this, b));
            return;
        }
        this.shortPollRunnable = null;
        this.checkRequestId = 0;
        if (tLObject instanceof Vector) {
            ArrayList<Integer> intArray = ((Vector) tLObject).toIntArray();
            int i = this.mySource[0];
            z2 = (i == 0 || !nfdVar.sources.contains(Integer.valueOf(i)) || intArray.contains(Integer.valueOf(this.mySource[0]))) ? false : true;
            int i2 = this.mySource[1];
            if (i2 != 0 && nfdVar.sources.contains(Integer.valueOf(i2)) && !intArray.contains(Integer.valueOf(this.mySource[1]))) {
                z = true;
            }
            z = false;
        } else {
            if (tL_error == null || tL_error.code != 400) {
                z = false;
            } else {
                int i3 = this.mySource[1];
                if (i3 == 0 || !nfdVar.sources.contains(Integer.valueOf(i3))) {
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
        if (iArr[1] == 0 && iArr[0] == 0 && ((groupCall = this.groupCall.b) == null || !groupCall.rtmp_stream)) {
            return;
        }
        startGroupCheckShortpoll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCheckShortpoll$67(nfd nfdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new ose(nfdVar, this, tLObject, tL_error));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startGroupCheckShortpoll$68() {
        wg2 wg2Var;
        TLRPC.GroupCall groupCall;
        if (this.shortPollRunnable == null || sharedInstance == null || (wg2Var = this.groupCall) == null) {
            return;
        }
        int[] iArr = this.mySource;
        byte b = 0;
        if (iArr[0] == 0 && iArr[1] == 0 && ((groupCall = wg2Var.b) == null || !groupCall.rtmp_stream)) {
            return;
        }
        nfd nfdVar = new nfd();
        TLRPC.InputGroupCall h = this.groupCall.h(true);
        wg2 wg2Var2 = this.groupCall;
        if (h != null) {
            nfdVar.call = wg2Var2.h(true);
        } else {
            nfdVar.call = wg2Var2.h(false);
        }
        int i = 0;
        while (true) {
            int[] iArr2 = this.mySource;
            if (i >= iArr2.length) {
                this.checkRequestId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(nfdVar, new ase(this, nfdVar, b));
                return;
            }
            int i2 = iArr2[i];
            if (i2 != 0) {
                nfdVar.sources.add(Integer.valueOf(i2));
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOutgoingCall$10(byte[] bArr, TLObject tLObject, TLRPC.TL_error tL_error) {
        an.h3(new nbb((a38) this, tL_error, tLObject, (Object) bArr, (byte) 29));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startOutgoingCall$11(at7 at7Var, TLObject tLObject, TLRPC.TL_error tL_error) {
        at7 at7Var2;
        this.callReqId = 0;
        if (this.endCallAfterRequest) {
            callEnded();
            return;
        }
        if (tL_error != null) {
            if (a41.a) {
                mk4.d("Error on getDhConfig " + tL_error);
            }
            callFailed();
            return;
        }
        mlc mlcVar = (mlc) tLObject;
        if (tLObject instanceof nlc) {
            byte[] bArr = mlcVar.p;
            int i = mlcVar.g;
            Pattern pattern = Utilities.a;
            if (!ConnectionsManager.native_isGoodPrime(bArr, i)) {
                callFailed();
                return;
            }
            byte[] bArr2 = mlcVar.p;
            at7Var.J();
            at7Var.y = bArr2;
            int i2 = mlcVar.g;
            at7Var.J();
            at7Var.H = i2;
            int i3 = mlcVar.version;
            at7Var.J();
            at7Var.x = i3;
            at7Var.J();
            int i4 = at7Var.x;
            at7Var.J();
            int i5 = at7Var.H;
            at7Var.J();
            at7Var2 = at7Var;
            at7Var.a.b(new us1((Object) at7Var2, i4, i5, (Object) at7Var.y, (byte) 10));
        } else {
            at7Var2 = at7Var;
        }
        byte[] bArr3 = new byte[256];
        for (int i6 = 0; i6 < 256; i6++) {
            bArr3[i6] = (byte) (((byte) (Utilities.b.nextDouble() * 256.0d)) ^ mlcVar.random[i6]);
        }
        at7Var2.J();
        BigInteger valueOf = BigInteger.valueOf(at7Var2.H);
        byte b = 1;
        BigInteger bigInteger = new BigInteger(1, bArr3);
        at7Var2.J();
        byte[] byteArray = valueOf.modPow(bigInteger, new BigInteger(1, at7Var2.y)).toByteArray();
        if (byteArray.length > 256) {
            byte[] bArr4 = new byte[256];
            System.arraycopy(byteArray, 1, bArr4, 0, 256);
            byteArray = bArr4;
        }
        ogd ogdVar = new ogd();
        ogdVar.user_id = kq7.w1(this.currentAccount).u1(this.user);
        TL_phone.TL_phoneCallProtocol tL_phoneCallProtocol = new TL_phone.TL_phoneCallProtocol();
        ogdVar.protocol = tL_phoneCallProtocol;
        ogdVar.video = this.videoCall;
        tL_phoneCallProtocol.udp_p2p = true;
        tL_phoneCallProtocol.udp_reflector = true;
        tL_phoneCallProtocol.min_layer = 65;
        tL_phoneCallProtocol.max_layer = Instance.getConnectionMaxLayer();
        Collections.addAll(ogdVar.protocol.library_versions, NativeInstance.getAllVersions());
        this.g_a = byteArray;
        ogdVar.g_a_hash = Utilities.o(byteArray.length, byteArray);
        ogdVar.random_id = Utilities.b.nextInt();
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(ogdVar, new ase(this, bArr3, b), 65536);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$startOutgoingCall$6() {
        e38.e().k(e38.w2, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startOutgoingCall$7(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (a41.a) {
            if (tL_error != null) {
                mk4.d("error on phone.discardCall: " + tL_error);
            } else {
                mk4.b("phone.discardCall " + tLObject);
            }
        }
        an.h3(new wre(this, (byte) 26));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startOutgoingCall$8() {
        this.timeoutRunnable = null;
        vfd vfdVar = new vfd();
        o4c o4cVar = new o4c();
        vfdVar.peer = o4cVar;
        TL_phone.PhoneCall phoneCall = this.privateCall;
        o4cVar.access_hash = phoneCall.access_hash;
        o4cVar.id = phoneCall.id;
        vfdVar.reason = new TLRPC.TL_phoneCallDiscardReasonMissed();
        mk4.d("discardCall " + vfdVar.reason);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(vfdVar, new ese(this, (byte) 0), 65536);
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
            if (a41.a) {
                mk4.d("Error on phone.requestCall: " + tL_error);
            }
            callFailed();
            return;
        }
        this.privateCall = ((kpc) tLObject).phone_call;
        this.a_or_b = bArr;
        dispatchStateChanged(13);
        if (this.endCallAfterRequest) {
            hangUp();
            return;
        }
        if (this.pendingUpdates.size() > 0 && this.privateCall != null) {
            ArrayList<TL_phone.PhoneCall> arrayList = this.pendingUpdates;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                TL_phone.PhoneCall phoneCall = arrayList.get(i2);
                i2++;
                onCallUpdated(phoneCall);
            }
            this.pendingUpdates.clear();
        }
        wre wreVar = new wre(this, (byte) 21);
        this.timeoutRunnable = wreVar;
        an.i3(wreVar, kq7.w1(this.currentAccount).e3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startRingtoneAndVibration$93(MediaPlayer mediaPlayer) {
        try {
            this.ringtonePlayer.start();
        } catch (Throwable th) {
            mk4.g(th, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startScreenCapture$60(int i) {
        this.mySource[1] = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startScreenCapture$61(TLRPC.Updates updates) {
        if (this.tgVoip[1] != null) {
            long selfId = getSelfId();
            int size = updates.updates.size();
            for (int i = 0; i < size; i++) {
                x9c x9cVar = updates.updates.get(i);
                if (x9cVar instanceof hcc) {
                    hcc hccVar = (hcc) x9cVar;
                    if (hccVar.presentation) {
                        this.tgVoip[1].setJoinResponsePayload(hccVar.params.data);
                    }
                } else if (x9cVar instanceof kcc) {
                    kcc kccVar = (kcc) x9cVar;
                    int size2 = kccVar.participants.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 < size2) {
                            TLRPC.GroupCallParticipant groupCallParticipant = kccVar.participants.get(i2);
                            if (vh7.F1(groupCallParticipant.peer) == selfId) {
                                TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = groupCallParticipant.presentation;
                                if (tL_groupCallParticipantVideo != null) {
                                    if ((tL_groupCallParticipantVideo.flags & 2) != 0) {
                                        this.mySource[1] = tL_groupCallParticipantVideo.audio_source;
                                    } else {
                                        int size3 = tL_groupCallParticipantVideo.source_groups.size();
                                        for (int i3 = 0; i3 < size3; i3++) {
                                            l3c l3cVar = groupCallParticipant.presentation.source_groups.get(i3);
                                            if (l3cVar.sources.size() > 0) {
                                                this.mySource[1] = l3cVar.sources.get(0).intValue();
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
        TLRPC.ChatFull P0;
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
                kq7.w1(this.currentAccount).j3(0, this.chat.id, true);
                return;
            }
        }
        if (this.chat != null && (P0 = kq7.w1(this.currentAccount).P0(this.chat.id)) != null) {
            boolean z = P0 instanceof TLRPC.TL_chatFull;
            int i = P0.flags;
            if (z) {
                P0.flags = i & (-32769);
            } else {
                P0.flags = i & (-67108865);
            }
            P0.groupcall_default_join_as = null;
            v86.B1 = null;
        }
        hangUp(2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startScreenCapture$63(int i, TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject == null) {
            an.h3(new zre(this, tL_error, (byte) 1));
            return;
        }
        an.h3(new xre(this, i, (byte) 4));
        TLRPC.Updates updates = (TLRPC.Updates) tLObject;
        an.h3(new mge(this, updates, (byte) 29));
        kq7.w1(this.currentAccount).f4(updates, false);
        startGroupCheckShortpoll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopScreenCapture$15(TLObject tLObject, TLRPC.TL_error tL_error) {
        if (tLObject != null) {
            kq7.w1(this.currentAccount).f4((TLRPC.Updates) tLObject, false);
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
        voipAudioManager.isBluetoothAndSpeakerOnAsync(new kse(this, (byte) 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toggleSpeakerphoneOrShowRouteSheet$90(DialogInterface dialogInterface, int i) {
        if (getSharedInstance() == null) {
            return;
        }
        setAudioOutput(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$toggleSpeakerphoneOrShowRouteSheet$91(d01 d01Var, Integer num, DialogInterface dialogInterface) {
        for (int i = 0; i < d01Var.y0.size(); i++) {
            int i2 = ord.d5;
            d01Var.t0(i, ord.v0(null, i2, false), ord.v0(null, i2, false));
        }
        if (num != null) {
            int v0 = ord.v0(null, ord.e5, false);
            d01Var.t0(num.intValue(), v0, v0);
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
            String str = ((l2c) tLObject).data;
            Instance.setGlobalServerConfig(str);
            sharedPreferences.edit().putString("voip_server_config", str).commit();
        }
    }

    private void loadResources() {
        CallAudioDevice.setPlayoutUsage(2);
        Utilities.e.b(new wre(this, (byte) 19));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: onBroadcastStateChanged, reason: merged with bridge method [inline-methods] */
    public void lambda$createGroupInstance$76(boolean z, boolean z2) {
        wg2 wg2Var;
        if (z2 || isRtmpStreamCall()) {
            return;
        }
        if (!z) {
            stopBroadcastListenerSession();
            return;
        }
        NativeInstance nativeInstance = this.tgVoip[0];
        if (this.broadcastListenerSession != null || nativeInstance == null || (wg2Var = this.groupCall) == null) {
            return;
        }
        z21 z21Var = new z21(this.currentAccount, wg2Var.h(wg2Var.a), getStreamDatacenterId(), nativeInstance, new fl8((Object) this, (Object) wg2Var, (Object) nativeInstance, (byte) 21));
        this.broadcastListenerSession = z21Var;
        byte b = 6;
        z21Var.b.post(new lfe(b, z21Var, org.telegram.messenger.a.o()));
        updateBroadcastVideoRequests();
        z21 z21Var2 = this.broadcastListenerSession;
        Handler handler = z21Var2.b;
        q21 q21Var = z21Var2.d;
        Objects.requireNonNull(q21Var);
        handler.post(new z11(q21Var, b));
    }

    private void onTgVoipStop(Instance.FinalState finalState) {
        if (this.user == null || this.privateCall == null || finalState == null) {
            return;
        }
        if (TextUtils.isEmpty(finalState.debugLog)) {
            try {
                finalState.debugLog = getStringFromFile(lre.e(String.valueOf(this.privateCall.id)));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        kq7 w1 = kq7.w1(this.currentAccount);
        VoIPDebugToSend voIPDebugToSend = w1.k1;
        if (voIPDebugToSend == null) {
            voIPDebugToSend = new VoIPDebugToSend(this.currentAccount);
            w1.k1 = voIPDebugToSend;
        }
        VoIPDebugToSend voIPDebugToSend2 = voIPDebugToSend;
        TL_phone.PhoneCall phoneCall = this.privateCall;
        voIPDebugToSend2.push(phoneCall.id, phoneCall.access_hash, finalState, this.lastLogFilePath);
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
        at7 b0 = at7.b0(this.currentAccount);
        b0.J();
        BigInteger bigInteger = new BigInteger(1, b0.y);
        BigInteger bigInteger2 = new BigInteger(1, this.privateCall.g_b);
        if (!Utilities.w(bigInteger2, bigInteger)) {
            if (a41.a) {
                mk4.l("stopping VoIP service, bad Ga and Gb");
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
            ofd ofdVar = new ofd();
            ofdVar.g_a = this.g_a;
            ofdVar.key_fingerprint = g;
            o4c o4cVar = new o4c();
            ofdVar.peer = o4cVar;
            TL_phone.PhoneCall phoneCall = this.privateCall;
            o4cVar.id = phoneCall.id;
            o4cVar.access_hash = phoneCall.access_hash;
            TL_phone.TL_phoneCallProtocol tL_phoneCallProtocol = new TL_phone.TL_phoneCallProtocol();
            ofdVar.protocol = tL_phoneCallProtocol;
            tL_phoneCallProtocol.max_layer = Instance.getConnectionMaxLayer();
            TL_phone.PhoneCallProtocol phoneCallProtocol = ofdVar.protocol;
            phoneCallProtocol.min_layer = 65;
            phoneCallProtocol.udp_reflector = true;
            phoneCallProtocol.udp_p2p = true;
            Collections.addAll(phoneCallProtocol.library_versions, NativeInstance.getAllVersions());
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(ofdVar, new ese(this, (byte) 4));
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
        ofd ofdVar2 = new ofd();
        ofdVar2.g_a = this.g_a;
        ofdVar2.key_fingerprint = g2;
        o4c o4cVar2 = new o4c();
        ofdVar2.peer = o4cVar2;
        TL_phone.PhoneCall phoneCall2 = this.privateCall;
        o4cVar2.id = phoneCall2.id;
        o4cVar2.access_hash = phoneCall2.access_hash;
        TL_phone.TL_phoneCallProtocol tL_phoneCallProtocol2 = new TL_phone.TL_phoneCallProtocol();
        ofdVar2.protocol = tL_phoneCallProtocol2;
        tL_phoneCallProtocol2.max_layer = Instance.getConnectionMaxLayer();
        TL_phone.PhoneCallProtocol phoneCallProtocol2 = ofdVar2.protocol;
        phoneCallProtocol2.min_layer = 65;
        phoneCallProtocol2.udp_reflector = true;
        phoneCallProtocol2.udp_p2p = true;
        Collections.addAll(phoneCallProtocol2.library_versions, NativeInstance.getAllVersions());
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(ofdVar2, new ese(this, (byte) 4));
    }

    private void releaseRtmpStreamPlayer() {
        l9a l9aVar = this.rtmpStreamPlayer;
        if (l9aVar != null) {
            m9a m9aVar = this.rtmpStreamVideoSinks;
            mre mreVar = m9aVar != null ? new mre(m9aVar, (byte) 3) : null;
            if (!l9aVar.b.post(new d9a(l9aVar, mreVar, (byte) 1)) && mreVar != null) {
                mreVar.run();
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
            m9a m9aVar = this.rtmpStreamVideoSinks;
            if (m9aVar != null) {
                m9aVar.a.remove(proxyVideoSink);
            }
        } else {
            NativeInstance nativeInstance = this.tgVoip[0];
            if (nativeInstance != null) {
                nativeInstance.removeIncomingVideoOutput(proxyVideoSink.nativeInstance);
            }
        }
        an.h3(new wre(this, (byte) 17));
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
        Notification.Builder contentIntent = new Notification.Builder(this).setContentTitle(z ? qo6.M0(2131742742, null) : qo6.M0(2131742745, null)).setSmallIcon(R.drawable.call).setContentIntent(PendingIntent.getActivity(this, 0, intent, 33554432));
        if (Build.VERSION.SDK_INT >= 26) {
            SharedPreferences h1 = kq7.h1();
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
                    if (a41.a) {
                        mk4.b("User messed up the notification channel; deleting it and creating a proper one");
                    }
                    notificationManager.deleteNotificationChannel("incoming_calls4" + i4);
                    i4++;
                    h1.edit().putInt("calls_notification_channel", i4).commit();
                } else {
                    z2 = false;
                    if (z2) {
                        AudioAttributes build = new AudioAttributes.Builder().setContentType(4).setLegacyStreamType(2).setUsage(2).build();
                        zl.g();
                        NotificationChannel notificationChannel4 = new NotificationChannel(ayb.i(i4, "incoming_calls4"), qo6.M0(2131748845, null), 4);
                        try {
                            notificationChannel4.setSound(null, build);
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        notificationChannel4.setDescription(qo6.M0(2131748844, null));
                        notificationChannel4.enableVibration(false);
                        notificationChannel4.enableLights(false);
                        notificationChannel4.setBypassDnd(true);
                        try {
                            notificationManager.createNotificationChannel(notificationChannel4);
                        } catch (Exception e2) {
                            mk4.g(e2, true);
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
        String M0 = qo6.M0(2131742863, null);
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
        String M02 = qo6.M0(2131742949, null);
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
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            if (!TextUtils.isEmpty(user.phone)) {
                contentIntent.addPerson("tel:" + user.phone);
            }
        }
        if (i5 >= 31) {
            Bitmap roundAvatarBitmap = getRoundAvatarBitmap(this, this.currentAccount, tLObject);
            String o = b03.o(tLObject);
            if (TextUtils.isEmpty(o)) {
                o = "___";
            }
            contentIntent.setStyle(Notification.CallStyle.forIncomingCall(if5.a().setName(o).setIcon(Icon.createWithAdaptiveBitmap(roundAvatarBitmap)).build(), broadcast, broadcast2));
            notification = contentIntent.build();
        } else {
            contentIntent.addAction(R.drawable.ic_call_end_white_24dp, str2, broadcast);
            contentIntent.addAction(R.drawable.call, M02, broadcast2);
            contentIntent.setContentText(str);
            RemoteViews remoteViews = new RemoteViews(getPackageName(), qo6.a0 ? R.layout.call_notification_rtl : R.layout.call_notification);
            remoteViews.setTextViewText(R.id.name, str);
            remoteViews.setViewVisibility(R.id.subtitle, 8);
            if (mfe.c() > 1) {
                TLRPC.User f = mfe.h(this.currentAccount).f();
                remoteViews.setTextViewText(R.id.title, z ? qo6.a0("VoipInVideoCallBrandingWithName", null, 2131742741, b03.m(0, f.first_name, f.last_name)) : qo6.a0("VoipInCallBrandingWithName", null, 2131742744, b03.m(0, f.first_name, f.last_name)));
            } else {
                remoteViews.setTextViewText(R.id.title, qo6.M0(z ? 2131742742 : 2131742745, null));
            }
            Bitmap roundAvatarBitmap2 = getRoundAvatarBitmap(this, this.currentAccount, tLObject);
            remoteViews.setTextViewText(R.id.answer_text, qo6.M0(2131742949, null));
            remoteViews.setTextViewText(R.id.decline_text, qo6.M0(2131742863, null));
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
            contentIntent.setContentTitle(qo6.M0(2131742871, null));
            if (isMicMute()) {
                i = R.drawable.voicechat_muted;
            }
            contentIntent.setSmallIcon(i);
        } else if (this.groupCall != null) {
            contentIntent.setContentTitle(qo6.M0(yg2.W(this.chat) ? 2131742740 : 2131742664, null));
            if (isMicMute()) {
                i = R.drawable.voicechat_muted;
            }
            contentIntent.setSmallIcon(i);
        } else {
            contentIntent.setContentTitle(qo6.M0(2131742710, null));
            contentIntent.setSmallIcon(R.drawable.call);
            contentIntent.setOngoing(true);
        }
        Intent intent = new Intent(this, (Class<?>) VoIPActionsReceiver.class);
        intent.setAction(getPackageName() + ".END_CALL");
        if (isConference()) {
            contentIntent.addAction(R.drawable.ic_call_end_white_24dp, qo6.M0(2131742868, null), PendingIntent.getBroadcast(this, 0, intent, 167772160));
        } else if (this.groupCall != null) {
            contentIntent.addAction(R.drawable.ic_call_end_white_24dp, qo6.M0(yg2.W(this.chat) ? 2131742916 : 2131742806, null), PendingIntent.getBroadcast(this, 0, intent, 167772160));
        } else {
            contentIntent.addAction(R.drawable.ic_call_end_white_24dp, qo6.M0(2131742857, null), PendingIntent.getBroadcast(this, 0, intent, 167772160));
        }
        contentIntent.setPriority(2);
        contentIntent.setShowWhen(false);
        if (Build.VERSION.SDK_INT >= 26) {
            contentIntent.setColor(-14143951);
            contentIntent.setColorized(true);
            c58.c();
            contentIntent.setChannelId(c58.n0);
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
                    mk4.g(e, true);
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
                this.groupCallPeer = kq7.r1(mfe.h(this.currentAccount).f());
            }
            byte b = 1;
            if (z) {
                k5 a = k5.a(this.currentAccount);
                this.conference = new ConferenceCall(this.currentAccount, mfe.h(a.a).e()) { // from class: org.telegram.messenger.voip.VoIPService.7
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
                wg2 wg2Var = new wg2();
                this.groupCall = wg2Var;
                wg2Var.b = new TLRPC.TL_groupCall();
                wg2 wg2Var2 = this.groupCall;
                TLRPC.GroupCall groupCall = wg2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                groupCall.rtmp_stream = this.isRtmpStream;
                wg2Var2.c = 0L;
                wg2Var2.C = k5.a(this.currentAccount);
                this.groupCall.y(this.groupCallPeer);
                this.groupCall.f();
                dispatchStateChanged(6);
                pfd pfdVar = new pfd();
                pfdVar.random_id = Utilities.b.nextInt();
                this.groupCallBottomSheetLatch = new CountDownLatch(1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(pfdVar, new ase(this, a, (byte) 2), 65536);
                return;
            }
            if (this.conference == null) {
                int i2 = this.currentAccount;
                ConferenceCall conferenceCall = new ConferenceCall(i2, mfe.h(i2).e()) { // from class: org.telegram.messenger.voip.VoIPService.8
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
                wg2 wg2Var3 = new wg2();
                this.groupCall = wg2Var3;
                wg2Var3.a = true;
                wg2Var3.b = new TLRPC.TL_groupCall();
                TLRPC.GroupCall groupCall2 = this.groupCall.b;
                groupCall2.participants_count = 0;
                groupCall2.version = 1;
                groupCall2.can_start_video = true;
                groupCall2.can_change_join_muted = true;
                groupCall2.rtmp_stream = this.isRtmpStream;
                if (this.joinConference instanceof TLRPC.TL_inputGroupCallSlug) {
                    groupCall2.invite_link = "https://t.me/call/" + this.joinConference.slug;
                }
                wg2 wg2Var4 = this.groupCall;
                wg2Var4.c = 0L;
                wg2Var4.C = k5.a(this.currentAccount);
                this.groupCall.y(this.groupCallPeer);
                this.groupCall.f();
                TLRPC.GroupCall groupCall3 = this.joinConferenceCall;
                if (groupCall3 != null) {
                    this.conference.groupCall = groupCall3;
                    this.groupCall.w(k5.a(this.currentAccount), this.joinConferenceCall);
                    this.joinConferenceCall = null;
                }
            }
            byte b2 = 14;
            if (this.conference.groupCall == null) {
                agd agdVar = new agd();
                agdVar.call = this.joinConference;
                agdVar.limit = 10;
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(agdVar, new wo7(this, i, str, b2));
                return;
            }
            if (str != null) {
                if (getSharedInstance() != null) {
                    if (this.groupCall == null && this.conference == null) {
                        return;
                    }
                    dispatchStateChanged(1);
                    if (a41.a) {
                        mk4.b("initital source = " + i);
                    }
                    fv1 fv1Var = new fv1((Object) this, (Object) str, i, z, (byte) 11);
                    if (z2) {
                        this.conference.reset();
                    }
                    this.conference.requestLastBlock(new lse(this, fv1Var, b));
                    return;
                }
                return;
            }
            configureDeviceForCall();
            showNotification();
            an.h3(new wbb(b2));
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
            yqe yqeVar = yqe.p1;
            if (yqeVar != null) {
                yqeVar.d();
            }
            pl5.O0(LaunchActivity.N1, k5.a(mfe.w0), null, null, false, null);
        }
    }

    private void startConnectingSound() {
        Utilities.e.b(new wre(this, (byte) 29));
    }

    private void startGroupCall(int i, String str, boolean z) {
        if (sharedInstance == this) {
            byte b = 2;
            if (this.createGroupCall) {
                wg2 wg2Var = new wg2();
                this.groupCall = wg2Var;
                wg2Var.b = new TLRPC.TL_groupCall();
                wg2 wg2Var2 = this.groupCall;
                TLRPC.GroupCall groupCall = wg2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                groupCall.rtmp_stream = this.isRtmpStream;
                wg2Var2.c = this.chat.id;
                wg2Var2.C = k5.a(this.currentAccount);
                this.groupCall.y(this.groupCallPeer);
                this.groupCall.f();
                dispatchStateChanged(6);
                qfd qfdVar = new qfd();
                qfdVar.peer = kq7.p1(this.chat);
                qfdVar.random_id = Utilities.b.nextInt();
                int i2 = this.scheduleDate;
                if (i2 != 0) {
                    qfdVar.schedule_date = i2;
                    qfdVar.flags |= 2;
                }
                qfdVar.rtmp_stream = this.isRtmpStream;
                this.groupCallBottomSheetLatch = new CountDownLatch(1);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(qfdVar, new ese(this, (byte) 5), 65536);
                this.createGroupCall = false;
                return;
            }
            if (str == null) {
                if (this.groupCall == null && this.chat != null) {
                    wg2 i1 = kq7.w1(this.currentAccount).i1(this.chat.id, false, null);
                    this.groupCall = i1;
                    if (i1 != null) {
                        i1.y(this.groupCallPeer);
                    }
                }
                configureDeviceForCall();
                showNotification();
                an.h3(new wbb((byte) 16));
                createFirstGroupInstance();
                return;
            }
            if (getSharedInstance() == null || this.groupCall == null) {
                return;
            }
            dispatchStateChanged(1);
            if (a41.a) {
                mk4.b("initital source = " + i);
            }
            jgd jgdVar = new jgd();
            jgdVar.muted = this.micMute;
            jgdVar.video_stopped = this.videoState[0] != 2;
            wg2 wg2Var3 = this.groupCall;
            jgdVar.call = wg2Var3.h(wg2Var3.a);
            l2c l2cVar = new l2c();
            jgdVar.params = l2cVar;
            l2cVar.data = str;
            if (!TextUtils.isEmpty(this.joinHash)) {
                jgdVar.invite_hash = this.joinHash;
                jgdVar.flags |= 2;
            }
            TLRPC.InputPeer inputPeer = this.groupCallPeer;
            if (inputPeer != null) {
                jgdVar.join_as = inputPeer;
            } else {
                TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
                jgdVar.join_as = tL_inputPeerUser;
                tL_inputPeerUser.user_id = mfe.h(k5.a(this.currentAccount).a).e();
            }
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(jgdVar, new ki5(this, i, z, b));
        }
    }

    private void startGroupCheckShortpoll() {
        wg2 wg2Var;
        TLRPC.GroupCall groupCall;
        if (this.shortPollRunnable != null || sharedInstance == null || (wg2Var = this.groupCall) == null) {
            return;
        }
        int[] iArr = this.mySource;
        if (iArr[0] == 0 && iArr[1] == 0 && ((groupCall = wg2Var.b) == null || !groupCall.rtmp_stream)) {
            return;
        }
        wre wreVar = new wre(this, (byte) 27);
        this.shortPollRunnable = wreVar;
        an.i3(wreVar, 4000L);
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
        an.h3(new wbb((byte) 15));
        Utilities.b.nextBytes(new byte[256]);
        w5d w5dVar = new w5d();
        w5dVar.random_length = 256;
        at7 b0 = at7.b0(this.currentAccount);
        b0.J();
        w5dVar.version = b0.x;
        this.callReqId = ConnectionsManager.getInstance(this.currentAccount).sendRequest(w5dVar, new mse(this, b0, (byte) 0), 65536);
    }

    private void startRatingActivity() {
        try {
            PendingIntent.getActivity(this, 0, new Intent(this, (Class<?>) VoIPFeedbackActivity.class).putExtra("call_id", this.privateCall.id).putExtra("call_access_hash", this.privateCall.access_hash).putExtra("call_video", this.privateCall.video).putExtra("account", this.currentAccount).addFlags(805306368), 33554432).send();
        } catch (Exception e) {
            if (a41.a) {
                mk4.e("Error starting incall activity", e);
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
            if (a41.a) {
                g19.r(this.privateCall.id, new StringBuilder("starting ringing for call "));
            }
            dispatchStateChanged(15);
            boolean z = this.notificationsDisabled;
            TLRPC.User user = this.user;
            if (!z) {
                showIncomingNotification(b03.m(0, user.first_name, user.last_name), this.user, this.privateCall.video, 0);
                if (a41.a) {
                    mk4.b("Showing incoming call notification");
                    return;
                }
                return;
            }
            startRingtoneAndVibration(user.id);
            if (a41.a) {
                mk4.b("Starting incall activity for incoming call");
            }
            try {
                PendingIntent.getActivity(this, 12345, new Intent(this, (Class<?>) LaunchActivity.class).setAction("voip"), 33554432).send();
            } catch (Exception e) {
                if (a41.a) {
                    mk4.e("Error starting incall activity", e);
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
        SharedPreferences sharedPreferences = kq7.w1(this.currentAccount).c4;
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
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: hse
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
                mk4.g(e, true);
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
                    mk4.b("start ringtone with " + z + " " + parse);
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
            mk4.b("start ringtone with " + z + " " + parse);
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
        l9a rtmpStreamPlayer = getRtmpStreamPlayer();
        if (rtmpStreamPlayer != null) {
            Handler handler = rtmpStreamPlayer.b;
            if (!this.rtmpStreamPlayerStarted) {
                this.rtmpStreamPlayerStarted = true;
                handler.post(new b8a(rtmpStreamPlayer, (byte) 3));
            } else if (this.rtmpStreamRejoining) {
                this.rtmpStreamRejoining = false;
                q21 q21Var = rtmpStreamPlayer.e;
                Objects.requireNonNull(q21Var);
                handler.post(new z11(q21Var, (byte) 7));
            }
        }
    }

    private void startScreenCapture(int i, String str) {
        if (getSharedInstance() == null || this.groupCall == null) {
            return;
        }
        this.mySource[1] = 0;
        kgd kgdVar = new kgd();
        wg2 wg2Var = this.groupCall;
        kgdVar.call = wg2Var.h(wg2Var.a);
        l2c l2cVar = new l2c();
        kgdVar.params = l2cVar;
        l2cVar.data = str;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(kgdVar, new g52(this, i, (byte) 9));
    }

    private void stopBroadcastListenerSession() {
        z21 z21Var = this.broadcastListenerSession;
        if (z21Var != null) {
            z21Var.k();
            this.broadcastListenerSession = null;
        }
        this.broadcastListenerRejoining = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBluetoothHeadsetState(boolean z) {
        if (z != this.isBtHeadsetConnected) {
            if (a41.a) {
                mk4.b("updateBluetoothHeadsetState: " + z);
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
                if (a41.a) {
                    mk4.b("SCO already active, setting audio routing");
                }
                if (!hasRtmpStream()) {
                    audioManager.setSpeakerphoneOn(false);
                    voipAudioManager.setBluetoothOn(true);
                }
            } else {
                if (a41.a) {
                    mk4.b("startBluetoothSco");
                }
                if (!hasRtmpStream()) {
                    this.needSwitchToBluetoothAfterScoActivates = true;
                    an.i3(new mre(voipAudioManager, (byte) 4), 500L);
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
                arrayList.add(new n21(str, num != null ? num.intValue() : 1));
            }
        }
        z21 z21Var = this.broadcastListenerSession;
        z21Var.getClass();
        z21Var.b.post(new y20(z21Var, new ArrayList(arrayList), (byte) 28));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: updateConnectionState, reason: merged with bridge method [inline-methods] */
    public void lambda$createGroupInstance$75(int i, int i2, boolean z) {
        if (i == 0) {
            byte b = 3;
            byte b2 = 5;
            dispatchStateChanged((i2 == 1 || this.switchingStream) ? 3 : 5);
            if (this.switchingStream && (i2 == 0 || (i2 == 1 && z))) {
                xre xreVar = new xre(this, i, b2);
                this.switchingStreamTimeoutRunnable = xreVar;
                an.i3(xreVar, 3000L);
            }
            if (i2 == 0) {
                startGroupCheckShortpoll();
                if (!this.playedConnectedSound || this.spPlayId != 0 || this.switchingStream || this.switchingAccount) {
                    return;
                }
                Utilities.e.b(new sse(this, (byte) 2));
                return;
            }
            cancelGroupCheckShortPoll();
            if (!z) {
                this.switchingStream = false;
                this.switchingAccount = false;
            }
            Runnable runnable = this.switchingStreamTimeoutRunnable;
            if (runnable != null) {
                an.r(runnable);
                this.switchingStreamTimeoutRunnable = null;
            }
            if (this.playedConnectedSound) {
                Utilities.e.b(new sse(this, b));
                Runnable runnable2 = this.connectingSoundRunnable;
                if (runnable2 != null) {
                    an.r(runnable2);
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
        l9a l9aVar = this.rtmpStreamPlayer;
        if (l9aVar != null) {
            l9aVar.k(org.telegram.messenger.a.o());
        }
        z21 z21Var = this.broadcastListenerSession;
        if (z21Var != null) {
            z21Var.b.post(new lfe((byte) 6, z21Var, org.telegram.messenger.a.o()));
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
        SharedPreferences sharedPreferences = kq7.w1(this.currentAccount).d4;
        Instance.setGlobalServerConfig(sharedPreferences.getString("voip_server_config", "{}"));
        byte b = 24;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(new asc(b), new sja(sharedPreferences, b));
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
                    ilb.c(this.currentAccount).h(1, 0, j2);
                }
                if (j3 > 0) {
                    ilb.c(this.currentAccount).f(1, 0, j3);
                }
                if (j4 > 0) {
                    ilb c = ilb.c(this.currentAccount);
                    NetworkInfo networkInfo = this.lastNetInfo;
                    c.h((networkInfo == null || !networkInfo.isRoaming()) ? 0 : 2, 0, j4);
                }
                if (j5 > 0) {
                    ilb c2 = ilb.c(this.currentAccount);
                    NetworkInfo networkInfo2 = this.lastNetInfo;
                    c2.f((networkInfo2 == null || !networkInfo2.isRoaming()) ? 0 : 2, 0, j5);
                }
            }
        }
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public void acceptIncomingCall() {
        updateCurrentForegroundType();
        kq7.w1(this.currentAccount).f4 = false;
        stopRinging();
        showNotification();
        configureDeviceForCall();
        startConnectingSound();
        dispatchStateChanged(12);
        an.h3(new wbb((byte) 18));
        at7 b0 = at7.b0(this.currentAccount);
        w5d w5dVar = new w5d();
        w5dVar.random_length = 256;
        b0.J();
        w5dVar.version = b0.x;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(w5dVar, new mse(this, b0, (byte) 1));
    }

    public void addExtraLocalSink(VideoSink videoSink) {
        ProxyVideoSink proxyVideoSink = this.localSink[0];
        if (proxyVideoSink != null) {
            proxyVideoSink.addExtra(videoSink);
        }
    }

    public boolean addExtraRemoteSink(TLRPC.GroupCallParticipant groupCallParticipant, boolean z, VideoSink videoSink) {
        String str = z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint;
        if (str == null || (this.tgVoip[0] == null && !isRtmpStreamCall())) {
            return false;
        }
        ProxyVideoSink proxyVideoSink = this.remoteSinks.get(str);
        if (proxyVideoSink == null) {
            proxyVideoSink = addRemoteSink(groupCallParticipant, z, null, null);
        }
        if (proxyVideoSink == null) {
            return false;
        }
        proxyVideoSink.addExtra(videoSink);
        return true;
    }

    public ProxyVideoSink addRemoteSink(TLRPC.GroupCallParticipant groupCallParticipant, boolean z, VideoSink videoSink, VideoSink videoSink2) {
        if (this.tgVoip[0] == null && !isRtmpStreamCall()) {
            return null;
        }
        String str = z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint;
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
        proxyVideoSink2.nativeInstance = addIncomingVideoOutput(str, z ? groupCallParticipant.presentation : groupCallParticipant.video, proxyVideoSink2, dm3.n(groupCallParticipant.peer));
        return proxyVideoSink2;
    }

    public void callFailedFromConnectionService() {
        if (this.isOutgoing) {
            callFailed(Instance.ERROR_CONNECTION_SERVICE);
        } else {
            hangUp();
        }
    }

    public void checkVideoFrame(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        String str = z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint;
        if (str != null) {
            if (z) {
                if (groupCallParticipant.hasPresentationFrame != 0) {
                    return;
                }
            } else if (groupCallParticipant.hasCameraFrame != 0) {
                return;
            }
            if (this.proxyVideoSinkLruCache.get(str) != null || (this.remoteSinks.get(str) != null && this.waitingFrameParticipant.get(str) == null)) {
                if (z) {
                    groupCallParticipant.hasPresentationFrame = 2;
                    return;
                } else {
                    groupCallParticipant.hasCameraFrame = 2;
                    return;
                }
            }
            if (this.waitingFrameParticipant.containsKey(str)) {
                this.waitingFrameParticipant.put(str, groupCallParticipant);
                if (z) {
                    groupCallParticipant.hasPresentationFrame = 1;
                    return;
                } else {
                    groupCallParticipant.hasCameraFrame = 1;
                    return;
                }
            }
            if (z) {
                groupCallParticipant.hasPresentationFrame = 1;
            } else {
                groupCallParticipant.hasCameraFrame = 1;
            }
            this.waitingFrameParticipant.put(str, groupCallParticipant);
            addRemoteSink(groupCallParticipant, z, new 5(str, z), null);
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
        TLRPC.User user = this.user;
        this.convertingFromCallWithUserId = user != null ? user.id : 0L;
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
        an.h3(new wre(this, (byte) 16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    public void createCaptureDevice(boolean z) {
        ?? r2;
        sqe sqeVar;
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
                e38.f(k5.a(this.currentAccount).a).k(e38.A2, new Object[0]);
                return;
            }
            return;
        }
        requestVideoCall(true);
        setVideoState(true, 2);
        yqe yqeVar = yqe.p1;
        if (yqeVar == null || (sqeVar = yqeVar.r0) == null) {
            return;
        }
        sqeVar.a(true, true);
    }

    public void declineIncomingCall(int i, Runnable runnable) {
        if (this.groupCall != null) {
            stopScreenCapture();
        }
        stopRinging();
        this.callDiscardReason = i;
        int i2 = this.currentState;
        if (i2 == 14) {
            Runnable runnable2 = this.delayedStartOutgoingCall;
            if (runnable2 != null) {
                an.r(runnable2);
                callEnded();
                return;
            } else {
                dispatchStateChanged(10);
                this.endCallAfterRequest = true;
                an.i3(new wre(this, (byte) 25), 5000L);
                return;
            }
        }
        if (i2 == 10 || i2 == 11) {
            return;
        }
        dispatchStateChanged(10);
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
        vfd vfdVar = new vfd();
        o4c o4cVar = new o4c();
        vfdVar.peer = o4cVar;
        TL_phone.PhoneCall phoneCall = this.privateCall;
        o4cVar.access_hash = phoneCall.access_hash;
        o4cVar.id = phoneCall.id;
        vfdVar.duration = (int) (getCallDuration() / 1000);
        NativeInstance nativeInstance = this.tgVoip[0];
        vfdVar.connection_id = nativeInstance != null ? nativeInstance.getPreferredRelayId() : 0L;
        byte b = 3;
        if (i == 2) {
            vfdVar.reason = new TLRPC.TL_phoneCallDiscardReasonDisconnect();
        } else if (i == 3) {
            vfdVar.reason = new TLRPC.TL_phoneCallDiscardReasonMissed();
        } else if (i == 4) {
            vfdVar.reason = new TLRPC.TL_phoneCallDiscardReasonBusy();
        } else if (i != 5) {
            vfdVar.reason = new TLRPC.TL_phoneCallDiscardReasonHangup();
        } else {
            TLRPC.TL_phoneCallDiscardReasonMigrateConferenceCall tL_phoneCallDiscardReasonMigrateConferenceCall = new TLRPC.TL_phoneCallDiscardReasonMigrateConferenceCall();
            vfdVar.reason = tL_phoneCallDiscardReasonMigrateConferenceCall;
            tL_phoneCallDiscardReasonMigrateConferenceCall.slug = "";
        }
        mk4.d("discardCall " + vfdVar.reason);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(vfdVar, new ese(this, b), 65536);
        this.onDestroyRunnable = runnable;
        callEnded();
    }

    @Override // a38
    public void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == e38.J2) {
            callEnded();
        }
    }

    public void editCallMember(TLObject tLObject, Boolean bool, Boolean bool2, Integer num, Boolean bool3, Runnable runnable) {
        TLRPC.InputPeer inputPeer;
        if (tLObject == null || this.groupCall == null) {
            return;
        }
        xfd xfdVar = new xfd();
        wg2 wg2Var = this.groupCall;
        xfdVar.call = wg2Var.h(wg2Var.a);
        if (tLObject instanceof TLRPC.User) {
            TLRPC.User user = (TLRPC.User) tLObject;
            if (!zfe.D(user) || (inputPeer = this.groupCallPeer) == null) {
                xfdVar.participant = kq7.r1(user);
                if (a41.a) {
                    StringBuilder sb = new StringBuilder("edit group call part id = ");
                    sb.append(xfdVar.participant.user_id);
                    sb.append(" access_hash = ");
                    g19.r(xfdVar.participant.user_id, sb);
                }
            } else {
                xfdVar.participant = inputPeer;
            }
        } else if (tLObject instanceof TLRPC.Chat) {
            xfdVar.participant = kq7.p1((TLRPC.Chat) tLObject);
            if (a41.a) {
                StringBuilder sb2 = new StringBuilder("edit group call part id = ");
                TLRPC.InputPeer inputPeer2 = xfdVar.participant;
                long j = inputPeer2.chat_id;
                if (j == 0) {
                    j = inputPeer2.channel_id;
                }
                sb2.append(j);
                sb2.append(" access_hash = ");
                g19.r(xfdVar.participant.access_hash, sb2);
            }
        }
        if (bool != null) {
            xfdVar.muted = bool.booleanValue();
            xfdVar.flags |= 1;
        }
        if (num != null) {
            xfdVar.volume = num.intValue();
            xfdVar.flags |= 2;
        }
        if (bool3 != null) {
            xfdVar.raise_hand = bool3.booleanValue();
            xfdVar.flags |= 4;
        }
        if (bool2 != null) {
            xfdVar.video_stopped = bool2.booleanValue();
            xfdVar.flags |= 8;
        }
        if (a41.a) {
            w50.q(xfdVar.flags, new StringBuilder("edit group call flags = "));
        }
        int i = this.currentAccount;
        ConnectionsManager.getInstance(k5.a(i).a).sendRequest(xfdVar, new wo7((Object) this, i, (Object) runnable, (byte) 15));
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
        TL_phone.PhoneCall phoneCall = this.privateCall;
        if (phoneCall != null) {
            return phoneCall.id;
        }
        return 0L;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public int getCallState() {
        return this.currentState;
    }

    public long getCallerId() {
        TLRPC.User user = this.user;
        if (user != null) {
            return user.id;
        }
        TLRPC.Chat chat = this.chat;
        if (chat != null) {
            return -chat.id;
        }
        return 0L;
    }

    public TLRPC.Chat getChat() {
        return this.chat;
    }

    public CallConnection getConnectionAndStartCall() {
        if (this.systemCallConnection == null) {
            if (a41.a) {
                mk4.b("creating call connection");
            }
            CallConnection callConnection = new CallConnection();
            this.systemCallConnection = callConnection;
            callConnection.setInitializing();
            if (this.isOutgoing) {
                wre wreVar = new wre(this, (byte) 4);
                this.delayedStartOutgoingCall = wreVar;
                an.i3(wreVar, 2000L);
            }
            this.systemCallConnection.setAddress(Uri.fromParts("tel", "+99084" + this.user.id, null), 1);
            CallConnection callConnection2 = this.systemCallConnection;
            TLRPC.User user = this.user;
            callConnection2.setCallerDisplayName(b03.m(0, user.first_name, user.last_name), 1);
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
    public TLRPC.GroupCall getGroupCall() {
        wg2 wg2Var = this.groupCall;
        if (wg2Var != null) {
            return wg2Var.b;
        }
        return null;
    }

    public CountDownLatch getGroupCallBottomSheetLatch() {
        return this.groupCallBottomSheetLatch;
    }

    public long getGroupCallID() {
        TLRPC.GroupCall groupCall;
        wg2 wg2Var = this.groupCall;
        if (wg2Var == null || (groupCall = wg2Var.b) == null) {
            return 0L;
        }
        return groupCall.id;
    }

    public TLRPC.InputPeer getGroupCallPeer() {
        return this.groupCallPeer;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public ArrayList<TLRPC.GroupCallParticipant> getGroupParticipants() {
        wg2 wg2Var = this.groupCall;
        if (wg2Var != null) {
            return wg2Var.e;
        }
        return null;
    }

    public String getLastError() {
        return this.lastError;
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public TL_phone.PhoneCall getPrivateCall() {
        return this.privateCall;
    }

    public int getRemoteAudioState() {
        return this.remoteAudioState;
    }

    public int getRemoteVideoState() {
        return this.remoteVideoState;
    }

    public long getSelfId() {
        TLRPC.InputPeer inputPeer = this.groupCallPeer;
        return inputPeer == null ? mfe.h(this.currentAccount).n : inputPeer instanceof TLRPC.TL_inputPeerUser ? inputPeer.user_id : inputPeer instanceof TLRPC.TL_inputPeerChannel ? -inputPeer.channel_id : -inputPeer.chat_id;
    }

    public String getTitle() {
        TLRPC.User user = this.user;
        if (user != null) {
            return b03.m(0, user.first_name, user.last_name);
        }
        TLRPC.Chat chat = this.chat;
        return chat != null ? chat.title : "";
    }

    @Override // org.telegram.messenger.voip.VoIPServiceState
    public TLRPC.User getUser() {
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
        TLRPC.ChatFull P0;
        int i2 = this.currentState;
        declineIncomingCall((i2 == 16 || (i2 == 13 && this.isOutgoing)) ? 3 : 1, runnable);
        if (this.groupCall == null || i == 2) {
            return;
        }
        if (i != 1) {
            lgd lgdVar = new lgd();
            wg2 wg2Var = this.groupCall;
            lgdVar.call = wg2Var.h(wg2Var.a);
            lgdVar.source = this.mySource[0];
            ConnectionsManager.getInstance(this.currentAccount).sendRequest(lgdVar, new ese(this, (byte) 8));
            return;
        }
        if (this.chat != null && (P0 = kq7.w1(this.currentAccount).P0(this.chat.id)) != null) {
            P0.flags &= -2097153;
            P0.call = null;
            e38.f(this.currentAccount).k(e38.x2, Long.valueOf(this.chat.id), Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
        }
        wfd wfdVar = new wfd();
        wg2 wg2Var2 = this.groupCall;
        wfdVar.call = wg2Var2.h(wg2Var2.a);
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(wfdVar, new ese(this, (byte) 7));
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
                    if (a41.a) {
                        mk4.e("Error while checking earpiece! ", th);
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
        TL_phone.PhoneCall phoneCall = this.privateCall;
        if (phoneCall != null) {
            return phoneCall.video;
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

    public boolean isFullscreen(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        if (this.currentBackgroundSink[z ? 1 : 0] != null) {
            return TextUtils.equals(this.currentBackgroundEndpointId[z ? 1 : 0], z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint);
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

    public void migrateToChat(TLRPC.Chat chat) {
        this.chat = chat;
    }

    public boolean mutedByAdmin() {
        wg2 wg2Var = this.groupCall;
        if (wg2Var == null) {
            return false;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(getSelfId());
        return (groupCallParticipant == null || groupCallParticipant.can_self_unmute || !groupCallParticipant.muted || yg2.w(14, this.chat)) ? false : true;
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

    /* JADX WARN: Removed duplicated region for block: B:74:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCallUpdated(TL_phone.PhoneCall phoneCall) {
        byte[] bArr;
        long g;
        if (this.user == null) {
            return;
        }
        TL_phone.PhoneCall phoneCall2 = this.privateCall;
        if (phoneCall2 == null) {
            this.pendingUpdates.add(phoneCall);
            return;
        }
        if (phoneCall == null) {
            return;
        }
        if (phoneCall.id != phoneCall2.id) {
            if (a41.a) {
                mk4.l("onCallUpdated called with wrong call id (got " + phoneCall.id + ", expected " + this.privateCall.id + ")");
                return;
            }
            return;
        }
        if (phoneCall.access_hash == 0) {
            phoneCall.access_hash = phoneCall2.access_hash;
        }
        if (a41.a) {
            mk4.b("Call updated: " + phoneCall);
        }
        long j = this.privateCall.key_fingerprint;
        this.privateCall = phoneCall;
        if (phoneCall instanceof TL_phone.TL_phoneCallDiscarded) {
            this.needSendDebugLog = phoneCall.need_debug;
            this.needRateCall = phoneCall.need_rating;
            if (a41.a) {
                mk4.b("call discarded, stopping service");
            }
            VoIPDebugToSend voIPDebugToSend = kq7.w1(this.currentAccount).k1;
            if (voIPDebugToSend != null) {
                voIPDebugToSend.done(phoneCall.id, phoneCall.need_debug);
            }
            TLRPC.PhoneCallDiscardReason phoneCallDiscardReason = phoneCall.reason;
            if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonMigrateConferenceCall)) {
                if (!(phoneCallDiscardReason instanceof TLRPC.TL_phoneCallDiscardReasonBusy)) {
                    callEnded();
                    return;
                }
                dispatchStateChanged(17);
                this.playingSound = true;
                Utilities.e.b(new wre(this, (byte) 11));
                an.i3(this.afterSoundRunnable, 1500L);
                endConnectionServiceCall(1500L);
                stopSelf();
                return;
            }
            TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
            this.joinConference = tL_inputGroupCallSlug;
            tL_inputGroupCallSlug.slug = ((TLRPC.TL_phoneCallDiscardReasonMigrateConferenceCall) phoneCallDiscardReason).slug;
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
        if (!(phoneCall instanceof TL_phone.TL_phoneCall) || this.authKey != null) {
            if ((phoneCall instanceof TL_phone.TL_phoneCallAccepted) && this.authKey == null) {
                processAcceptedCall();
                return;
            }
            if (this.currentState != 13 || phoneCall.receive_date == 0) {
                return;
            }
            dispatchStateChanged(16);
            if (a41.a) {
                mk4.b("!!!!!! CALL RECEIVED");
            }
            Runnable runnable = this.connectingSoundRunnable;
            if (runnable != null) {
                an.r(runnable);
                this.connectingSoundRunnable = null;
            }
            Utilities.e.b(new wre(this, (byte) 12));
            Runnable runnable2 = this.timeoutRunnable;
            if (runnable2 != null) {
                an.r(runnable2);
                this.timeoutRunnable = null;
            }
            wre wreVar = new wre(this, (byte) 14);
            this.timeoutRunnable = wreVar;
            an.i3(wreVar, kq7.w1(this.currentAccount).f3);
            return;
        }
        byte[] bArr2 = phoneCall.g_a_or_b;
        if (bArr2 == null) {
            if (a41.a) {
                mk4.l("stopping VoIP service, Ga == null");
            }
            callFailed();
            return;
        }
        if (!Arrays.equals(this.g_a_hash, Utilities.o(bArr2.length, bArr2))) {
            if (a41.a) {
                mk4.l("stopping VoIP service, Ga hash doesn't match");
            }
            callFailed();
            return;
        }
        this.g_a = phoneCall.g_a_or_b;
        BigInteger bigInteger = new BigInteger(1, phoneCall.g_a_or_b);
        at7 b0 = at7.b0(this.currentAccount);
        b0.J();
        BigInteger bigInteger2 = new BigInteger(1, b0.y);
        if (!Utilities.w(bigInteger, bigInteger2)) {
            if (a41.a) {
                mk4.l("stopping VoIP service, bad Ga and Gb (accepting)");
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
            if (g != phoneCall.key_fingerprint) {
                initiateActualEncryptedCall();
                return;
            }
            if (a41.a) {
                mk4.l("key fingerprints don't match");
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
        if (g != phoneCall.key_fingerprint) {
        }
    }

    public void onCameraFirstFrameAvailable() {
        for (int i = 0; i < this.stateListeners.size(); i++) {
            this.stateListeners.get(i).onCameraFirstFrameAvailable();
        }
    }

    public void onConnectionStateChanged(int i, boolean z) {
        an.h3(new xre(this, i, (byte) 2));
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        if (a41.a) {
            mk4.b("=============== VoIPService STARTING ===============");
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
                    mk4.g(th, true);
                    this.audioDeviceCallback = null;
                }
            }
            AudioDeviceCallback audioDeviceCallback = this.audioDeviceCallback;
            if (audioDeviceCallback != null) {
                audioManager.registerAudioDeviceCallback(audioDeviceCallback, new Handler(Looper.getMainLooper()));
            }
            if (Build.VERSION.SDK_INT >= 31 && this.communicationDeviceListener == null) {
                AudioManager.OnCommunicationDeviceChangedListener onCommunicationDeviceChangedListener = new AudioManager.OnCommunicationDeviceChangedListener() { // from class: nse
                    @Override // android.media.AudioManager.OnCommunicationDeviceChangedListener
                    public final void onCommunicationDeviceChanged(AudioDeviceInfo audioDeviceInfo) {
                        VoIPService.this.lambda$onCreate$105(audioDeviceInfo);
                    }
                };
                this.communicationDeviceListener = onCommunicationDeviceChangedListener;
                audioManager.addOnCommunicationDeviceChangedListener(new oc(b), onCommunicationDeviceChangedListener);
            }
            audioManager.registerMediaButtonEventReceiver(new ComponentName(this, (Class<?>) VoIPMediaButtonReceiver.class));
            checkUpdateBluetoothHeadset();
        } catch (Exception e) {
            if (a41.a) {
                mk4.e("error initializing voip controller", e);
            }
            callFailed();
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            if (callIShouldHavePutIntoIntent == null) {
                c58.c();
                kl4.t();
                Notification.Builder showWhen = new Notification.Builder(this, c58.n0).setContentTitle(qo6.M0(2131742935, null)).setShowWhen(false);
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
            c58.c();
            kl4.t();
            Notification.Builder showWhen2 = new Notification.Builder(this, c58.n0).setContentTitle(qo6.M0(2131742710, null)).setShowWhen(false);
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
        if (a41.a) {
            mk4.b("=============== VoIPService STOPPING ===============");
        }
        byte b = 1;
        stopForeground(true);
        stopRinging();
        byte b2 = 0;
        if (this.currentAccount >= 0) {
            if (org.telegram.messenger.a.x || !org.telegram.messenger.a.w) {
                kq7.w1(this.currentAccount).f4 = false;
            }
            e38.f(this.currentAccount).n(this, e38.J2);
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
            an.r(runnable);
            this.switchingStreamTimeoutRunnable = null;
        }
        unregisterReceiver(this.receiver);
        Runnable runnable2 = this.timeoutRunnable;
        if (runnable2 != null) {
            an.r(runnable2);
            this.timeoutRunnable = null;
        }
        ConferenceCall conferenceCall = this.conference;
        if (conferenceCall != null) {
            conferenceCall.destroy();
        }
        super.onDestroy();
        sharedInstance = null;
        mk4.d("(5) set sharedInstance = null");
        Arrays.fill(this.mySource, 0);
        cancelGroupCheckShortPoll();
        an.h3(new wbb((byte) 17));
        detachSignalingTarget();
        if (this.tgVoip[0] != null) {
            ilb c = ilb.c(this.currentAccount);
            int statsNetworkType = getStatsNetworkType();
            int callDuration = ((int) (getCallDuration() / 1000)) % 5;
            int[] iArr = c.n;
            iArr[statsNetworkType] = iArr[statsNetworkType] + callDuration;
            c.m();
            onTgVoipPreStop();
            if (this.tgVoip[0].isGroup()) {
                NativeInstance nativeInstance = this.tgVoip[0];
                stopBroadcastListenerSession();
                jv3 jv3Var = Utilities.e;
                Objects.requireNonNull(nativeInstance);
                jv3Var.b(new q7a(nativeInstance, b));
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
            Utilities.e.b(new q7a(nativeInstance2, b));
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
                    jv3 jv3Var2 = Utilities.e;
                    pse pseVar = new pse(audioManager, b2);
                    setModeRunnable = pseVar;
                    jv3Var2.b(pseVar);
                }
                audioManager.abandonAudioFocus(this);
            }
            try {
                audioManager.unregisterMediaButtonEventReceiver(new ComponentName(this, (Class<?>) VoIPMediaButtonReceiver.class));
            } catch (Exception e) {
                mk4.g(e, true);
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
            Utilities.e.b(new wre(this, (byte) 28));
        }
        if (this.hasAudioFocus) {
            audioManager.abandonAudioFocus(this);
        }
        if (USE_CONNECTION_SERVICE) {
            if (!this.didDeleteConnectionServiceContact) {
                b03.r(this.currentAccount).h();
            }
            CallConnection callConnection = this.systemCallConnection;
            if (callConnection != null && !this.playingSound) {
                callConnection.destroy();
            }
        }
        lre.a = SystemClock.elapsedRealtime();
        setSinks(null, null);
        Runnable runnable3 = this.onDestroyRunnable;
        if (runnable3 != null) {
            runnable3.run();
        }
        int i2 = this.currentAccount;
        if (i2 >= 0) {
            ConnectionsManager.getInstance(i2).setAppPaused(true, false);
            if (yg2.T(this.chat)) {
                kq7.w1(this.currentAccount).q5(this.chat, this.classGuid, true, null);
            }
        }
    }

    public void onGroupCallParticipantsUpdate(kcc kccVar) {
        wg2 wg2Var = this.groupCall;
        if (wg2Var == null || wg2Var.b.id != kccVar.call.id) {
            return;
        }
        wg2Var.l.clear();
        this.groupCall.m.clear();
        if (this.conference != null) {
            this.groupCall.q(kccVar, false);
            this.conference.updateParticipants(this.groupCall.e, true);
            for (int i = 0; i < this.stateListeners.size(); i++) {
                this.stateListeners.get(i).onStateChanged(getCallState());
            }
            wg2 wg2Var2 = this.groupCall;
            wg2Var2.l.addAll(this.conference.getShadyLeftParticipants(wg2Var2.e));
            wg2 wg2Var3 = this.groupCall;
            wg2Var3.m.addAll(this.conference.getShadyJoiningParticipants(wg2Var3.e));
            e38.f(this.currentAccount).k(e38.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
        }
        long selfId = getSelfId();
        int size = kccVar.participants.size();
        for (int i2 = 0; i2 < size; i2++) {
            TLRPC.GroupCallParticipant groupCallParticipant = kccVar.participants.get(i2);
            if (groupCallParticipant.left) {
                int i3 = groupCallParticipant.source;
                if (i3 != 0 && i3 == this.mySource[0]) {
                    int i4 = 0;
                    for (int i5 = 0; i5 < size; i5++) {
                        TLRPC.GroupCallParticipant groupCallParticipant2 = kccVar.participants.get(i5);
                        if (groupCallParticipant2.self || groupCallParticipant2.source == this.mySource[0]) {
                            i4++;
                        }
                    }
                    if (i4 > 1) {
                        hangUp(2);
                        return;
                    }
                }
            } else if (vh7.F1(groupCallParticipant.peer) != selfId) {
                continue;
            } else {
                int i6 = groupCallParticipant.source;
                int i7 = this.mySource[0];
                if (i6 != i7 && i7 != 0 && i6 != 0) {
                    if (a41.a) {
                        StringBuilder sb = new StringBuilder("source mismatch my = ");
                        sb.append(this.mySource[0]);
                        sb.append(" psrc = ");
                        w50.q(groupCallParticipant.source, sb);
                    }
                    hangUp(2);
                    return;
                }
                if (yg2.T(this.chat) && this.currentGroupModeStreaming && groupCallParticipant.can_self_unmute) {
                    this.switchingStream = true;
                    createGroupInstance(0, false, true);
                }
                if (groupCallParticipant.muted) {
                    setMicMute(true, false, false);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006f A[Catch: Exception -> 0x00c3, TRY_ENTER, TryCatch #1 {Exception -> 0x00c3, blocks: (B:41:0x006f, B:43:0x0075, B:47:0x007e, B:49:0x0083, B:51:0x008c, B:52:0x00bf, B:55:0x0095, B:57:0x0099, B:59:0x009d, B:62:0x00b2, B:63:0x00ba), top: B:39:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onGroupCallUpdated(TLRPC.GroupCall groupCall) {
        boolean optBoolean;
        NativeInstance nativeInstance;
        z21 z21Var;
        wg2 wg2Var = this.groupCall;
        if (wg2Var != null) {
            TLRPC.GroupCall groupCall2 = wg2Var.b;
            if (groupCall2.id == groupCall.id) {
                if (groupCall2 instanceof TLRPC.TL_groupCallDiscarded) {
                    hangUp(2);
                    return;
                }
                byte b = 0;
                try {
                    if (this.myParams != null) {
                        try {
                            optBoolean = new JSONObject(this.myParams.data).optBoolean("stream");
                        } catch (Exception e) {
                            mk4.g(e, true);
                        }
                        if (this.conference != null) {
                            this.groupCall.p(groupCall);
                        }
                        if ((this.currentState == 1 && optBoolean == this.currentGroupModeStreaming) || this.myParams == null) {
                            return;
                        }
                        boolean z = this.tgVoip[0] != null && isRtmpStreamCall();
                        nativeInstance = this.tgVoip[0];
                        if (nativeInstance != null && !z) {
                            this.lastGroupCallUpdate = groupCall;
                            return;
                        }
                        if (this.playedConnectedSound && optBoolean != this.currentGroupModeStreaming) {
                            this.switchingStream = true;
                        }
                        this.currentGroupModeStreaming = optBoolean;
                        if (!optBoolean) {
                            TLRPC.GroupCall groupCall3 = this.groupCall.b;
                            boolean z2 = groupCall3 != null && groupCall3.rtmp_stream;
                            if (nativeInstance != null) {
                                nativeInstance.prepareForStream(z2);
                            }
                            if (z2) {
                                startRtmpStreamPlayer();
                                if (this.tgVoip[0] == null) {
                                    an.h3(new sse(this, b));
                                }
                            } else if (this.broadcastListenerRejoining && (z21Var = this.broadcastListenerSession) != null) {
                                this.broadcastListenerRejoining = false;
                                Handler handler = z21Var.b;
                                q21 q21Var = z21Var.d;
                                Objects.requireNonNull(q21Var);
                                handler.post(new z11(q21Var, (byte) 7));
                            }
                        } else if (nativeInstance != null) {
                            nativeInstance.setJoinResponsePayload(this.myParams.data);
                        } else {
                            mk4.d("engine-free stream answered with rtc");
                        }
                        dispatchStateChanged(2);
                        return;
                    }
                    if (!optBoolean) {
                    }
                    dispatchStateChanged(2);
                    return;
                } catch (Exception e2) {
                    mk4.g(e2, true);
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
        this.lastGroupCallUpdate = groupCall;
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
        e38.e().k(e38.P5, Boolean.valueOf(z));
    }

    public void onSignalBarCountChanged(int i) {
        an.h3(new xre(this, i, (byte) 1));
    }

    public void onSignalingData(sdc sdcVar) {
        synchronized (this.signalingLock) {
            NativeInstance nativeInstance = this.signalingTarget;
            if (nativeInstance != null) {
                if (this.signalingTargetCallId == sdcVar.phone_call_id) {
                    nativeInstance.onSignalingDataReceive(sdcVar.data);
                }
            } else {
                if (this.pendingSignalingData.size() < 256) {
                    this.pendingSignalingData.add(sdcVar);
                }
            }
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (sharedInstance != null) {
            if (a41.a) {
                mk4.d("Tried to start the VoIP service when it's already started");
            }
            return 2;
        }
        int intExtra = intent.getIntExtra("account", -1);
        this.currentAccount = intExtra;
        if (intExtra == -1) {
            dld.b("No account specified when starting VoIP service");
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
            this.joinConference = TLRPC.InputGroupCall.TLdeserialize(serializedData, serializedData.readInt32(true), true);
        }
        if (intent.hasExtra("mute_on_start")) {
            this.muteOnStart = Boolean.valueOf(intent.getBooleanExtra("mute_on_start", false));
        }
        byte[] byteArrayExtra2 = intent.getByteArrayExtra("joinConferenceCall");
        if (byteArrayExtra2 != null) {
            SerializedData serializedData2 = new SerializedData(byteArrayExtra2);
            this.joinConferenceCall = TLRPC.GroupCall.TLdeserialize(serializedData2, serializedData2.readInt32(true), true);
        }
        this.inviteUsers = intent.getLongArrayExtra("inviteUsers");
        this.hasFewPeers = intent.getBooleanExtra("hasFewPeers", false);
        this.isRtmpStream = intent.getBooleanExtra("isRtmpStream", false);
        this.joinHash = intent.getStringExtra("hash");
        long longExtra3 = intent.getLongExtra("peerChannelId", 0L);
        long longExtra4 = intent.getLongExtra("peerChatId", 0L);
        long longExtra5 = intent.getLongExtra("peerUserId", 0L);
        if (longExtra4 != 0) {
            TLRPC.TL_inputPeerChat tL_inputPeerChat = new TLRPC.TL_inputPeerChat();
            this.groupCallPeer = tL_inputPeerChat;
            tL_inputPeerChat.chat_id = longExtra4;
            tL_inputPeerChat.access_hash = intent.getLongExtra("peerAccessHash", 0L);
        } else if (longExtra3 != 0) {
            TLRPC.TL_inputPeerChannel tL_inputPeerChannel = new TLRPC.TL_inputPeerChannel();
            this.groupCallPeer = tL_inputPeerChannel;
            tL_inputPeerChannel.channel_id = longExtra3;
            tL_inputPeerChannel.access_hash = intent.getLongExtra("peerAccessHash", 0L);
        } else if (longExtra5 != 0) {
            TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
            this.groupCallPeer = tL_inputPeerUser;
            tL_inputPeerUser.user_id = longExtra5;
            tL_inputPeerUser.access_hash = intent.getLongExtra("peerAccessHash", 0L);
        }
        this.scheduleDate = intent.getIntExtra("scheduleDate", 0);
        this.isOutgoing = intent.getBooleanExtra("is_outgoing", false);
        this.videoCall = intent.getBooleanExtra("video_call", false);
        this.isVideoAvailable = intent.getBooleanExtra("can_video_call", false);
        this.notificationsDisabled = intent.getBooleanExtra("notifications_disabled", false);
        this.instantAccept = intent.getBooleanExtra("accept", false);
        boolean booleanExtra = intent.getBooleanExtra("openFragment", false);
        if (longExtra != 0) {
            this.user = kq7.w1(this.currentAccount).b2(Long.valueOf(longExtra));
        }
        if (longExtra2 != 0) {
            TLRPC.Chat O0 = kq7.w1(this.currentAccount).O0(Long.valueOf(longExtra2));
            this.chat = O0;
            if (yg2.T(O0)) {
                kq7.w1(this.currentAccount).q5(this.chat, this.classGuid, false, null);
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
                    mk4.g(e, true);
                }
            }
        }
        this.isHeadsetPlugged = ((AudioManager) getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).isWiredHeadsetOn();
        if (this.chat != null && !this.createGroupCall && kq7.w1(this.currentAccount).i1(this.chat.id, false, null) == null) {
            mk4.l("VoIPService: trying to open group call without call " + this.chat.id);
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
            if (a41.a) {
                mk4.l("VoIPService: user == null AND chat == null");
            }
            stopSelf();
            return 2;
        }
        sharedInstance = this;
        mk4.d("(4) set sharedInstance = this");
        synchronized (sync) {
            if (setModeRunnable != null) {
                Utilities.e.a(setModeRunnable);
                setModeRunnable = null;
            }
        }
        VoIPGroupNotification.hide(this);
        if (this.joinConference != null) {
            if (!kq7.g1().getBoolean("callmiconstart", true)) {
                this.micMute = true;
            } else if (!o3h.d("android.permission.RECORD_AUDIO")) {
                this.micMute = true;
                o3h.e(new String[]{"android.permission.RECORD_AUDIO"}, new z92(new rx9(this, (byte) 29), (byte) 3));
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
                    b03 r = b03.r(this.currentAccount);
                    TLRPC.User user = this.user;
                    r.g(user.id, user.first_name, user.last_name);
                    telecomManager.placeCall(Uri.fromParts("tel", "+99084" + this.user.id, null), bundle);
                } else {
                    wre wreVar = new wre(this, (byte) 22);
                    this.delayedStartOutgoingCall = wreVar;
                    an.i3(wreVar, 2000L);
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
            e38.e().k(e38.F2, new Object[0]);
            TL_phone.PhoneCall phoneCall = callIShouldHavePutIntoIntent;
            this.privateCall = phoneCall;
            boolean z = phoneCall != null && phoneCall.video;
            this.videoCall = z;
            if (z) {
                this.isVideoAvailable = true;
                if (!this.isBtHeadsetConnected && !this.isHeadsetPlugged) {
                    setAudioOutput(0);
                }
            }
            callIShouldHavePutIntoIntent = null;
            mk4.d("(3) set VoIPService.callIShouldHavePutIntoIntent = null");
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
                Activity X = an.X(this);
                if (X == null) {
                    X = LaunchActivity.N1;
                }
                if (X == null) {
                    X = an.X(org.telegram.messenger.a.b);
                }
                if (X != null) {
                    yqe.n(X, this.currentAccount);
                }
            }
        }
        initializeAccountRelatedThings();
        an.h3(new wre(this, (byte) 23));
        return 2;
    }

    public void playAllowTalkSound() {
        Utilities.e.b(new wre(this, (byte) 3));
    }

    public void playConnectedSound() {
        Utilities.e.b(new sse(this, (byte) 4));
        this.playedConnectedSound = true;
    }

    public void playStartRecordSound() {
        Utilities.e.b(new wre(this, (byte) 2));
    }

    public void processMessageUpdate(vh7 vh7Var) {
        TLRPC.Message message;
        vg2 vg2Var;
        if (vh7Var == null || (message = vh7Var.k) == null || !(message.action instanceof TLRPC.TL_messageActionConferenceCall)) {
            return;
        }
        long E0 = vh7.E0(message);
        int i1 = vh7Var.i1();
        TLRPC.TL_messageActionConferenceCall tL_messageActionConferenceCall = (TLRPC.TL_messageActionConferenceCall) vh7Var.k.action;
        wg2 wg2Var = this.groupCall;
        if (wg2Var == null || (vg2Var = (vg2) wg2Var.k.get(Long.valueOf(E0))) == null || vg2Var.a != i1) {
            return;
        }
        boolean z = (tL_messageActionConferenceCall.missed || tL_messageActionConferenceCall.active) ? false : true;
        if (vg2Var.a() != z) {
            vg2Var.b = z;
            this.groupCall.k.put(Long.valueOf(E0), vg2Var);
            e38.f(this.currentAccount).k(e38.x2, 0L, Long.valueOf(this.groupCall.b.id), Boolean.FALSE);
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

    public void removeExtraRemoteSink(TLRPC.GroupCallParticipant groupCallParticipant, boolean z, VideoSink videoSink) {
        String str = z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint;
        ProxyVideoSink proxyVideoSink = this.remoteSinks.get(str);
        if (proxyVideoSink != null) {
            proxyVideoSink.removeExtra(videoSink);
            if (proxyVideoSink.isUnused()) {
                this.remoteSinks.remove(str);
                removeIncomingVideoOutput(proxyVideoSink);
            }
        }
    }

    public void removeRemoteSink(TLRPC.GroupCallParticipant groupCallParticipant, boolean z) {
        String str = z ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint;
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

    public void requestFullScreen(TLRPC.GroupCallParticipant groupCallParticipant, boolean z, boolean z2) {
        String str = z2 ? groupCallParticipant.presentationEndpoint : groupCallParticipant.videoEndpoint;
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
        TL_phone.PhoneCall phoneCall = this.privateCall;
        long j = phoneCall.id;
        long j2 = phoneCall.access_hash;
        int i2 = this.currentAccount;
        int i3 = mfe.w0;
        xgd xgdVar = new xgd();
        xgdVar.rating = i;
        xgdVar.comment = "";
        o4c o4cVar = new o4c();
        xgdVar.peer = o4cVar;
        o4cVar.access_hash = j2;
        o4cVar.id = j;
        xgdVar.user_initiative = false;
        ConnectionsManager.getInstance(i2).sendRequest(xgdVar, new vy0(i3, (byte) 8));
    }

    public void setAudioOutput(int i) {
        CallConnection callConnection;
        if (a41.a) {
            mk4.b("setAudioOutput " + i);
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
                            mk4.g(th, true);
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

    public void setGroupCallPeer(TLRPC.InputPeer inputPeer) {
        wg2 wg2Var = this.groupCall;
        if (wg2Var != null) {
            this.groupCallPeer = inputPeer;
            wg2Var.y(inputPeer);
            TLRPC.ChatFull P0 = kq7.w1(this.currentAccount).P0(this.groupCall.c);
            if (P0 != null) {
                TLRPC.Peer peer = this.groupCall.J;
                P0.groupcall_default_join_as = peer;
                if (peer != null) {
                    boolean z = P0 instanceof TLRPC.TL_chatFull;
                    int i = P0.flags;
                    if (z) {
                        P0.flags = i | 32768;
                    } else {
                        P0.flags = i | 67108864;
                    }
                } else {
                    boolean z2 = P0 instanceof TLRPC.TL_chatFull;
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
        TLRPC.GroupCallParticipant groupCallParticipant;
        if (this.micMute == z || this.micSwitching) {
            return;
        }
        this.micMute = z;
        wg2 wg2Var = this.groupCall;
        if (wg2Var != null) {
            if (!z3 && (groupCallParticipant = (TLRPC.GroupCallParticipant) wg2Var.d.f(getSelfId())) != null && groupCallParticipant.muted && !groupCallParticipant.can_self_unmute) {
                z3 = true;
            }
            if (z3) {
                voIPService = this;
                voIPService.editCallMember(mfe.h(this.currentAccount).f(), Boolean.valueOf(z), null, null, null, null);
                jv3 jv3Var = Utilities.e;
                wre wreVar = new wre(voIPService, (byte) 13);
                voIPService.updateNotificationRunnable = wreVar;
                jv3Var.b(wreVar);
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

    public void setParticipantVolume(TLRPC.GroupCallParticipant groupCallParticipant, int i) {
        int i2;
        NativeInstance nativeInstance = this.tgVoip[0];
        if (nativeInstance == null) {
            l9a l9aVar = this.rtmpStreamPlayer;
            if (l9aVar != null) {
                l9aVar.b.post(new gv(l9aVar, i / 10000.0f, (byte) 6));
                return;
            }
            return;
        }
        double d = i / 10000.0d;
        nativeInstance.setVolume(groupCallParticipant.source, d);
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = groupCallParticipant.presentation;
        if (tL_groupCallParticipantVideo == null || (i2 = tL_groupCallParticipantVideo.audio_source) == 0) {
            return;
        }
        this.tgVoip[0].setVolume(i2, d);
    }

    public void setParticipantsVolume() {
        if (this.tgVoip[0] != null) {
            int m = this.groupCall.d.m();
            for (int i = 0; i < m; i++) {
                TLRPC.GroupCallParticipant groupCallParticipant = (TLRPC.GroupCallParticipant) this.groupCall.d.n(i);
                if (!groupCallParticipant.self && groupCallParticipant.source != 0 && (groupCallParticipant.can_self_unmute || !groupCallParticipant.muted)) {
                    if (groupCallParticipant.muted_by_you) {
                        setParticipantVolume(groupCallParticipant, 0);
                    } else {
                        setParticipantVolume(groupCallParticipant, yg2.H(groupCallParticipant));
                    }
                }
            }
        }
    }

    public void setRemoteSink(VideoSink videoSink, boolean z) {
        this.remoteSink[z ? 1 : 0].setTarget(videoSink);
    }

    public void setRtmpStreamVideoOutput(k9a k9aVar, Runnable runnable) {
        l9a rtmpStreamPlayer = getRtmpStreamPlayer();
        if (rtmpStreamPlayer == null) {
            if (runnable != null) {
                runnable.run();
            }
        } else {
            if (k9aVar == null) {
                k9aVar = this.rtmpStreamVideoSinks;
            }
            rtmpStreamPlayer.l(k9aVar, runnable);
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
                editCallMember(mfe.h(this.currentAccount).f(), null, Boolean.valueOf(this.videoState[0] != 2), null, null, null);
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
            editCallMember(mfe.h(this.currentAccount).f(), Boolean.valueOf(!z2), Boolean.valueOf(this.videoState[0] != 2), null, null, new wre(this, (byte) 20));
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
                mgd mgdVar = new mgd();
                wg2 wg2Var = this.groupCall;
                mgdVar.call = wg2Var.h(wg2Var.a);
                ConnectionsManager.getInstance(this.currentAccount).sendRequest(mgdVar, new ese(this, (byte) 6));
                NativeInstance nativeInstance = this.tgVoip[1];
                if (nativeInstance != null) {
                    Utilities.e.b(new q7a(nativeInstance, b));
                }
                this.mySource[1] = 0;
                this.tgVoip[1] = null;
                long j = this.captureDevice[1];
                if (j != 0) {
                    NativeInstance.destroyVideoCapturer(j);
                }
                this.captureDevice[1] = 0;
                this.videoState[1] = 0;
                e38.f(k5.a(this.currentAccount).a).k(e38.A2, new Object[0]);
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
        an.i3(new wre(this, (byte) 15), 500L);
    }

    public void toggleSpeakerphoneOrShowRouteSheet(Context context, boolean z, Integer num) {
        CallConnection callConnection;
        int i = 0;
        byte b = 1;
        if (isBluetoothHeadsetConnected() && hasEarpiece()) {
            d01 h = de9.h(1, null, context, false);
            h.R = qo6.M0(2131742709, null);
            h.S = true;
            h.a0 = num;
            byte b2 = 4;
            h.Z = num != null ? (byte) 4 : (byte) 0;
            String M0 = qo6.M0(2131742944, null);
            String M02 = qo6.M0(this.isHeadsetPlugged ? 2131742946 : 2131742947, null);
            String str = this.currentBluetoothDeviceName;
            if (str == null) {
                str = qo6.M0(2131742948, null);
            }
            CharSequence[] charSequenceArr = {M0, M02, str};
            int[] iArr = {R.drawable.msg_call_speaker, this.isHeadsetPlugged ? R.drawable.calls_menu_headset : R.drawable.msg_call_earpiece, R.drawable.msg_call_bluetooth};
            h50 h50Var = new h50(this, b2);
            h.O = charSequenceArr;
            h.P = iArr;
            h.N = h50Var;
            h.setOnShowListener(new d71(h, num, b));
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
                voipAudioManager.isBluetoothAndSpeakerOnAsync(new kse(this, b));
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
        wgd wgdVar = new wgd();
        o4c o4cVar = new o4c();
        wgdVar.peer = o4cVar;
        TL_phone.PhoneCall phoneCall = this.privateCall;
        o4cVar.access_hash = phoneCall.access_hash;
        o4cVar.id = phoneCall.id;
        wgdVar.data = bArr;
        ConnectionsManager.getInstance(this.currentAccount).sendRequest(wgdVar, null);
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
