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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qa5 implements qmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ qa5(o61 o61Var, o61 o61Var2, dr7 dr7Var, rxb rxbVar, mj4 mj4Var, ya5 ya5Var) {
        this.a = (byte) 1;
        this.b = o61Var;
        this.c = o61Var2;
        this.e = dr7Var;
        this.d = rxbVar;
        this.f = mj4Var;
        this.g = ya5Var;
    }

    @Override // qmc
    public final void a(Object obj) {
        fl3 fl3Var;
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
                ur7 ur7Var = (ur7) obj4;
                rxb rxbVar = (rxb) obj3;
                qw6 qw6Var = (qw6) obj2;
                String str = (String) obj;
                ((o61) obj7).setLoading(false);
                ((o61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    m41.d0(str, ur7Var.E, rxbVar);
                    qw6Var.run();
                    break;
                } else {
                    ur7Var.dismiss();
                    break;
                }
            case 1:
                o61 o61Var = (o61) obj6;
                dr7 dr7Var = (dr7) obj5;
                rxb rxbVar2 = (rxb) obj3;
                mj4 mj4Var = (mj4) obj4;
                ya5 ya5Var = (ya5) obj2;
                String str2 = (String) obj;
                ((o61) obj7).setLoading(false);
                o61Var.setLoading(false);
                if (str2 != null) {
                    m41.d0(str2, dr7Var.E, rxbVar2);
                    mj4Var.run();
                    o61Var.setEnabled((ya5Var.n || ya5Var.o) ? false : true);
                    break;
                } else {
                    dr7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                u11 u11Var = (u11) obj6;
                x76 x76Var = (x76) obj5;
                ji1 ji1Var = (ji1) obj4;
                Long l = (Long) obj3;
                yd2 yd2Var = (yd2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.D1;
                if (tL_premium_boostsStatus != null) {
                    ji1Var.b(l.longValue(), tL_premium_boostsStatus, new qa5(launchActivity, u11Var, l, tL_premium_boostsStatus, yd2Var, x76Var, (byte) 3));
                    break;
                } else {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (x76Var != null) {
                        x76Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                u11 u11Var2 = (u11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                yd2 yd2Var2 = (yd2) obj3;
                x76 x76Var2 = (x76) obj2;
                ii1 ii1Var = (ii1) obj;
                String str4 = LaunchActivity.D1;
                if (u11Var2 != null) {
                    u11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof wp6) {
                    Q = ((wp6) Q).d0();
                }
                e eVar = Q;
                if (eVar != null) {
                    rxb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    za6 za6Var = new za6(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    za6Var.m1(ii1Var);
                    if (!(eVar instanceof gw1) ? !(!(eVar instanceof nm3) || (fl3Var = ((nm3) eVar).H3) == null || fl3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((gw1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    za6Var.l1(tL_premium_boostsStatus2, z);
                    za6Var.n1(l2.longValue());
                    za6Var.X1 = yd2Var2;
                    eVar.showDialog(za6Var);
                    if (x76Var2 != null) {
                        try {
                            x76Var2.run();
                            break;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final yt7 yt7Var = (yt7) obj7;
                dd6 dd6Var = (dd6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                by2 by2Var = (by2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                jt7 jt7Var = yt7Var.a;
                if (jt7Var.getParentActivity() != null) {
                    final TLRPC.UserFull Y1 = user != null ? yt7Var.a().Y1(user.id) : null;
                    q06 L = q06.L(jt7Var, dd6Var);
                    g3a g3aVar = new g3a(jt7Var.getParentActivity(), yt7Var.b);
                    L.p = new ln1(g3aVar, b3);
                    ut7 ut7Var = new ut7(yt7Var, user, str5, z ? (byte) 1 : (byte) 0);
                    q06 M = L.M();
                    M.b(R.drawable.ic_ab_back, fi6.M0(2131753742, null), new uo1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, fi6.M0(2131751676, null), new cj7(yt7Var, L, str5, (byte) 15), false);
                    M.b(R.drawable.menu_contact_existing, fi6.M0(2131754368, null), new z97(ut7Var, (byte) 18), false);
                    if (tL_contact == null && (user == null || !by2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, fi6.M0(2131754370, null), new j20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, fi6.M0(2131748828, null), new cj7(yt7Var, str5, by2Var, (byte) 16), false);
                        L.b(R.drawable.msg_calls_regular, fi6.M0(2131743077, null), new tt7(yt7Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, fi6.M0(2131751719, null), new tt7(yt7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, fi6.M0(2131747475, null));
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, fi6.M0(2131745235, null), new cl7(yt7Var, user, (byte) 12), false);
                        if (klc.D(user)) {
                            b = 1;
                        } else {
                            CharSequence M0 = fi6.M0(2131743076, null);
                            final byte b4 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: st7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    yt7 yt7Var2 = yt7Var;
                                    switch (b5) {
                                        case 0:
                                            jt7 jt7Var2 = yt7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            zuc.m(user, false, userFull != null && userFull.video_calls_available, jt7Var2.getParentActivity(), userFull, jt7Var2.getAccountInstance());
                                            break;
                                        default:
                                            jt7 jt7Var3 = yt7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            zuc.m(user, true, userFull2 != null && userFull2.video_calls_available, jt7Var3.getParentActivity(), userFull2, jt7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, fi6.M0(2131743166, null), new Runnable() { // from class: st7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b;
                                    yt7 yt7Var2 = yt7Var;
                                    switch (b5) {
                                        case 0:
                                            jt7 jt7Var2 = yt7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            zuc.m(user, false, userFull != null && userFull.video_calls_available, jt7Var2.getParentActivity(), userFull, jt7Var2.getAccountInstance());
                                            break;
                                        default:
                                            jt7 jt7Var3 = yt7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            zuc.m(user, true, userFull2 != null && userFull2.video_calls_available, jt7Var3.getParentActivity(), userFull2, jt7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, fi6.M0(2131743077, null), new tt7(yt7Var, str5, z ? (byte) 1 : (byte) 0), false);
                        L.b(R.drawable.msg_copy, fi6.M0(2131751719, null), new tt7(yt7Var, str5, b), false);
                        L.k();
                        L.n(user, fi6.M0(2131743101, null), new cj7(yt7Var, g3aVar, user, (byte) 14));
                    }
                    if (characterStyle instanceof fic) {
                        String url = ((fic) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, ov7.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    yt7Var.h(g3aVar, L, dd6Var, characterStyle, spannableString2);
                    break;
                }
                break;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                vy0 vy0Var = (vy0) obj3;
                of ofVar = (of) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((vy0[]) obj7)[0] = null;
                xy7.a = null;
                if (!((boolean[]) obj6)[0]) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        ofVar.run();
                        break;
                    } else {
                        xy7.a = vy0Var;
                        vy0Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ qa5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
