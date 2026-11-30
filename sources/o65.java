// default package

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o65 implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ o65(d51 d51Var, d51 d51Var2, fn7 fn7Var, trb trbVar, uf4 uf4Var, w65 w65Var) {
        this.a = (byte) 1;
        this.b = d51Var;
        this.c = d51Var2;
        this.e = fn7Var;
        this.d = trbVar;
        this.f = uf4Var;
        this.g = w65Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        xi3 xi3Var;
        SpannableString spannableString;
        final byte b;
        SpannableString spannableString2;
        byte b2 = this.a;
        byte b3 = 1;
        Object obj2 = this.g;
        Object obj3 = this.d;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.c;
        Object obj7 = this.b;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        switch (b2) {
            case 0:
                wn7 wn7Var = (wn7) obj4;
                trb trbVar = (trb) obj3;
                us6 us6Var = (us6) obj2;
                String str = (String) obj;
                ((d51) obj7).setLoading(false);
                ((d51) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    e31.d0(str, wn7Var.F, trbVar);
                    us6Var.run();
                    break;
                } else {
                    wn7Var.dismiss();
                    break;
                }
            case 1:
                d51 d51Var = (d51) obj6;
                fn7 fn7Var = (fn7) obj5;
                trb trbVar2 = (trb) obj3;
                uf4 uf4Var = (uf4) obj4;
                w65 w65Var = (w65) obj2;
                String str2 = (String) obj;
                ((d51) obj7).setLoading(false);
                d51Var.setLoading(false);
                if (str2 != null) {
                    e31.d0(str2, fn7Var.F, trbVar2);
                    uf4Var.run();
                    d51Var.setEnabled((w65Var.n || w65Var.o) ? false : true);
                    break;
                } else {
                    fn7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                m01 m01Var = (m01) obj6;
                qi5 qi5Var = (qi5) obj5;
                zg1 zg1Var = (zg1) obj4;
                Long l = (Long) obj3;
                fc2 fc2Var = (fc2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus != null) {
                    zg1Var.b(l.longValue(), tL_premium_boostsStatus, new o65(launchActivity, m01Var, l, tL_premium_boostsStatus, fc2Var, qi5Var, (byte) 3));
                    break;
                } else {
                    if (m01Var != null) {
                        m01Var.b();
                    }
                    if (qi5Var != null) {
                        qi5Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                m01 m01Var2 = (m01) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                fc2 fc2Var2 = (fc2) obj3;
                qi5 qi5Var2 = (qi5) obj2;
                yg1 yg1Var = (yg1) obj;
                String str4 = LaunchActivity.C1;
                if (m01Var2 != null) {
                    m01Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof ol6) {
                    Q = ((ol6) Q).b0();
                }
                e eVar = Q;
                if (eVar != null) {
                    trb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    s66 s66Var = new s66(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    s66Var.s1(yg1Var);
                    if (!(eVar instanceof cv1) ? !(!(eVar instanceof gk3) || (xi3Var = ((gk3) eVar).H3) == null || xi3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((cv1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    s66Var.r1(tL_premium_boostsStatus2, z);
                    s66Var.t1(l2.longValue());
                    s66Var.b2 = fc2Var2;
                    eVar.showDialog(s66Var);
                    if (qi5Var2 != null) {
                        try {
                            qi5Var2.run();
                            break;
                        } catch (Exception e) {
                            ed4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final np7 np7Var = (np7) obj7;
                v86 v86Var = (v86) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                wv2 wv2Var = (wv2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                ep7 ep7Var = np7Var.a;
                if (ep7Var.getParentActivity() != null) {
                    final TLRPC.UserFull Y1 = user != null ? np7Var.a().Y1(user.id) : null;
                    jw5 L = jw5.L(ep7Var, v86Var);
                    dy9 dy9Var = new dy9(ep7Var.getParentActivity(), np7Var.b);
                    L.p = new fm1(dy9Var, b3);
                    jp7 jp7Var = new jp7(np7Var, user, str5, z ? (byte) 1 : (byte) 0);
                    jw5 M = L.M();
                    M.b(R.drawable.ic_ab_back, xd6.M0(2131753741, null), new xn1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, xd6.M0(2131751674, null), new qf7((Object) np7Var, (Object) L, (Object) str5, (byte) 13), false);
                    M.b(R.drawable.menu_contact_existing, xd6.M0(2131754368, null), new qg7(jp7Var, (byte) 9), false);
                    if (tL_contact == null && (user == null || !wv2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, xd6.M0(2131754370, null), new b10(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, xd6.M0(2131748853, null), new qf7((Object) np7Var, (Object) str5, (Object) wv2Var, (byte) 14), false);
                        L.b(R.drawable.msg_calls_regular, xd6.M0(2131743166, null), new ip7(np7Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, xd6.M0(2131751717, null), new ip7(np7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, xd6.M0(2131747552, null));
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, xd6.M0(2131745321, null), new co7(np7Var, user, (byte) 4), false);
                        if (jfc.D(user)) {
                            b = 1;
                        } else {
                            CharSequence M0 = xd6.M0(2131743165, null);
                            final byte b4 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: hp7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    np7 np7Var2 = np7Var;
                                    switch (b5) {
                                        case 0:
                                            ep7 ep7Var2 = np7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            yoc.m(user, false, userFull != null && userFull.video_calls_available, ep7Var2.getParentActivity(), userFull, ep7Var2.getAccountInstance());
                                            break;
                                        default:
                                            ep7 ep7Var3 = np7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            yoc.m(user, true, userFull2 != null && userFull2.video_calls_available, ep7Var3.getParentActivity(), userFull2, ep7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, xd6.M0(2131743255, null), new Runnable() { // from class: hp7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b;
                                    np7 np7Var2 = np7Var;
                                    switch (b5) {
                                        case 0:
                                            ep7 ep7Var2 = np7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            yoc.m(user, false, userFull != null && userFull.video_calls_available, ep7Var2.getParentActivity(), userFull, ep7Var2.getAccountInstance());
                                            break;
                                        default:
                                            ep7 ep7Var3 = np7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            yoc.m(user, true, userFull2 != null && userFull2.video_calls_available, ep7Var3.getParentActivity(), userFull2, ep7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, xd6.M0(2131743166, null), new ip7(np7Var, str5, z ? (byte) 1 : (byte) 0), false);
                        L.b(R.drawable.msg_copy, xd6.M0(2131751717, null), new ip7(np7Var, str5, b), false);
                        L.k();
                        L.n(user, xd6.M0(2131743190, null), new qf7((Object) np7Var, (Object) dy9Var, (Object) user, (byte) 12));
                    }
                    if (characterStyle instanceof gcc) {
                        String url = ((gcc) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, lq7.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    np7Var.h(dy9Var, L, v86Var, characterStyle, spannableString2);
                    break;
                }
                break;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                nx0 nx0Var = (nx0) obj3;
                te teVar = (te) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((nx0[]) obj7)[0] = null;
                xt7.a = null;
                if (!((boolean[]) obj6)[0]) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        teVar.run();
                        break;
                    } else {
                        xt7.a = nx0Var;
                        nx0Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ o65(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
