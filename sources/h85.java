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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h85 implements qic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ h85(b61 b61Var, b61 b61Var2, vo7 vo7Var, stb stbVar, ph4 ph4Var, p85 p85Var) {
        this.a = (byte) 1;
        this.b = b61Var;
        this.c = b61Var2;
        this.e = vo7Var;
        this.d = stbVar;
        this.f = ph4Var;
        this.g = p85Var;
    }

    @Override // qic
    public final void a(Object obj) {
        kk3 kk3Var;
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
                mu6 mu6Var = (mu6) obj2;
                String str = (String) obj;
                ((b61) obj7).setLoading(false);
                ((b61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    c41.d0(str, mp7Var.E, stbVar);
                    mu6Var.run();
                    break;
                } else {
                    mp7Var.dismiss();
                    break;
                }
            case 1:
                b61 b61Var = (b61) obj6;
                vo7 vo7Var = (vo7) obj5;
                stb stbVar2 = (stb) obj3;
                ph4 ph4Var = (ph4) obj4;
                p85 p85Var = (p85) obj2;
                String str2 = (String) obj;
                ((b61) obj7).setLoading(false);
                b61Var.setLoading(false);
                if (str2 != null) {
                    c41.d0(str2, vo7Var.E, stbVar2);
                    ph4Var.run();
                    b61Var.setEnabled((p85Var.n || p85Var.o) ? false : true);
                    break;
                } else {
                    vo7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                k11 k11Var = (k11) obj6;
                pk5 pk5Var = (pk5) obj5;
                zh1 zh1Var = (zh1) obj4;
                Long l = (Long) obj3;
                md2 md2Var = (md2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.C1;
                if (tL_premium_boostsStatus != null) {
                    zh1Var.b(l.longValue(), tL_premium_boostsStatus, new h85(launchActivity, k11Var, l, tL_premium_boostsStatus, md2Var, pk5Var, (byte) 3));
                    break;
                } else {
                    if (k11Var != null) {
                        k11Var.b();
                    }
                    if (pk5Var != null) {
                        pk5Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                k11 k11Var2 = (k11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                md2 md2Var2 = (md2) obj3;
                pk5 pk5Var2 = (pk5) obj2;
                yh1 yh1Var = (yh1) obj;
                String str4 = LaunchActivity.C1;
                if (k11Var2 != null) {
                    k11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof gn6) {
                    Q = ((gn6) Q).c0();
                }
                e eVar = Q;
                if (eVar != null) {
                    stb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    k86 k86Var = new k86(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    k86Var.m1(yh1Var);
                    if (!(eVar instanceof cw1) ? !(!(eVar instanceof sl3) || (kk3Var = ((sl3) eVar).H3) == null || kk3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((cw1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    k86Var.l1(tL_premium_boostsStatus2, z);
                    k86Var.n1(l2.longValue());
                    k86Var.X1 = md2Var2;
                    eVar.showDialog(k86Var);
                    if (pk5Var2 != null) {
                        try {
                            pk5Var2.run();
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
                oa6 oa6Var = (oa6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                jx2 jx2Var = (jx2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                xq7 xq7Var = gr7Var.a;
                if (xq7Var.getParentActivity() != null) {
                    final TLRPC.UserFull Y1 = user != null ? gr7Var.a().Y1(user.id) : null;
                    dy5 L = dy5.L(xq7Var, oa6Var);
                    wz9 wz9Var = new wz9(xq7Var.getParentActivity(), gr7Var.b);
                    L.p = new fn1(wz9Var, b3);
                    cr7 cr7Var = new cr7(gr7Var, user, str5, z ? (byte) 1 : (byte) 0);
                    dy5 M = L.M();
                    M.b(R.drawable.ic_ab_back, qf6.M0(2131753741, null), new jo1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, qf6.M0(2131751674, null), new vh7(gr7Var, L, str5, (byte) 13), false);
                    M.b(R.drawable.menu_contact_existing, qf6.M0(2131754368, null), new pf7(cr7Var, (byte) 12), false);
                    if (tL_contact == null && (user == null || !jx2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, qf6.M0(2131754370, null), new a20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        L.b(R.drawable.menu_invit_telegram, qf6.M0(2131748853, null), new vh7(gr7Var, str5, jx2Var, (byte) 14), false);
                        L.b(R.drawable.msg_calls_regular, qf6.M0(2131743157, null), new br7(gr7Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, qf6.M0(2131751717, null), new br7(gr7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, qf6.M0(2131747547, null));
                        spannableString = null;
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, qf6.M0(2131745313, null), new sp7(gr7Var, user, (byte) 4), false);
                        if (mhc.D(user)) {
                            b = 1;
                        } else {
                            CharSequence M0 = qf6.M0(2131743156, null);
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
                            L.b(R.drawable.msg_videocall, qf6.M0(2131743246, null), new Runnable() { // from class: ar7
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
                        L.b(R.drawable.msg_calls_regular, qf6.M0(2131743157, null), new br7(gr7Var, str5, z ? (byte) 1 : (byte) 0), false);
                        L.b(R.drawable.msg_copy, qf6.M0(2131751717, null), new br7(gr7Var, str5, b), false);
                        L.k();
                        L.n(user, qf6.M0(2131743181, null), new vh7(gr7Var, wz9Var, user, (byte) 12));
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
                    gr7Var.h(wz9Var, L, oa6Var, characterStyle, spannableString);
                    break;
                }
                break;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                ly0 ly0Var = (ly0) obj3;
                bf bfVar = (bf) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((ly0[]) obj7)[0] = null;
                sv7.a = null;
                if (!((boolean[]) obj6)[0]) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        bfVar.run();
                        break;
                    } else {
                        sv7.a = ly0Var;
                        ly0Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ h85(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
