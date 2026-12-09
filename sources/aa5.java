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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aa5 implements glc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ aa5(l61 l61Var, l61 l61Var2, uq7 uq7Var, iwb iwbVar, ii4 ii4Var, ia5 ia5Var) {
        this.a = (byte) 1;
        this.b = l61Var;
        this.c = l61Var2;
        this.e = uq7Var;
        this.d = iwbVar;
        this.f = ii4Var;
        this.g = ia5Var;
    }

    @Override // glc
    public final void a(Object obj) {
        tk3 tk3Var;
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
                lr7 lr7Var = (lr7) obj4;
                iwb iwbVar = (iwb) obj3;
                hw6 hw6Var = (hw6) obj2;
                String str = (String) obj;
                ((l61) obj7).setLoading(false);
                ((l61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    m41.d0(str, lr7Var.E, iwbVar);
                    hw6Var.run();
                    break;
                } else {
                    lr7Var.dismiss();
                    break;
                }
            case 1:
                l61 l61Var = (l61) obj6;
                uq7 uq7Var = (uq7) obj5;
                iwb iwbVar2 = (iwb) obj3;
                ii4 ii4Var = (ii4) obj4;
                ia5 ia5Var = (ia5) obj2;
                String str2 = (String) obj;
                ((l61) obj7).setLoading(false);
                l61Var.setLoading(false);
                if (str2 != null) {
                    m41.d0(str2, uq7Var.E, iwbVar2);
                    ii4Var.run();
                    l61Var.setEnabled((ia5Var.n || ia5Var.o) ? false : true);
                    break;
                } else {
                    uq7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                u11 u11Var = (u11) obj6;
                g76 g76Var = (g76) obj5;
                ii1 ii1Var = (ii1) obj4;
                Long l = (Long) obj3;
                vd2 vd2Var = (vd2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus != null) {
                    ii1Var.b(l.longValue(), tL_premium_boostsStatus, new aa5(launchActivity, u11Var, l, tL_premium_boostsStatus, vd2Var, g76Var, (byte) 3));
                    break;
                } else {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (g76Var != null) {
                        g76Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                u11 u11Var2 = (u11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                vd2 vd2Var2 = (vd2) obj3;
                g76 g76Var2 = (g76) obj2;
                hi1 hi1Var = (hi1) obj;
                String str4 = LaunchActivity.C1;
                if (u11Var2 != null) {
                    u11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof cp6) {
                    Q = ((cp6) Q).c0();
                }
                e eVar = Q;
                if (eVar != null) {
                    iwb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    fa6 fa6Var = new fa6(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    fa6Var.m1(hi1Var);
                    fa6Var.l1(tL_premium_boostsStatus2, !(eVar instanceof kw1) ? !((eVar instanceof bm3) && (tk3Var = ((bm3) eVar).H3) != null && tk3Var.getCurrentFragmetDialogId() == l2.longValue()) : ((kw1) eVar).a() != l2.longValue());
                    fa6Var.n1(l2.longValue());
                    fa6Var.X1 = vd2Var2;
                    eVar.showDialog(fa6Var);
                    if (g76Var2 != null) {
                        try {
                            g76Var2.run();
                            break;
                        } catch (Exception e) {
                            mf4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final nt7 nt7Var = (nt7) obj7;
                ic6 ic6Var = (ic6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                sx2 sx2Var = (sx2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                zs7 zs7Var = nt7Var.a;
                if (zs7Var.getParentActivity() != null) {
                    final TLRPC.UserFull Y1 = user != null ? nt7Var.a().Y1(user.id) : null;
                    wz5 L = wz5.L(zs7Var, ic6Var);
                    j2a j2aVar = new j2a(zs7Var.getParentActivity(), nt7Var.b);
                    L.p = new pn1(j2aVar, b3);
                    cg7 cg7Var = new cg7(nt7Var, user, str5, b3);
                    wz5 M = L.M();
                    M.b(R.drawable.ic_ab_back, kh6.M0(2131753741, null), new zo1(L, b4), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, kh6.M0(2131751675, null), new sj7(nt7Var, L, str5, (byte) 13), false);
                    M.b(R.drawable.menu_contact_existing, kh6.M0(2131754368, null), new o97(cg7Var, (byte) 19), false);
                    if (tL_contact == null && (user == null || !sx2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, kh6.M0(2131754370, null), new k20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, kh6.M0(2131748845, null), new sj7(nt7Var, str5, sx2Var, (byte) 14), false);
                        L.b(R.drawable.msg_calls_regular, kh6.M0(2131743107, null), new jt7(nt7Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, kh6.M0(2131751718, null), new jt7(nt7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, kh6.M0(2131747499, null));
                    } else {
                        spannableString = null;
                        final byte b5 = 0;
                        L.b(R.drawable.msg_discussion, kh6.M0(2131745265, null), new sk7(nt7Var, user, (byte) 13), false);
                        if (bkc.D(user)) {
                            b = 1;
                        } else {
                            L.b(R.drawable.msg_calls, kh6.M0(2131743106, null), new Runnable() { // from class: it7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    nt7 nt7Var2 = nt7Var;
                                    switch (b6) {
                                        case 0:
                                            zs7 zs7Var2 = nt7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            ptc.m(user, false, userFull != null && userFull.video_calls_available, zs7Var2.getParentActivity(), userFull, zs7Var2.getAccountInstance());
                                            break;
                                        default:
                                            zs7 zs7Var3 = nt7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            ptc.m(user, true, userFull2 != null && userFull2.video_calls_available, zs7Var3.getParentActivity(), userFull2, zs7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, kh6.M0(2131743196, null), new Runnable() { // from class: it7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b;
                                    nt7 nt7Var2 = nt7Var;
                                    switch (b6) {
                                        case 0:
                                            zs7 zs7Var2 = nt7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            ptc.m(user, false, userFull != null && userFull.video_calls_available, zs7Var2.getParentActivity(), userFull, zs7Var2.getAccountInstance());
                                            break;
                                        default:
                                            zs7 zs7Var3 = nt7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            ptc.m(user, true, userFull2 != null && userFull2.video_calls_available, zs7Var3.getParentActivity(), userFull2, zs7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, kh6.M0(2131743107, null), new jt7(nt7Var, str5, b5), false);
                        L.b(R.drawable.msg_copy, kh6.M0(2131751718, null), new jt7(nt7Var, str5, b), false);
                        L.k();
                        L.n(user, kh6.M0(2131743131, null), new sj7(nt7Var, j2aVar, user, (byte) 12));
                    }
                    if (characterStyle instanceof ygc) {
                        String url = ((ygc) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, dv7.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    nt7Var.h(j2aVar, L, ic6Var, characterStyle, spannableString2);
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
                ny7.a = null;
                if (!((boolean[]) obj6)[0]) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        ofVar.run();
                        break;
                    } else {
                        ny7.a = vy0Var;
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

    public /* synthetic */ aa5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
