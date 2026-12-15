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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ht6 implements s1c, ot6, ky, ew2, u57, vd, xi7, tf9, mg3, a13, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, jjb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ht6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // ot6
    public final int a(Object obj) {
        Context context = (Context) this.b;
        is4 is4Var = (is4) this.c;
        gt6 gt6Var = (gt6) obj;
        String str = gt6Var.b;
        return ((str.equals(is4Var.t) || str.equals(pt6.c(is4Var))) && gt6Var.c(context, is4Var, false) && gt6Var.d(is4Var)) ? 1 : 0;
    }

    @Override // ew2
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                x57 x57Var = (x57) obj3;
                kcc kccVar = (kcc) obj2;
                jp8 jp8Var = (jp8) obj;
                dv5 dv5Var = kccVar.H;
                if (!dv5Var.isEmpty()) {
                    jcc c = kccVar.a().c();
                    dkc it = dv5Var.values().iterator();
                    while (it.hasNext()) {
                        hcc hccVar = (hcc) it.next();
                        bcc bccVar = (bcc) x57Var.d.n.get(hccVar.a.b);
                        if (bccVar == null || hccVar.a.a != bccVar.a) {
                            c.a(hccVar);
                        } else {
                            c.a(new hcc(bccVar, hccVar.b));
                        }
                    }
                    kccVar = c.b();
                }
                jp8Var.M(kccVar);
                break;
            case 4:
                x57 x57Var2 = (x57) obj3;
                Surface surface = (Surface) obj2;
                jp8 jp8Var2 = (jp8) obj;
                ((e47) x57Var2.a.get()).getClass();
                if (surface != null) {
                    v57 v57Var = new v57(surface);
                    x57Var2.n = v57Var;
                    jp8Var2.Q(v57Var);
                    break;
                } else {
                    jp8Var2.Q(null);
                    x57Var2.n = null;
                    break;
                }
            case 5:
            case 6:
            default:
                kq kqVar = (kq) obj3;
                ((e67) obj).i(kqVar.b, (a67) kqVar.c, (pz6) obj2);
                break;
            case 7:
                b37 b37Var = (b37) obj2;
                e47 e47Var = (e47) ((x57) obj3).a.get();
                if (e47Var != null && !e47Var.i()) {
                    nu5 c2 = pye.c(Boolean.TRUE);
                    a47 a47Var = new a47(e47Var, b37Var, false);
                    c2.b(new ww4((Object) c2, (Object) a47Var, (byte) 0), new wg2(e47Var, (byte) 3));
                    break;
                }
                break;
        }
    }

    @Override // ky
    public final oe6 apply(Object obj) {
        z27 z27Var = (z27) obj;
        ((e47) this.b).s((b37) this.c, z27Var);
        return pye.c(z27Var);
    }

    @Override // xi7
    public final boolean b(TLRPC.TL_error tL_error) {
        fw2 fw2Var = (fw2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (fw2Var != null) {
            fw2Var.accept(user);
        }
        return tL_error == null || !"USER_PRIVACY_RESTRICTED".equals(tL_error.text);
    }

    @Override // jjb
    public final void c(zjb zjbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, teb tebVar, y8b y8bVar) {
        ff8 ff8Var = (ff8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
        tL_stories_editStory.peer = mj7.s1(ff8Var.d2).j1(storyItem.dialogId);
        tL_stories_editStory.id = storyItem.id;
        tL_stories_editStory.flags |= 4;
        tL_stories_editStory.privacy_rules = zjbVar.b;
        ConnectionsManager.getInstance(ff8Var.d2).sendRequest(tL_stories_editStory, new jv0((Object) ff8Var, (Object) tebVar, (Object) storyItem, (Object) zjbVar, (byte) 15));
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
    public final void d(b69 b69Var) {
        mg3 mg3Var = (mg3) this.b;
        mg3 mg3Var2 = (mg3) this.c;
        mg3Var.d(b69Var);
        mg3Var2.d(b69Var);
    }

    @Override // tf9
    public final void g(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).l0((Context) this.c, view, i, f, f2);
    }

    @Override // u57
    public final Object k(e47 e47Var, b37 b37Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        u57 u57Var = (u57) this.b;
        switch (b) {
            case 5:
                return e47Var.i() ? pye.c(new nja(-100)) : pmc.h0((oe6) u57Var.k(e47Var, b37Var, i), new ww2((Object) e47Var, (Object) b37Var, obj, (byte) 16));
            default:
                return e47Var.i() ? pye.c(new nja(-100)) : pmc.h0((oe6) u57Var.k(e47Var, b37Var, i), new ww2((Object) e47Var, (Object) b37Var, obj, (byte) 17));
        }
    }

    @Override // a13
    public final void m(x03 x03Var) {
        s98 s98Var = (s98) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = s98Var.Z[intValue];
        String str = x03Var.d;
        if (intValue == 5) {
            s98Var.s = str;
        } else {
            s98Var.w = str;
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
                ((x77) obj2).Q();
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
                ((n18) obj2).a((TL_stars.TL_starGiftUnique) obj);
                break;
            case 14:
                s98 s98Var = (s98) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!s98Var.w0) {
                    s98Var.t1.clear();
                }
                s98Var.u1.clear();
                y88 y88Var = s98Var.C1;
                y88Var.d.d1(s98Var.F, s98Var.G, s98Var.H, zArr[0], null, null, y88Var.b);
                s98Var.finishFragment();
                break;
            case 15:
                int[] iArr = ((s98) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(ii6.M0(2131747136, null));
                break;
            case 17:
                ((s98) obj2).v1((TLRPC.TL_auth_passwordRecovery) obj);
                break;
        }
    }

    @Override // s1c
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                kt6 kt6Var = (kt6) obj2;
                kt6Var.T.set(kt6Var.A((rq4) obj, kt6Var.N, 0));
                break;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                break;
        }
    }

    @Override // tf9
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

    @Override // tf9
    public final void l(View view, float f, float f2) {
    }
}
