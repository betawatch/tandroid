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
import org.telegram.tgnet.tl.TL_stories;
import org.webrtc.MediaStreamTrack;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ny9 extends sg6 implements AudioManager.OnAudioFocusChangeListener {
    public boolean R;
    public NativeInstance S;
    public final ly9 T;
    public boolean U;
    public long V;
    public boolean W;
    public final HashSet X;
    public wz9 Y;
    public xz9 Z;
    public boolean a0;
    public x11 b0;
    public volatile boolean c0;
    public String d0;
    public VideoSink e0;

    public ny9(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, h4c h4cVar, boolean z2, boolean z3) {
        super(context, i, storyItem, j, i2, z, h4cVar, z2);
        this.R = false;
        this.X = new HashSet();
        this.U = z3;
        ly9 ly9Var = new ly9(this);
        this.T = ly9Var;
        if (z2) {
            this.V = NativeInstance.createVideoCapturer(ly9Var, z3 ? 1 : 0);
        }
        I();
    }

    public static NativeInstance.SsrcGroup[] J(e1c e1cVar) {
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

    @Override // sg6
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

    @Override // sg6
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
        x11 x11Var = this.b0;
        if (x11Var != null) {
            x11Var.k();
            this.b0 = null;
        }
        this.c0 = false;
        if (this.S != null) {
            is3 is3Var = Utilities.e;
            NativeInstance nativeInstance = this.S;
            Objects.requireNonNull(nativeInstance);
            is3Var.b(new hy9(nativeInstance, (byte) 0));
            this.X.clear();
            this.S = null;
        }
        wz9 wz9Var = this.Y;
        if (wz9Var != null) {
            xz9 xz9Var = this.Z;
            ehf ehfVar = xz9Var != null ? new ehf(xz9Var, (byte) 6) : null;
            if (!wz9Var.b.post(new pz9(wz9Var, ehfVar, (byte) 1)) && ehfVar != null) {
                ehfVar.run();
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
            arrayList.add(new l11(str, 2));
        }
        x11 x11Var = this.b0;
        x11Var.getClass();
        x11Var.b.post(new j20(x11Var, new ArrayList(arrayList), (byte) 28));
    }

    @Override // sg6
    public final void a() {
        wz9 wz9Var = this.Y;
        if (wz9Var != null) {
            wz9Var.b.post(new su(wz9Var, this.K, (byte) 6));
        }
        if (this.S != null) {
            Iterator it = this.X.iterator();
            while (it.hasNext()) {
                this.S.setVolume(((Integer) it.next()).intValue(), this.K);
            }
        }
    }

    @Override // sg6
    public final boolean b() {
        a1c a1cVar;
        return (this.w || this.n || !this.r || sg6.Q != null || (a1cVar = this.s) == null || a1cVar.rtmp_stream || !a1cVar.creator) ? false : true;
    }

    @Override // sg6
    public final boolean c() {
        return this.S != null;
    }

    @Override // sg6
    public final void d() {
        L(null);
    }

    @Override // sg6
    public final void f() {
        if (this.n) {
            return;
        }
        String[] strArr = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        nuh.b(strArr, strArr, new mo9(this, (byte) 2));
    }

    @Override // sg6
    public final void n() {
        if (this.w) {
            return;
        }
        NativeInstance makeGroup = NativeInstance.makeGroup(yhf.d("live_" + this.f.id), 0L, false, fna.E0, new ky9(this), new dm9((byte) 8), new ky9(this), false, CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.e), OpusDred.GroupSettings.NONE);
        this.S = makeGroup;
        makeGroup.setBroadcastStateCallback(new iy9(this, makeGroup));
        this.S.setOnStateUpdatedListener(new my9(this));
        this.S.resetGroupInstance(false, false);
    }

    @Override // sg6
    public final boolean r() {
        return this.n && this.R;
    }

    @Override // sg6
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

    @Override // sg6
    public final void u() {
        if (this.c0) {
            this.c0 = false;
            x11 x11Var = this.b0;
            if (x11Var != null) {
                Handler handler = x11Var.b;
                o11 o11Var = x11Var.d;
                Objects.requireNonNull(o11Var);
                handler.post(new x01(o11Var, (byte) 7));
            }
        }
    }

    @Override // sg6
    public final void x() {
        M();
        n();
    }

    @Override // sg6
    public final void y(vxb vxbVar, boolean z) {
        if (vxbVar == null || vxbVar.data.startsWith("{\"stream\":true")) {
            NativeInstance nativeInstance = this.S;
            if (nativeInstance != null) {
                nativeInstance.prepareForStream(z);
            }
        } else {
            NativeInstance nativeInstance2 = this.S;
            if (nativeInstance2 != null) {
                nativeInstance2.setJoinResponsePayload(vxbVar.data);
            }
        }
        if (this.n) {
            this.S.setMuteMicrophone(this.R);
            this.S.activateVideoCapturer(this.V);
            this.S.setupOutgoingVideoCreated(this.V);
            return;
        }
        if (z) {
            nm.h3(new jy9(this, (byte) 0));
            return;
        }
        if (this.c0) {
            return;
        }
        d1c d1cVar = this.y;
        if (d1cVar == null) {
            y7e y7eVar = new y7e();
            y7eVar.call = this.f;
            y7eVar.limit = 10;
            ConnectionsManager.getInstance(this.e).sendRequest(y7eVar, new wj5(this, (byte) 28));
            return;
        }
        e1c e1cVar = d1cVar.video;
        if (e1cVar == null) {
            nm.h3(new jy9(this, (byte) 1));
            return;
        }
        NativeInstance nativeInstance3 = this.S;
        String str = e1cVar.endpoint;
        NativeInstance.SsrcGroup[] J = J(e1cVar);
        K(J);
        nativeInstance3.addIncomingVideoOutput(2, str, J, this.T, fj3.n(this.y.peer));
        nm.h3(new or9(this, this.y.video.endpoint, (byte) 13));
    }

    @Override // sg6
    public final void z(boolean z) {
        wz9 wz9Var = this.Y;
        if (wz9Var != null) {
            wz9Var.k(z);
        }
        x11 x11Var = this.b0;
        if (x11Var != null) {
            x11Var.b.post(new a6f(x11Var, z, (byte) 6));
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
    }
}
