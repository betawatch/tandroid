// default package

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lg5 implements qhe {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ lg5(z71 z71Var, z71 z71Var2, uy7 uy7Var, krd krdVar, jn4 jn4Var, tg5 tg5Var) {
        this.a = (byte) 1;
        this.b = z71Var;
        this.c = z71Var2;
        this.e = uy7Var;
        this.d = krdVar;
        this.f = jn4Var;
        this.g = tg5Var;
    }

    @Override // qhe
    public final void a(Object obj) {
        ro3 ro3Var;
        SpannableString spannableString;
        final byte b;
        SpannableString spannableString2;
        byte b2 = this.a;
        Object obj2 = this.g;
        Object obj3 = this.d;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.c;
        Object obj7 = this.b;
        byte b3 = 1;
        byte b4 = 0;
        switch (b2) {
            case 0:
                lz7 lz7Var = (lz7) obj4;
                krd krdVar = (krd) obj3;
                q37 q37Var = (q37) obj2;
                String str = (String) obj;
                ((z71) obj7).setLoading(false);
                ((z71) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    x51.d0(str, lz7Var.H, krdVar);
                    q37Var.run();
                    break;
                } else {
                    lz7Var.dismiss();
                    break;
                }
            case 1:
                z71 z71Var = (z71) obj6;
                uy7 uy7Var = (uy7) obj5;
                krd krdVar2 = (krd) obj3;
                jn4 jn4Var = (jn4) obj4;
                tg5 tg5Var = (tg5) obj2;
                String str2 = (String) obj;
                ((z71) obj7).setLoading(false);
                z71Var.setLoading(false);
                if (str2 != null) {
                    x51.d0(str2, uy7Var.H, krdVar2);
                    jn4Var.run();
                    z71Var.setEnabled((tg5Var.n || tg5Var.o) ? false : true);
                    break;
                } else {
                    uy7Var.dismiss();
                    break;
                }
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                f31 f31Var = (f31) obj6;
                hc6 hc6Var = (hc6) obj5;
                vj1 vj1Var = (vj1) obj4;
                Long l = (Long) obj3;
                wf2 wf2Var = (wf2) obj2;
                opc opcVar = (opc) obj;
                String str3 = LaunchActivity.I1;
                if (opcVar != null) {
                    vj1Var.b(l.longValue(), opcVar, new lg5(launchActivity, f31Var, l, opcVar, wf2Var, hc6Var, (byte) 3));
                    break;
                } else {
                    if (f31Var != null) {
                        f31Var.b();
                    }
                    if (hc6Var != null) {
                        hc6Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                f31 f31Var2 = (f31) obj6;
                Long l2 = (Long) obj5;
                opc opcVar2 = (opc) obj4;
                wf2 wf2Var2 = (wf2) obj3;
                hc6 hc6Var2 = (hc6) obj2;
                uj1 uj1Var = (uj1) obj;
                String str4 = LaunchActivity.I1;
                if (f31Var2 != null) {
                    f31Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof lw6) {
                    R = ((lw6) R).k0();
                }
                e eVar = R;
                if (eVar != null) {
                    krd resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().N0) {
                        resourceProvider = eVar.getLastStoryViewer().H;
                    }
                    kh6 kh6Var = new kh6(19, launchActivity2.S, resourceProvider, launchActivity2, eVar);
                    kh6Var.n1(uj1Var);
                    kh6Var.m1(opcVar2, !(eVar instanceof rx1) ? !((eVar instanceof zp3) && (ro3Var = ((zp3) eVar).K3) != null && ro3Var.getCurrentFragmetDialogId() == l2.longValue()) : ((rx1) eVar).a() != l2.longValue());
                    kh6Var.o1(l2.longValue());
                    kh6Var.a2 = wf2Var2;
                    eVar.showDialog(kh6Var);
                    if (hc6Var2 != null) {
                        try {
                            hc6Var2.run();
                            break;
                        } catch (Exception e) {
                            mk4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final m18 m18Var = (m18) obj7;
                pj6 pj6Var = (pj6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                b03 b03Var = (b03) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                y08 y08Var = m18Var.a;
                if (y08Var.getParentActivity() != null) {
                    final TLRPC.UserFull c2 = user != null ? m18Var.a().c2(user.id) : null;
                    y66 L = y66.L(y08Var, pj6Var);
                    ica icaVar = new ica(y08Var.getParentActivity(), m18Var.b);
                    L.p = new zo1(icaVar, b3);
                    mn7 mn7Var = new mn7(m18Var, user, str5, b3);
                    y66 M = L.M();
                    M.b(R.drawable.ic_ab_back, qo6.M0(2131753710, null), new sq1(L, b4), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, qo6.M0(2131751640, null), new rn7(m18Var, L, str5, (byte) 20), false);
                    byte b5 = 26;
                    M.b(R.drawable.menu_contact_existing, qo6.M0(2131754368, null), new c57(mn7Var, b5), false);
                    if (tL_contact == null && (user == null || !b03Var.j0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, qo6.M0(2131754370, null), new s30(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, qo6.M0(2131748749, null), new rn7(m18Var, str5, b03Var, (byte) 21), false);
                        L.b(R.drawable.msg_calls_regular, qo6.M0(2131742968, null), new i18(m18Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, qo6.M0(2131751683, null), new i18(m18Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, qo6.M0(2131747398, null));
                    } else {
                        spannableString = null;
                        final byte b6 = 0;
                        L.b(R.drawable.msg_discussion, qo6.M0(2131745157, null), new vq7(m18Var, user, b5), false);
                        if (zfe.D(user)) {
                            b = 1;
                        } else {
                            L.b(R.drawable.msg_calls, qo6.M0(2131742967, null), new Runnable() { // from class: h18
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b6;
                                    m18 m18Var2 = m18Var;
                                    switch (b7) {
                                        case 0:
                                            y08 y08Var2 = m18Var2.a;
                                            TLRPC.UserFull userFull = c2;
                                            lre.m(user, false, userFull != null && userFull.video_calls_available, y08Var2.getParentActivity(), userFull, y08Var2.getAccountInstance());
                                            break;
                                        default:
                                            y08 y08Var3 = m18Var2.a;
                                            TLRPC.UserFull userFull2 = c2;
                                            lre.m(user, true, userFull2 != null && userFull2.video_calls_available, y08Var3.getParentActivity(), userFull2, y08Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, qo6.M0(2131743057, null), new Runnable() { // from class: h18
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b7 = b;
                                    m18 m18Var2 = m18Var;
                                    switch (b7) {
                                        case 0:
                                            y08 y08Var2 = m18Var2.a;
                                            TLRPC.UserFull userFull = c2;
                                            lre.m(user, false, userFull != null && userFull.video_calls_available, y08Var2.getParentActivity(), userFull, y08Var2.getAccountInstance());
                                            break;
                                        default:
                                            y08 y08Var3 = m18Var2.a;
                                            TLRPC.UserFull userFull2 = c2;
                                            lre.m(user, true, userFull2 != null && userFull2.video_calls_available, y08Var3.getParentActivity(), userFull2, y08Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, qo6.M0(2131742968, null), new i18(m18Var, str5, b6), false);
                        L.b(R.drawable.msg_copy, qo6.M0(2131751683, null), new i18(m18Var, str5, b), false);
                        L.k();
                        L.n(user, qo6.M0(2131742992, null), new rn7(m18Var, icaVar, user, (byte) 19));
                    }
                    if (characterStyle instanceof rce) {
                        String url = ((rce) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, e38.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    m18Var.h(icaVar, L, pj6Var, characterStyle, spannableString2);
                    break;
                }
                break;
            default:
                k5c[] k5cVarArr = (k5c[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                d01 d01Var = (d01) obj3;
                og ogVar = (og) obj2;
                k5c k5cVar = (k5c) obj;
                ((d01[]) obj7)[0] = null;
                o68.a = null;
                if (!((boolean[]) obj6)[0]) {
                    k5cVarArr[0] = k5cVar;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        ogVar.run();
                        break;
                    } else {
                        o68.a = d01Var;
                        d01Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(k5cVar.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ lg5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
