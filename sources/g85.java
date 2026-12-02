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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g85 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ g85(a61 a61Var, a61 a61Var2, vo7 vo7Var, stb stbVar, ph4 ph4Var, o85 o85Var) {
        this.a = (byte) 1;
        this.b = a61Var;
        this.c = a61Var2;
        this.e = vo7Var;
        this.d = stbVar;
        this.f = ph4Var;
        this.g = o85Var;
    }

    @Override // qic
    public final void a(Object obj) {
        jk3 jk3Var;
        SpannableString spannableString;
        final byte b;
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
                mp7 mp7Var = (mp7) obj4;
                stb stbVar = (stb) obj3;
                lu6 lu6Var = (lu6) obj2;
                String str = (String) obj;
                ((a61) obj7).setLoading(false);
                ((a61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    b41.d0(str, mp7Var.E, stbVar);
                    lu6Var.run();
                    break;
                } else {
                    mp7Var.dismiss();
                    break;
                }
            case 1:
                a61 a61Var = (a61) obj6;
                vo7 vo7Var = (vo7) obj5;
                stb stbVar2 = (stb) obj3;
                ph4 ph4Var = (ph4) obj4;
                o85 o85Var = (o85) obj2;
                String str2 = (String) obj;
                ((a61) obj7).setLoading(false);
                a61Var.setLoading(false);
                if (str2 != null) {
                    b41.d0(str2, vo7Var.E, stbVar2);
                    ph4Var.run();
                    a61Var.setEnabled((o85Var.n || o85Var.o) ? false : true);
                    break;
                } else {
                    vo7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                j11 j11Var = (j11) obj6;
                ok5 ok5Var = (ok5) obj5;
                yh1 yh1Var = (yh1) obj4;
                Long l = (Long) obj3;
                ld2 ld2Var = (ld2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus != null) {
                    yh1Var.b(l.longValue(), tL_premium_boostsStatus, new g85(launchActivity, j11Var, l, tL_premium_boostsStatus, ld2Var, ok5Var, (byte) 3));
                    break;
                } else {
                    if (j11Var != null) {
                        j11Var.b();
                    }
                    if (ok5Var != null) {
                        ok5Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                j11 j11Var2 = (j11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                ld2 ld2Var2 = (ld2) obj3;
                ok5 ok5Var2 = (ok5) obj2;
                xh1 xh1Var = (xh1) obj;
                String str4 = LaunchActivity.C1;
                if (j11Var2 != null) {
                    j11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof fn6) {
                    Q = ((fn6) Q).c0();
                }
                e eVar = Q;
                if (eVar != null) {
                    stb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    j86 j86Var = new j86(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    j86Var.m1(xh1Var);
                    if (!(eVar instanceof bw1) ? !(!(eVar instanceof rl3) || (jk3Var = ((rl3) eVar).H3) == null || jk3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((bw1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    j86Var.l1(tL_premium_boostsStatus2, z);
                    j86Var.n1(l2.longValue());
                    j86Var.X1 = ld2Var2;
                    eVar.showDialog(j86Var);
                    if (ok5Var2 != null) {
                        try {
                            ok5Var2.run();
                            break;
                        } catch (Exception e) {
                            ve4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final gr7 gr7Var = (gr7) obj7;
                na6 na6Var = (na6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                ix2 ix2Var = (ix2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                xq7 xq7Var = gr7Var.a;
                if (xq7Var.getParentActivity() != null) {
                    final TLRPC.UserFull Y1 = user != null ? gr7Var.a().Y1(user.id) : null;
                    cy5 L = cy5.L(xq7Var, na6Var);
                    wz9 wz9Var = new wz9(xq7Var.getParentActivity(), gr7Var.b);
                    L.p = new en1(wz9Var, b3);
                    cr7 cr7Var = new cr7(gr7Var, user, str5, z ? (byte) 1 : (byte) 0);
                    cy5 M = L.M();
                    M.b(R.drawable.ic_ab_back, pf6.M0(2131753741, null), new wo1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, pf6.M0(2131751674, null), new uh7(gr7Var, L, str5, (byte) 13), false);
                    M.b(R.drawable.menu_contact_existing, pf6.M0(2131754368, null), new of7(cr7Var, (byte) 12), false);
                    if (tL_contact == null && (user == null || !ix2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, pf6.M0(2131754370, null), new z10(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        L.b(R.drawable.menu_invit_telegram, pf6.M0(2131748853, null), new uh7(gr7Var, str5, ix2Var, (byte) 14), false);
                        L.b(R.drawable.msg_calls_regular, pf6.M0(2131743160, null), new br7(gr7Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, pf6.M0(2131751717, null), new br7(gr7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, pf6.M0(2131747547, null));
                        spannableString = null;
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, pf6.M0(2131745316, null), new sp7(gr7Var, user, (byte) 4), false);
                        if (mhc.D(user)) {
                            b = 1;
                        } else {
                            CharSequence M0 = pf6.M0(2131743159, null);
                            final byte b4 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: ar7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    gr7 gr7Var2 = gr7Var;
                                    switch (b5) {
                                        case 0:
                                            xq7 xq7Var2 = gr7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            brc.m(user, false, userFull != null && userFull.video_calls_available, xq7Var2.getParentActivity(), userFull, xq7Var2.getAccountInstance());
                                            break;
                                        default:
                                            xq7 xq7Var3 = gr7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            brc.m(user, true, userFull2 != null && userFull2.video_calls_available, xq7Var3.getParentActivity(), userFull2, xq7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, pf6.M0(2131743249, null), new Runnable() { // from class: ar7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b;
                                    gr7 gr7Var2 = gr7Var;
                                    switch (b5) {
                                        case 0:
                                            xq7 xq7Var2 = gr7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            brc.m(user, false, userFull != null && userFull.video_calls_available, xq7Var2.getParentActivity(), userFull, xq7Var2.getAccountInstance());
                                            break;
                                        default:
                                            xq7 xq7Var3 = gr7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            brc.m(user, true, userFull2 != null && userFull2.video_calls_available, xq7Var3.getParentActivity(), userFull2, xq7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, pf6.M0(2131743160, null), new br7(gr7Var, str5, z ? (byte) 1 : (byte) 0), false);
                        L.b(R.drawable.msg_copy, pf6.M0(2131751717, null), new br7(gr7Var, str5, b), false);
                        L.k();
                        L.n(user, pf6.M0(2131743184, null), new uh7(gr7Var, wz9Var, user, (byte) 12));
                    }
                    if (characterStyle instanceof iec) {
                        String url = ((iec) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, es7.h3).concat("…");
                        }
                        spannableString = new SpannableString(trim);
                        spannableString.setSpan(characterStyle, 0, spannableString.length(), 33);
                    }
                    gr7Var.h(wz9Var, L, na6Var, characterStyle, spannableString);
                    break;
                }
                break;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                ky0 ky0Var = (ky0) obj3;
                af afVar = (af) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((ky0[]) obj7)[0] = null;
                sv7.a = null;
                if (!((boolean[]) obj6)[0]) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        afVar.run();
                        break;
                    } else {
                        sv7.a = ky0Var;
                        ky0Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ g85(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
