// default package

import android.content.Context;
import android.view.Surface;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ir6 implements mr6, fy, ov2, d47, td, ch7, rd9, wf3, l03, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, xgb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ir6(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.a = (byte) 10;
        this.c = notificationsCustomSettingsActivity;
        this.b = context;
    }

    @Override // l03
    public final void C(i03 i03Var) {
        r78 r78Var = (r78) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = r78Var.Z[intValue];
        String str = i03Var.d;
        if (intValue == 5) {
            r78Var.s = str;
        } else {
            r78Var.w = str;
        }
        editTextBoldCursor.setText(i03Var.a);
    }

    @Override // mr6
    public final int a(Object obj) {
        Context context = (Context) this.b;
        or4 or4Var = (or4) this.c;
        er6 er6Var = (er6) obj;
        String str = er6Var.b;
        return ((str.equals(or4Var.t) || str.equals(nr6.c(or4Var))) && er6Var.c(context, or4Var, false) && er6Var.d(or4Var)) ? 1 : 0;
    }

    @Override // ov2
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 2:
                g47 g47Var = (g47) obj3;
                u9c u9cVar = (u9c) obj2;
                in8 in8Var = (in8) obj;
                ct5 ct5Var = u9cVar.H;
                if (!ct5Var.isEmpty()) {
                    t9c c = u9cVar.a().c();
                    rhc it = ct5Var.values().iterator();
                    while (it.hasNext()) {
                        r9c r9cVar = (r9c) it.next();
                        l9c l9cVar = (l9c) g47Var.d.n.get(r9cVar.a.b);
                        if (l9cVar == null || r9cVar.a.a != l9cVar.a) {
                            c.a(r9cVar);
                        } else {
                            c.a(new r9c(l9cVar, r9cVar.b));
                        }
                    }
                    u9cVar = c.b();
                }
                in8Var.M(u9cVar);
                break;
            case 3:
                g47 g47Var2 = (g47) obj3;
                Surface surface = (Surface) obj2;
                in8 in8Var2 = (in8) obj;
                ((m27) g47Var2.a.get()).getClass();
                if (surface != null) {
                    e47 e47Var = new e47(surface);
                    g47Var2.n = e47Var;
                    in8Var2.Q(e47Var);
                    break;
                } else {
                    in8Var2.Q(null);
                    g47Var2.n = null;
                    break;
                }
            case 4:
            case 5:
            default:
                cq cqVar = (cq) obj3;
                ((n47) obj).j(cqVar.b, (j47) cqVar.c, (xx6) obj2);
                break;
            case 6:
                l17 l17Var = (l17) obj2;
                m27 m27Var = (m27) ((g47) obj3).a.get();
                if (m27Var != null && !m27Var.i()) {
                    ms5 c2 = yve.c(Boolean.TRUE);
                    i27 i27Var = new i27(m27Var, l17Var, false);
                    c2.b(new dw4((Object) c2, (Object) i27Var, (byte) 0), new kg2(m27Var, (byte) 3));
                    break;
                }
                break;
        }
    }

    @Override // fy
    public final lc6 apply(Object obj) {
        j17 j17Var = (j17) obj;
        ((m27) this.b).s((l17) this.c, j17Var);
        return yve.c(j17Var);
    }

    @Override // ch7
    public final boolean b(TLRPC.TL_error tL_error) {
        pv2 pv2Var = (pv2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (pv2Var != null) {
            pv2Var.accept(user);
        }
        return tL_error == null || !"USER_PRIVACY_RESTRICTED".equals(tL_error.text);
    }

    @Override // rd9
    public final void c(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.c).k0((Context) this.b, view, i, f, f2);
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
            case 18:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 20:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 23:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 25:
                lambda$createAudioTrack$7 = PeerConnectionFactory.lambda$createAudioTrack$7((AudioSource) obj2, (String) obj, j);
                return lambda$createAudioTrack$7;
            default:
                lambda$createVideoTrack$4 = PeerConnectionFactory.lambda$createVideoTrack$4((VideoSource) obj2, (String) obj, j);
                return lambda$createVideoTrack$4;
        }
    }

    @Override // xgb
    public final void d(mhb mhbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, geb gebVar, rcb rcbVar) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 27:
                dd8 dd8Var = (dd8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = qh7.s1(dd8Var.c2).j1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = mhbVar.b;
                ConnectionsManager.getInstance(dd8Var.c2).sendRequest(tL_stories_editStory, new ev0((Object) dd8Var, (Object) gebVar, (Object) storyItem, (Object) mhbVar, (byte) 15));
                break;
            default:
                yc8 yc8Var = (yc8) obj2;
                ohb ohbVar = (ohb) obj;
                dd8 dd8Var2 = yc8Var.x;
                cd8 cd8Var = dd8Var2.o1;
                TL_stories.StoryItem storyItem2 = cd8Var.a;
                if ((storyItem2 != null && storyItem2.pinned) != z3) {
                    qh7.s1(dd8Var2.c2).O1().r0(dd8Var2.b1, dd8Var2.V0, z3, null);
                }
                TL_stories.StoryItem storyItem3 = cd8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(dd8Var2.c2).sendRequest(togglegroupcallsettings, new iq7(yc8Var, ohbVar, (byte) 7));
                        break;
                    }
                }
                break;
        }
    }

    @Override // wf3
    public final void g(v39 v39Var) {
        wf3 wf3Var = (wf3) this.b;
        wf3 wf3Var2 = (wf3) this.c;
        wf3Var.g(v39Var);
        wf3Var2.g(v39Var);
    }

    @Override // d47
    public final Object m(m27 m27Var, l17 l17Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        d47 d47Var = (d47) this.b;
        switch (b) {
            case 4:
                return m27Var.i() ? yve.c(new lha(-100)) : dkc.h0((lc6) d47Var.m(m27Var, l17Var, i), new gw2((Object) m27Var, (Object) l17Var, obj, (byte) 16));
            default:
                return m27Var.i() ? yve.c(new lha(-100)) : dkc.h0((lc6) d47Var.m(m27Var, l17Var, i), new gw2((Object) m27Var, (Object) l17Var, obj, (byte) 17));
        }
    }

    @Override // rd9
    public final boolean o0(View view) {
        return false;
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        byte b2 = 2;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((boolean[]) obj)[0] = true;
                ((g67) obj2).Q();
                break;
            case 9:
            case 10:
            case 11:
            case 14:
            default:
                yc8 yc8Var = (yc8) obj2;
                ne6 ne6Var = ((dkb) obj).B0;
                if (ne6Var == null) {
                    yc8Var.x.o0();
                    break;
                } else if (!ne6Var.w) {
                    TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                    discardgroupcall.call = ne6Var.f;
                    ConnectionsManager.getInstance(ne6Var.e).sendRequest(discardgroupcall, new ke6(ne6Var, b2));
                    ne6Var.h();
                    break;
                }
                break;
            case 12:
                r78 r78Var = (r78) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!r78Var.w0) {
                    r78Var.t1.clear();
                }
                r78Var.u1.clear();
                z68 z68Var = r78Var.C1;
                z68Var.d.c1(r78Var.F, r78Var.G, r78Var.H, zArr[0], null, null, z68Var.b);
                r78Var.finishFragment();
                break;
            case 13:
                int[] iArr = ((r78) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(fg6.M0(2131747169, null));
                break;
            case 15:
                ((r78) obj2).u1((TLRPC.TL_auth_passwordRecovery) obj);
                break;
            case 16:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.P0();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeRunnable
    public final void run() {
        ((PeerConnection) this.b).lambda$setLocalDescription$6((SdpObserver) this.c);
    }

    public /* synthetic */ ir6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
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
            case 17:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 18:
            case 20:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 19:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 21:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override // rd9
    public final void Q(View view, float f, float f2) {
    }
}
