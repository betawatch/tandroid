// default package

import android.content.Context;
import android.view.Surface;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.AudioSource;
import org.webrtc.AudioTrack;
import org.webrtc.IceCandidate;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.StatsObserver;
import org.webrtc.VideoSource;
import org.webrtc.VideoTrack;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class et6 implements j1c, lt6, ky, ew2, q57, vd, ti7, pf9, mg3, a13, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, zib {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ et6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // lt6
    public final int a(Object obj) {
        Context context = (Context) this.b;
        fs4 fs4Var = (fs4) this.c;
        dt6 dt6Var = (dt6) obj;
        String str = dt6Var.b;
        return ((str.equals(fs4Var.t) || str.equals(mt6.c(fs4Var))) && dt6Var.c(context, fs4Var, false) && dt6Var.d(fs4Var)) ? 1 : 0;
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                t57 t57Var = (t57) obj3;
                bcc bccVar = (bcc) obj2;
                fp8 fp8Var = (fp8) obj;
                av5 av5Var = bccVar.H;
                if (!av5Var.isEmpty()) {
                    acc c = bccVar.a().c();
                    ujc it = av5Var.values().iterator();
                    while (it.hasNext()) {
                        ybc ybcVar = (ybc) it.next();
                        sbc sbcVar = (sbc) t57Var.d.n.get(ybcVar.a.b);
                        if (sbcVar == null || ybcVar.a.a != sbcVar.a) {
                            c.a(ybcVar);
                        } else {
                            c.a(new ybc(sbcVar, ybcVar.b));
                        }
                    }
                    bccVar = c.b();
                }
                fp8Var.M(bccVar);
                break;
            case 4:
                t57 t57Var2 = (t57) obj3;
                Surface surface = (Surface) obj2;
                fp8 fp8Var2 = (fp8) obj;
                ((a47) t57Var2.a.get()).getClass();
                if (surface != null) {
                    r57 r57Var = new r57(surface);
                    t57Var2.n = r57Var;
                    fp8Var2.Q(r57Var);
                    break;
                } else {
                    fp8Var2.Q(null);
                    t57Var2.n = null;
                    break;
                }
            case 5:
            case 6:
            default:
                kq kqVar = (kq) obj3;
                ((a67) obj).i(kqVar.b, (w57) kqVar.c, (lz6) obj2);
                break;
            case 7:
                x27 x27Var = (x27) obj2;
                a47 a47Var = (a47) ((t57) obj3).a.get();
                if (a47Var != null && !a47Var.i()) {
                    ku5 c2 = dye.c(Boolean.TRUE);
                    w37 w37Var = new w37(a47Var, x27Var, false);
                    c2.b(new tw4((Object) c2, (Object) w37Var, (byte) 0), new wg2(a47Var, (byte) 3));
                    break;
                }
                break;
        }
    }

    @Override // ky
    public final le6 apply(Object obj) {
        v27 v27Var = (v27) obj;
        ((a47) this.b).s((x27) this.c, v27Var);
        return dye.c(v27Var);
    }

    @Override // ti7
    public final boolean b(TLRPC.TL_error tL_error) {
        fw2 fw2Var = (fw2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (fw2Var != null) {
            fw2Var.accept(user);
        }
        return tL_error == null || !"USER_PRIVACY_RESTRICTED".equals(tL_error.text);
    }

    @Override // zib
    public final void c(pjb pjbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, efb efbVar, u8b u8bVar) {
        bf8 bf8Var = (bf8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
        tL_stories_editStory.peer = ij7.s1(bf8Var.d2).j1(storyItem.dialogId);
        tL_stories_editStory.id = storyItem.id;
        tL_stories_editStory.flags |= 4;
        tL_stories_editStory.privacy_rules = pjbVar.b;
        ConnectionsManager.getInstance(bf8Var.d2).sendRequest(tL_stories_editStory, new jv0((Object) bf8Var, (Object) efbVar, (Object) storyItem, (Object) pjbVar, (byte) 15));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        Boolean lambda$getStats$31;
        RtpSender lambda$addTrack$24;
        RtpTransceiver lambda$addTransceiver$28;
        AudioTrack lambda$createAudioTrack$7;
        VideoTrack lambda$createVideoTrack$4;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 20:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 22:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 25:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 27:
                lambda$createAudioTrack$7 = PeerConnectionFactory.lambda$createAudioTrack$7((AudioSource) obj2, (String) obj, j);
                return lambda$createAudioTrack$7;
            default:
                lambda$createVideoTrack$4 = PeerConnectionFactory.lambda$createVideoTrack$4((VideoSource) obj2, (String) obj, j);
                return lambda$createVideoTrack$4;
        }
    }

    @Override // mg3
    public final void d(x59 x59Var) {
        mg3 mg3Var = (mg3) this.b;
        mg3 mg3Var2 = (mg3) this.c;
        mg3Var.d(x59Var);
        mg3Var2.d(x59Var);
    }

    @Override // pf9
    public final void g(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).l0((Context) this.c, view, i, f, f2);
    }

    @Override // q57
    public final Object k(a47 a47Var, x27 x27Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        q57 q57Var = (q57) this.b;
        switch (b) {
            case 5:
                return a47Var.i() ? dye.c(new jja(-100)) : gmc.h0((le6) q57Var.k(a47Var, x27Var, i), new ww2((Object) a47Var, (Object) x27Var, obj, (byte) 16));
            default:
                return a47Var.i() ? dye.c(new jja(-100)) : gmc.h0((le6) q57Var.k(a47Var, x27Var, i), new ww2((Object) a47Var, (Object) x27Var, obj, (byte) 17));
        }
    }

    @Override // a13
    public final void m(x03 x03Var) {
        o98 o98Var = (o98) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = o98Var.Z[intValue];
        String str = x03Var.d;
        if (intValue == 5) {
            o98Var.s = str;
        } else {
            o98Var.w = str;
        }
        editTextBoldCursor.setText(x03Var.a);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                ((boolean[]) obj)[0] = true;
                ((t77) obj2).Q();
                break;
            case 10:
            case 11:
            case 13:
            case 16:
            default:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.Q0();
                break;
            case 12:
                ((j18) obj2).a((TL_stars.TL_starGiftUnique) obj);
                break;
            case 14:
                o98 o98Var = (o98) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!o98Var.w0) {
                    o98Var.t1.clear();
                }
                o98Var.u1.clear();
                u88 u88Var = o98Var.C1;
                u88Var.d.d1(o98Var.F, o98Var.G, o98Var.H, zArr[0], null, null, u88Var.b);
                o98Var.finishFragment();
                break;
            case 15:
                int[] iArr = ((o98) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(fi6.M0(2131747136, null));
                break;
            case 17:
                ((o98) obj2).v1((TLRPC.TL_auth_passwordRecovery) obj);
                break;
        }
    }

    @Override // j1c
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                ht6 ht6Var = (ht6) obj2;
                ht6Var.T.set(ht6Var.A((oq4) obj, ht6Var.N, 0));
                break;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                break;
        }
    }

    @Override // pf9
    public final boolean z(View view) {
        return false;
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeCallable
    public final Object call() {
        Boolean lambda$removeTrack$27;
        Boolean lambda$setConfiguration$12;
        Boolean lambda$removeIceCandidates$15;
        Boolean lambda$addIceCandidate$13;
        byte b = this.a;
        Object obj = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 19:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 20:
            case 22:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 21:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 23:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override // pf9
    public final void l(View view, float f, float f2) {
    }
}
