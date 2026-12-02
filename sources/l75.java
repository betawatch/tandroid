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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l75 implements vhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ l75(o51 o51Var, o51 o51Var2, fo7 fo7Var, atb atbVar, tg4 tg4Var, t75 t75Var) {
        this.a = (byte) 1;
        this.b = o51Var;
        this.c = o51Var2;
        this.e = fo7Var;
        this.d = atbVar;
        this.f = tg4Var;
        this.g = t75Var;
    }

    @Override // vhc
    public final void a(Object obj) {
        qj3 qj3Var;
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
                wo7 wo7Var = (wo7) obj4;
                atb atbVar = (atb) obj3;
                rt6 rt6Var = (rt6) obj2;
                String str = (String) obj;
                ((o51) obj7).setLoading(false);
                ((o51) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    p31.d0(str, wo7Var.E, atbVar);
                    rt6Var.run();
                    break;
                } else {
                    wo7Var.dismiss();
                    break;
                }
            case 1:
                o51 o51Var = (o51) obj6;
                fo7 fo7Var = (fo7) obj5;
                atb atbVar2 = (atb) obj3;
                tg4 tg4Var = (tg4) obj4;
                t75 t75Var = (t75) obj2;
                String str2 = (String) obj;
                ((o51) obj7).setLoading(false);
                o51Var.setLoading(false);
                if (str2 != null) {
                    p31.d0(str2, fo7Var.E, atbVar2);
                    tg4Var.run();
                    o51Var.setEnabled((t75Var.n || t75Var.o) ? false : true);
                    break;
                } else {
                    fo7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                x01 x01Var = (x01) obj6;
                tj5 tj5Var = (tj5) obj5;
                lh1 lh1Var = (lh1) obj4;
                Long l = (Long) obj3;
                yc2 yc2Var = (yc2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus != null) {
                    lh1Var.b(l.longValue(), tL_premium_boostsStatus, new l75(launchActivity, x01Var, l, tL_premium_boostsStatus, yc2Var, tj5Var, (byte) 3));
                    break;
                } else {
                    if (x01Var != null) {
                        x01Var.b();
                    }
                    if (tj5Var != null) {
                        tj5Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                x01 x01Var2 = (x01) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                yc2 yc2Var2 = (yc2) obj3;
                tj5 tj5Var2 = (tj5) obj2;
                kh1 kh1Var = (kh1) obj;
                String str4 = LaunchActivity.C1;
                if (x01Var2 != null) {
                    x01Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof lm6) {
                    Q = ((lm6) Q).c0();
                }
                e eVar = Q;
                if (eVar != null) {
                    atb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    o76 o76Var = new o76(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    o76Var.m1(kh1Var);
                    if (!(eVar instanceof ov1) ? !(!(eVar instanceof yk3) || (qj3Var = ((yk3) eVar).H3) == null || qj3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((ov1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    o76Var.l1(tL_premium_boostsStatus2, z);
                    o76Var.n1(l2.longValue());
                    o76Var.X1 = yc2Var2;
                    eVar.showDialog(o76Var);
                    if (tj5Var2 != null) {
                        try {
                            tj5Var2.run();
                            break;
                        } catch (Exception e) {
                            zd4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final qq7 qq7Var = (qq7) obj7;
                t96 t96Var = (t96) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                pw2 pw2Var = (pw2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                hq7 hq7Var = qq7Var.a;
                if (hq7Var.getParentActivity() != null) {
                    final TLRPC.UserFull Y1 = user != null ? qq7Var.a().Y1(user.id) : null;
                    hx5 L = hx5.L(hq7Var, t96Var);
                    gz9 gz9Var = new gz9(hq7Var.getParentActivity(), qq7Var.b);
                    L.p = new rm1(gz9Var, b3);
                    mq7 mq7Var = new mq7(qq7Var, user, str5, z ? (byte) 1 : (byte) 0);
                    hx5 M = L.M();
                    M.b(R.drawable.ic_ab_back, ue6.M0(2131753741, null), new jo1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, ue6.M0(2131751674, null), new ah7(qq7Var, L, str5, (byte) 13), false);
                    M.b(R.drawable.menu_contact_existing, ue6.M0(2131754368, null), new ja7(mq7Var, (byte) 13), false);
                    if (tL_contact == null && (user == null || !pw2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, ue6.M0(2131754370, null), new m10(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, ue6.M0(2131748853, null), new ah7(qq7Var, str5, pw2Var, (byte) 14), false);
                        L.b(R.drawable.msg_calls_regular, ue6.M0(2131743161, null), new lq7(qq7Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, ue6.M0(2131751717, null), new lq7(qq7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, ue6.M0(2131747547, null));
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, ue6.M0(2131745316, null), new cp7(qq7Var, user, (byte) 4), false);
                        if (rgc.D(user)) {
                            b = 1;
                        } else {
                            CharSequence M0 = ue6.M0(2131743160, null);
                            final byte b4 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: kq7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    qq7 qq7Var2 = qq7Var;
                                    switch (b5) {
                                        case 0:
                                            hq7 hq7Var2 = qq7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            gqc.m(user, false, userFull != null && userFull.video_calls_available, hq7Var2.getParentActivity(), userFull, hq7Var2.getAccountInstance());
                                            break;
                                        default:
                                            hq7 hq7Var3 = qq7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            gqc.m(user, true, userFull2 != null && userFull2.video_calls_available, hq7Var3.getParentActivity(), userFull2, hq7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, ue6.M0(2131743250, null), new Runnable() { // from class: kq7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b;
                                    qq7 qq7Var2 = qq7Var;
                                    switch (b5) {
                                        case 0:
                                            hq7 hq7Var2 = qq7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            gqc.m(user, false, userFull != null && userFull.video_calls_available, hq7Var2.getParentActivity(), userFull, hq7Var2.getAccountInstance());
                                            break;
                                        default:
                                            hq7 hq7Var3 = qq7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            gqc.m(user, true, userFull2 != null && userFull2.video_calls_available, hq7Var3.getParentActivity(), userFull2, hq7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, ue6.M0(2131743161, null), new lq7(qq7Var, str5, z ? (byte) 1 : (byte) 0), false);
                        L.b(R.drawable.msg_copy, ue6.M0(2131751717, null), new lq7(qq7Var, str5, b), false);
                        L.k();
                        L.n(user, ue6.M0(2131743185, null), new ah7(qq7Var, gz9Var, user, (byte) 12));
                    }
                    if (characterStyle instanceof ndc) {
                        String url = ((ndc) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, or7.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    qq7Var.h(gz9Var, L, t96Var, characterStyle, spannableString2);
                    break;
                }
                break;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                yx0 yx0Var = (yx0) obj3;
                se seVar = (se) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((yx0[]) obj7)[0] = null;
                cv7.a = null;
                if (!((boolean[]) obj6)[0]) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        seVar.run();
                        break;
                    } else {
                        cv7.a = yx0Var;
                        yx0Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ l75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
