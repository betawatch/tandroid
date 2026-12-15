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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.webrtc.MediaStreamTrack;
import org.webrtc.VideoSink;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ez9 extends sg6 implements AudioManager.OnAudioFocusChangeListener {
    public boolean O;
    public NativeInstance P;
    public final bz9 Q;
    public boolean R;
    public long S;
    public boolean T;
    public final HashSet U;
    public r0a V;
    public s0a W;
    public boolean X;
    public p11 Y;
    public volatile boolean Z;
    public String a0;
    public VideoSink b0;

    public ez9(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2, boolean z3) {
        super(context, i, storyItem, j, i2, z, inputGroupCall, z2);
        this.O = false;
        this.U = new HashSet();
        this.R = z3;
        bz9 bz9Var = new bz9(this);
        this.Q = bz9Var;
        if (z2) {
            this.S = NativeInstance.createVideoCapturer(bz9Var, z3 ? 1 : 0);
        }
        I();
    }

    public static NativeInstance.SsrcGroup[] J(TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo) {
        if (tL_groupCallParticipantVideo.source_groups.isEmpty()) {
            return null;
        }
        int size = tL_groupCallParticipantVideo.source_groups.size();
        NativeInstance.SsrcGroup[] ssrcGroupArr = new NativeInstance.SsrcGroup[size];
        for (int i = 0; i < size; i++) {
            ssrcGroupArr[i] = new NativeInstance.SsrcGroup();
            TLRPC.TL_groupCallParticipantVideoSourceGroup tL_groupCallParticipantVideoSourceGroup = tL_groupCallParticipantVideo.source_groups.get(i);
            NativeInstance.SsrcGroup ssrcGroup = ssrcGroupArr[i];
            ssrcGroup.semantics = tL_groupCallParticipantVideoSourceGroup.semantics;
            ssrcGroup.ssrcs = new int[tL_groupCallParticipantVideoSourceGroup.sources.size()];
            int i2 = 0;
            while (true) {
                int[] iArr = ssrcGroupArr[i].ssrcs;
                if (i2 < iArr.length) {
                    iArr[i2] = tL_groupCallParticipantVideoSourceGroup.sources.get(i2).intValue();
                    i2++;
                }
            }
        }
        return ssrcGroupArr;
    }

    @Override // sg6
    public final void D(boolean z) {
        if (!this.n || this.O == z) {
            return;
        }
        this.O = z;
        NativeInstance nativeInstance = this.P;
        if (nativeInstance != null) {
            nativeInstance.setMuteMicrophone(z);
        }
    }

    @Override // sg6
    public final void H() {
        if (this.n) {
            long j = this.S;
            boolean z = !this.R;
            this.R = z;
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
            this.T = audioManager.requestAudioFocus(this, 0, 2) == 1;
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
                    this.U.add(Integer.valueOf(iArr[i2]));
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
        if (this.b0 == videoSink) {
            return;
        }
        this.b0 = videoSink;
        this.Q.setTarget(videoSink);
    }

    public final void M() {
        p11 p11Var = this.Y;
        if (p11Var != null) {
            p11Var.k();
            this.Y = null;
        }
        this.Z = false;
        if (this.P != null) {
            tr3 tr3Var = Utilities.e;
            NativeInstance nativeInstance = this.P;
            Objects.requireNonNull(nativeInstance);
            tr3Var.b(new xy9(nativeInstance, (byte) 0));
            this.U.clear();
            this.P = null;
        }
        r0a r0aVar = this.V;
        if (r0aVar != null) {
            s0a s0aVar = this.W;
            tlc tlcVar = s0aVar != null ? new tlc(s0aVar, (byte) 19) : null;
            if (!r0aVar.b.post(new k0a(r0aVar, tlcVar, (byte) 1)) && tlcVar != null) {
                tlcVar.run();
            }
            this.V = null;
            this.W = null;
        }
        this.X = false;
    }

    public final void N() {
        if (this.Y == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        String str = this.a0;
        if (str != null) {
            arrayList.add(new d11(str, 2));
        }
        p11 p11Var = this.Y;
        p11Var.getClass();
        p11Var.b.post(new d40(p11Var, new ArrayList(arrayList), (byte) 26));
    }

    @Override // sg6
    public final void a() {
        r0a r0aVar = this.V;
        if (r0aVar != null) {
            r0aVar.b.post(new gu(r0aVar, this.H, (byte) 5));
        }
        if (this.P != null) {
            Iterator it = this.U.iterator();
            while (it.hasNext()) {
                this.P.setVolume(((Integer) it.next()).intValue(), this.H);
            }
        }
    }

    @Override // sg6
    public final boolean b() {
        TLRPC.GroupCall groupCall;
        return (this.w || this.n || !this.r || sg6.N != null || (groupCall = this.s) == null || groupCall.rtmp_stream || !groupCall.creator) ? false : true;
    }

    @Override // sg6
    public final boolean c() {
        return this.P != null;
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
        b7f.b(strArr, strArr, new kp9(this, (byte) 2));
    }

    @Override // sg6
    public final void n() {
        if (this.w) {
            return;
        }
        NativeInstance makeGroup = NativeInstance.makeGroup(lvc.d("live_" + this.f.id), 0L, false, joa.E0, new az9(this), new jy9((byte) 3), new az9(this), false, CallAudioDevice.getMediaMode(), GroupCallEngine.isReference(this.e), OpusDred.GroupSettings.NONE);
        this.P = makeGroup;
        makeGroup.setBroadcastStateCallback(new yy9(this, makeGroup));
        this.P.setOnStateUpdatedListener(new cz9(this));
        this.P.resetGroupInstance(false, false);
    }

    @Override // sg6
    public final boolean r() {
        return this.n && this.O;
    }

    @Override // sg6
    public final void t() {
        if (this.n) {
            this.Q.setTarget(null);
            NativeInstance.destroyVideoCapturer(this.S);
        }
        M();
        if (this.T) {
            ((AudioManager) this.d.getSystemService(MediaStreamTrack.AUDIO_TRACK_KIND)).abandonAudioFocus(this);
            this.T = false;
        }
        if (this.n) {
            VoipAudioManager.get().setSpeakerphoneOn(false);
        }
    }

    @Override // sg6
    public final void u() {
        if (this.Z) {
            this.Z = false;
            p11 p11Var = this.Y;
            if (p11Var != null) {
                Handler handler = p11Var.b;
                g11 g11Var = p11Var.d;
                Objects.requireNonNull(g11Var);
                handler.post(new p01(g11Var, (byte) 7));
            }
        }
    }

    @Override // sg6
    public final void x() {
        M();
        n();
    }

    @Override // sg6
    public final void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z) {
        if (tL_dataJSON == null || tL_dataJSON.data.startsWith("{\"stream\":true")) {
            NativeInstance nativeInstance = this.P;
            if (nativeInstance != null) {
                nativeInstance.prepareForStream(z);
            }
        } else {
            NativeInstance nativeInstance2 = this.P;
            if (nativeInstance2 != null) {
                nativeInstance2.setJoinResponsePayload(tL_dataJSON.data);
            }
        }
        if (this.n) {
            this.P.setMuteMicrophone(this.O);
            this.P.activateVideoCapturer(this.S);
            this.P.setupOutgoingVideoCreated(this.S);
            return;
        }
        if (z) {
            bm.f3(new zy9(this, (byte) 0));
            return;
        }
        if (this.Z) {
            return;
        }
        TLRPC.GroupCallParticipant groupCallParticipant = this.y;
        byte b = 1;
        if (groupCallParticipant == null) {
            TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
            getgroupcall.call = this.f;
            getgroupcall.limit = 10;
            ConnectionsManager.getInstance(this.e).sendRequest(getgroupcall, new xv9(this, b));
            return;
        }
        TLRPC.TL_groupCallParticipantVideo tL_groupCallParticipantVideo = groupCallParticipant.video;
        if (tL_groupCallParticipantVideo == null) {
            bm.f3(new zy9(this, b));
            return;
        }
        NativeInstance nativeInstance3 = this.P;
        String str = tL_groupCallParticipantVideo.endpoint;
        NativeInstance.SsrcGroup[] J = J(tL_groupCallParticipantVideo);
        K(J);
        nativeInstance3.addIncomingVideoOutput(2, str, J, this.Q, si3.n(this.y.peer));
        bm.f3(new wy9(this, this.y.video.endpoint, b));
    }

    @Override // sg6
    public final void z(boolean z) {
        r0a r0aVar = this.V;
        if (r0aVar != null) {
            r0aVar.k(z);
        }
        p11 p11Var = this.Y;
        if (p11Var != null) {
            p11Var.b.post(new glc((byte) 6, p11Var, z));
        }
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
    }
}
