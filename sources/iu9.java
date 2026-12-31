// default package

import android.content.Context;
import android.media.AudioManager;
import android.os.Handler;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.GroupCallEngine;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.messenger.voip.VoipAudioManager;
import org.telegram.tgnet.ConnectionsManager;
import org.webrtc.MediaStreamTrack;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class iu9 extends id6 implements AudioManager.OnAudioFocusChangeListener {
    public boolean R;
    public NativeInstance S;
    public final gu9 T;
    public boolean U;
    public long V;
    public boolean W;
    public final HashSet X;
    public qv9 Y;
    public rv9 Z;
    public boolean a0;
    public n11 b0;
    public volatile boolean c0;
    public String d0;
    public VideoSink e0;

    public iu9(Context context, int i, e0d e0dVar, long j, int i2, boolean z, c2c c2cVar, boolean z2, boolean z3) {
        super(context, i, e0dVar, j, i2, z, c2cVar, z2);
        this.R = false;
        this.X = new HashSet();
        this.U = z3;
        gu9 gu9Var = new gu9(this);
        this.T = gu9Var;
        if (z2) {
            this.V = NativeInstance.createVideoCapturer(gu9Var, z3 ? 1 : 0);
        }
        I();
    }

    public static NativeInstance.SsrcGroup[] J(yyb yybVar) {
        if (yybVar.source_groups.isEmpty()) {
            return null;
        }
        int size = yybVar.source_groups.size();
        NativeInstance.SsrcGroup[] ssrcGroupArr = new NativeInstance.SsrcGroup[size];
        for (int i = 0; i < size; i++) {
            ssrcGroupArr[i] = new NativeInstance.SsrcGroup();
            zyb zybVar = yybVar.source_groups.get(i);
            NativeInstance.SsrcGroup ssrcGroup = ssrcGroupArr[i];
            ssrcGroup.semantics = zybVar.semantics;
            ssrcGroup.ssrcs = new int[zybVar.sources.size()];
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    iArr[i2] = zybVar.sources.get(i2).intValue();
                    i2++;
                }
            }
        }
        return ssrcGroupArr;
    }

    @Override // id6
    public final void D(boolean z) {
        if (!this.n || this.R == z) {
            return;
        }
        this.R = z;
        NativeInstance nativeInstance = this.S;
        if (nativeInstance != null) {
            nativeInstance.setMuteMicrophone(z);
        }
    }

    @Override // id6
    public final void H() {
        if (this.n) {
            long j = this.V;
            boolean z = !this.U;
            this.U = z;
            NativeInstance.switchCameraCapturer(j, z);
        }
    }

    public final void I() {
        CallAudioDevice.setPlayoutUsage(1);
        AudioManager audioManager = (AudioManager) this.d.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND);
        if (this.h) {
            audioManager.setMode(0);
            audioManager.setBluetoothScoOn(false);
        } else if (this.n) {
            audioManager.setMode(3);
            this.W = audioManager.requestAudioFocus(this, 0, 2) == 1;
            VoipAudioManager voipAudioManager = VoipAudioManager.get();
            audioManager.setBluetoothScoOn(false);
            voipAudioManager.setSpeakerphoneOn(true);
        }
    }

    public final void K(NativeInstance.SsrcGroup[] ssrcGroupArr) {
        int i = 0;
        while (true) {
            if (i >= (ssrcGroupArr == null ? 0 : ssrcGroupArr.length)) {
                break;
            }
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    this.X.add(Integer.valueOf(iArr[i2]));
                    i2++;
                }
            }
            i++;
        }
        if (this.w) {
            return;
        }
        a();
    }

    public final void L(VideoSink videoSink) {
        if (this.e0 == videoSink) {
            return;
        }
        this.e0 = videoSink;
        this.T.setTarget(videoSink);
    }

    public final void M() {
        n11 n11Var = this.b0;
        if (n11Var != null) {
            n11Var.k();
            this.b0 = null;
        }
        this.c0 = false;
        if (this.S != null) {
            tq3 tq3Var = Utilities.e;
            NativeInstance nativeInstance = this.S;
            Objects.requireNonNull(nativeInstance);
            tq3Var.b(new cu9(nativeInstance, (byte) 0));
            this.X.clear();
            this.S = null;
        }
        qv9 qv9Var = this.Y;
        if (qv9Var != null) {
            rv9 rv9Var = this.Z;
            tof tofVar = rv9Var != null ? new tof(rv9Var, (byte) 11) : null;
            if (!qv9Var.b.post(new jv9(qv9Var, tofVar, (byte) 1)) && tofVar != null) {
                tofVar.run();
            }
            this.Y = null;
            this.Z = null;
        }
        this.a0 = false;
    }

    public final void N() {
        if (this.b0 == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = this.d0;
        if (str != null) {
            arrayList.add(new b11(str, 2));
        }
        n11 n11Var = this.b0;
        n11Var.getClass();
        n11Var.b.post(new e20(n11Var, new ArrayList(arrayList), (byte) 28));
    }

    @Override // id6
    public final void a() {
        qv9 qv9Var = this.Y;
        if (qv9Var != null) {
            qv9Var.b.post(new tu(qv9Var, this.K, (byte) 6));
        }
        if (this.S != null) {
            Iterator it = this.X.iterator();
            while (it.hasNext()) {
                this.S.setVolume(((Integer) it.next()).intValue(), this.K);
            }
        }
    }

    @Override // id6
    public final boolean b() {
        tyb tybVar;
        return (this.w || this.n || !this.r || id6.Q != null || (tybVar = this.s) == null || tybVar.rtmp_stream || !tybVar.creator) ? false : true;
    }

    @Override // id6
    public final boolean c() {
        return this.S != null;
    }

    @Override // id6
    public final void d() {
        L(null);
    }

    @Override // id6
    public final void f() {
        if (this.n) {
            return;
        }
        String[] strArr = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        l6i.b(strArr, strArr, new pk9(this, (byte) 2));
    }

    @Override // id6
    public final void n() {
        if (this.w) {
            return;
        }
        NativeInstance makeGroup = NativeInstance.makeGroup(pei.d("live_" + this.f.id), 0L, false, oia.E0, new fu9(this), new gp9((byte) 7), new fu9(this), false, CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.e), OpusDred.GroupSettings.NONE);
        this.S = makeGroup;
        makeGroup.setBroadcastStateCallback(new du9(this, makeGroup));
        this.S.setOnStateUpdatedListener(new hu9(this));
        this.S.resetGroupInstance(false, false);
    }

    @Override // id6
    public final boolean r() {
        return this.n && this.R;
    }

    @Override // id6
    public final void t() {
        if (this.n) {
            this.T.setTarget(null);
            NativeInstance.destroyVideoCapturer(this.V);
        }
        M();
        if (this.W) {
            ((AudioManager) this.d.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).abandonAudioFocus(this);
            this.W = false;
        }
        if (this.n) {
            VoipAudioManager.get().setSpeakerphoneOn(false);
        }
    }

    @Override // id6
    public final void u() {
        if (this.c0) {
            this.c0 = false;
            n11 n11Var = this.b0;
            if (n11Var != null) {
                Handler handler = n11Var.b;
                e11 e11Var = n11Var.d;
                Objects.requireNonNull(e11Var);
                handler.post(new n01(e11Var, (byte) 7));
            }
        }
    }

    @Override // id6
    public final void x() {
        M();
        n();
    }

    @Override // id6
    public final void y(nub nubVar, boolean z) {
        if (nubVar == null || nubVar.data.startsWith("{\"stream\":true")) {
            NativeInstance nativeInstance = this.S;
            if (nativeInstance != null) {
                nativeInstance.prepareForStream(z);
            }
        } else {
            NativeInstance nativeInstance2 = this.S;
            if (nativeInstance2 != null) {
                nativeInstance2.setJoinResponsePayload(nubVar.data);
            }
        }
        if (this.n) {
            this.S.setMuteMicrophone(this.R);
            this.S.activateVideoCapturer(this.V);
            this.S.setupOutgoingVideoCreated(this.V);
            return;
        }
        if (z) {
            pm.h3(new eu9(this, (byte) 0));
            return;
        }
        if (this.c0) {
            return;
        }
        xyb xybVar = this.y;
        if (xybVar == null) {
            wje wjeVar = new wje();
            wjeVar.call = this.f;
            wjeVar.limit = 10;
            ConnectionsManager.getInstance(this.e).sendRequest(wjeVar, new zg5(this, (byte) 28));
            return;
        }
        yyb yybVar = xybVar.video;
        if (yybVar == null) {
            pm.h3(new eu9(this, (byte) 1));
            return;
        }
        NativeInstance nativeInstance3 = this.S;
        String str = yybVar.endpoint;
        NativeInstance.SsrcGroup[] J = J(yybVar);
        K(J);
        nativeInstance3.addIncomingVideoOutput(2, str, J, this.T, nth.n(this.y.peer));
        pm.h3(new cj9(this, this.y.video.endpoint, (byte) 18));
    }

    @Override // id6
    public final void z(boolean z) {
        qv9 qv9Var = this.Y;
        if (qv9Var != null) {
            qv9Var.k(z);
        }
        n11 n11Var = this.b0;
        if (n11Var != null) {
            n11Var.b.post(new yhf(n11Var, z, (byte) 6));
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
    }
}
