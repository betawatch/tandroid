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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l55 implements gfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ l55(d51 d51Var, d51 d51Var2, dm7 dm7Var, kqb kqbVar, of4 of4Var, t55 t55Var) {
        this.a = (byte) 1;
        this.b = d51Var;
        this.c = d51Var2;
        this.e = dm7Var;
        this.d = kqbVar;
        this.f = of4Var;
        this.g = t55Var;
    }

    @Override // gfc
    public final void a(Object obj) {
        ui3 ui3Var;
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
                um7 um7Var = (um7) obj4;
                kqb kqbVar = (kqb) obj3;
                rr6 rr6Var = (rr6) obj2;
                String str = (String) obj;
                ((d51) obj7).setLoading(false);
                ((d51) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    e31.d0(str, um7Var.F, kqbVar);
                    rr6Var.run();
                    break;
                } else {
                    um7Var.dismiss();
                    break;
                }
            case 1:
                d51 d51Var = (d51) obj6;
                dm7 dm7Var = (dm7) obj5;
                kqb kqbVar2 = (kqb) obj3;
                of4 of4Var = (of4) obj4;
                t55 t55Var = (t55) obj2;
                String str2 = (String) obj;
                ((d51) obj7).setLoading(false);
                d51Var.setLoading(false);
                if (str2 != null) {
                    e31.d0(str2, dm7Var.F, kqbVar2);
                    of4Var.run();
                    d51Var.setEnabled((t55Var.n || t55Var.o) ? false : true);
                    break;
                } else {
                    dm7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                m01 m01Var = (m01) obj6;
                sh5 sh5Var = (sh5) obj5;
                zg1 zg1Var = (zg1) obj4;
                Long l = (Long) obj3;
                ec2 ec2Var = (ec2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus != null) {
                    zg1Var.b(l.longValue(), tL_premium_boostsStatus, new l55(launchActivity, m01Var, l, tL_premium_boostsStatus, ec2Var, sh5Var, (byte) 3));
                    break;
                } else {
                    if (m01Var != null) {
                        m01Var.b();
                    }
                    if (sh5Var != null) {
                        sh5Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                m01 m01Var2 = (m01) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                ec2 ec2Var2 = (ec2) obj3;
                sh5 sh5Var2 = (sh5) obj2;
                yg1 yg1Var = (yg1) obj;
                String str4 = LaunchActivity.C1;
                if (m01Var2 != null) {
                    m01Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof kk6) {
                    Q = ((kk6) Q).a0();
                }
                e eVar = Q;
                if (eVar != null) {
                    kqb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    o56 o56Var = new o56(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    o56Var.s1(yg1Var);
                    if (!(eVar instanceof cv1) ? !(!(eVar instanceof dk3) || (ui3Var = ((dk3) eVar).H3) == null || ui3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((cv1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    o56Var.r1(tL_premium_boostsStatus2, z);
                    o56Var.t1(l2.longValue());
                    o56Var.b2 = ec2Var2;
                    eVar.showDialog(o56Var);
                    if (sh5Var2 != null) {
                        try {
                            sh5Var2.run();
                            break;
                        } catch (Exception e) {
                            yc4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final go7 go7Var = (go7) obj7;
                s76 s76Var = (s76) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                uv2 uv2Var = (uv2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                zn7 zn7Var = go7Var.a;
                if (zn7Var.getParentActivity() != null) {
                    final TLRPC.UserFull Y1 = user != null ? go7Var.a().Y1(user.id) : null;
                    gv5 L = gv5.L(zn7Var, s76Var);
                    ww9 ww9Var = new ww9(zn7Var.getParentActivity(), go7Var.b);
                    L.p = new fm1(ww9Var, b3);
                    ft ftVar = new ft(go7Var, user, str5, (byte) 29);
                    gv5 M = L.M();
                    M.b(R.drawable.ic_ab_back, sc6.M0(2131753741, null), new xn1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, sc6.M0(2131751674, null), new oe7((Object) go7Var, (Object) L, (Object) str5, (byte) 13), false);
                    M.b(R.drawable.menu_contact_existing, sc6.M0(2131754368, null), new vi7(ftVar, (byte) 8), false);
                    if (tL_contact == null && (user == null || !uv2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, sc6.M0(2131754370, null), new b10(L, M, (byte) 6), false);
                        L.k();
                    }
                    byte b4 = 3;
                    if (user == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, sc6.M0(2131748853, null), new oe7((Object) go7Var, (Object) str5, (Object) uv2Var, (byte) 14), false);
                        L.b(R.drawable.msg_calls_regular, sc6.M0(2131743166, null), new co7(go7Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, sc6.M0(2131751717, null), new co7(go7Var, str5, b4), false);
                        L.k();
                        L.p(13, -1, sc6.M0(2131747552, null));
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, sc6.M0(2131745321, null), new an7(go7Var, user, b4), false);
                        if (cec.D(user)) {
                            b = 1;
                        } else {
                            CharSequence M0 = sc6.M0(2131743165, null);
                            final byte b5 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: bo7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    go7 go7Var2 = go7Var;
                                    switch (b6) {
                                        case 0:
                                            zn7 zn7Var2 = go7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            pnc.m(user, false, userFull != null && userFull.video_calls_available, zn7Var2.getParentActivity(), userFull, zn7Var2.getAccountInstance());
                                            break;
                                        default:
                                            zn7 zn7Var3 = go7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            pnc.m(user, true, userFull2 != null && userFull2.video_calls_available, zn7Var3.getParentActivity(), userFull2, zn7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, sc6.M0(2131743255, null), new Runnable() { // from class: bo7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b;
                                    go7 go7Var2 = go7Var;
                                    switch (b6) {
                                        case 0:
                                            zn7 zn7Var2 = go7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            pnc.m(user, false, userFull != null && userFull.video_calls_available, zn7Var2.getParentActivity(), userFull, zn7Var2.getAccountInstance());
                                            break;
                                        default:
                                            zn7 zn7Var3 = go7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            pnc.m(user, true, userFull2 != null && userFull2.video_calls_available, zn7Var3.getParentActivity(), userFull2, zn7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, sc6.M0(2131743166, null), new co7(go7Var, str5, z ? (byte) 1 : (byte) 0), false);
                        L.b(R.drawable.msg_copy, sc6.M0(2131751717, null), new co7(go7Var, str5, b), false);
                        L.k();
                        L.n(user, sc6.M0(2131743190, null), new oe7((Object) go7Var, (Object) ww9Var, (Object) user, (byte) 12));
                    }
                    if (characterStyle instanceof zac) {
                        String url = ((zac) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, ep7.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    go7Var.h(ww9Var, L, s76Var, characterStyle, spannableString2);
                    break;
                }
                break;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                nx0 nx0Var = (nx0) obj3;
                se seVar = (se) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((nx0[]) obj7)[0] = null;
                ps7.a = null;
                if (!((boolean[]) obj6)[0]) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        seVar.run();
                        break;
                    } else {
                        ps7.a = nx0Var;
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

    public /* synthetic */ l55(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
