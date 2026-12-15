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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa5 implements xmc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ sa5(o61 o61Var, o61 o61Var2, gr7 gr7Var, yxb yxbVar, oj4 oj4Var, ab5 ab5Var) {
        this.a = (byte) 1;
        this.b = o61Var;
        this.c = o61Var2;
        this.e = gr7Var;
        this.d = yxbVar;
        this.f = oj4Var;
        this.g = ab5Var;
    }

    @Override // xmc
    public final void a(Object obj) {
        gl3 gl3Var;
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
                xr7 xr7Var = (xr7) obj4;
                yxb yxbVar = (yxb) obj3;
                tw6 tw6Var = (tw6) obj2;
                String str = (String) obj;
                ((o61) obj7).setLoading(false);
                ((o61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    m41.d0(str, xr7Var.E, yxbVar);
                    tw6Var.run();
                    break;
                } else {
                    xr7Var.dismiss();
                    break;
                }
            case 1:
                o61 o61Var = (o61) obj6;
                gr7 gr7Var = (gr7) obj5;
                yxb yxbVar2 = (yxb) obj3;
                oj4 oj4Var = (oj4) obj4;
                ab5 ab5Var = (ab5) obj2;
                String str2 = (String) obj;
                ((o61) obj7).setLoading(false);
                o61Var.setLoading(false);
                if (str2 != null) {
                    m41.d0(str2, gr7Var.E, yxbVar2);
                    oj4Var.run();
                    o61Var.setEnabled((ab5Var.n || ab5Var.o) ? false : true);
                    break;
                } else {
                    gr7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                u11 u11Var = (u11) obj6;
                z76 z76Var = (z76) obj5;
                ji1 ji1Var = (ji1) obj4;
                Long l = (Long) obj3;
                yd2 yd2Var = (yd2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.D1;
                if (tL_premium_boostsStatus != null) {
                    ji1Var.b(l.longValue(), tL_premium_boostsStatus, new sa5(launchActivity, u11Var, l, tL_premium_boostsStatus, yd2Var, z76Var, (byte) 3));
                    break;
                } else {
                    if (u11Var != null) {
                        u11Var.b();
                    }
                    if (z76Var != null) {
                        z76Var.run();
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
                z76 z76Var2 = (z76) obj2;
                ii1 ii1Var = (ii1) obj;
                String str4 = LaunchActivity.D1;
                if (u11Var2 != null) {
                    u11Var2.b();
                }
                e Q = LaunchActivity.Q();
                if (Q instanceof yp6) {
                    Q = ((yp6) Q).d0();
                }
                e eVar = Q;
                if (eVar != null) {
                    yxb resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    bb6 bb6Var = new bb6(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    bb6Var.m1(ii1Var);
                    if (!(eVar instanceof gw1) ? !(!(eVar instanceof om3) || (gl3Var = ((om3) eVar).H3) == null || gl3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((gw1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    bb6Var.l1(tL_premium_boostsStatus2, z);
                    bb6Var.n1(l2.longValue());
                    bb6Var.X1 = yd2Var2;
                    eVar.showDialog(bb6Var);
                    if (z76Var2 != null) {
                        try {
                            z76Var2.run();
                            break;
                        } catch (Exception e) {
                            bg4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final bu7 bu7Var = (bu7) obj7;
                fd6 fd6Var = (fd6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                by2 by2Var = (by2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                mt7 mt7Var = bu7Var.a;
                if (mt7Var.getParentActivity() != null) {
                    final TLRPC.UserFull Y1 = user != null ? bu7Var.a().Y1(user.id) : null;
                    s06 L = s06.L(mt7Var, fd6Var);
                    j3a j3aVar = new j3a(mt7Var.getParentActivity(), bu7Var.b);
                    L.p = new ln1(j3aVar, b3);
                    xt7 xt7Var = new xt7(bu7Var, user, str5, z ? (byte) 1 : (byte) 0);
                    s06 M = L.M();
                    M.b(R.drawable.ic_ab_back, hi6.M0(2131753742, null), new uo1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, hi6.M0(2131751676, null), new fj7(bu7Var, L, str5, (byte) 15), false);
                    M.b(R.drawable.menu_contact_existing, hi6.M0(2131754368, null), new ca7(xt7Var, (byte) 18), false);
                    if (tL_contact == null && (user == null || !by2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, hi6.M0(2131754370, null), new j20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, hi6.M0(2131748828, null), new fj7(bu7Var, str5, by2Var, (byte) 16), false);
                        L.b(R.drawable.msg_calls_regular, hi6.M0(2131743077, null), new wt7(bu7Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, hi6.M0(2131751719, null), new wt7(bu7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, hi6.M0(2131747475, null));
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, hi6.M0(2131745235, null), new fl7(bu7Var, user, (byte) 13), false);
                        if (rlc.D(user)) {
                            b = 1;
                        } else {
                            CharSequence M0 = hi6.M0(2131743076, null);
                            final byte b4 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: vt7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    bu7 bu7Var2 = bu7Var;
                                    switch (b5) {
                                        case 0:
                                            mt7 mt7Var2 = bu7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            hvc.m(user, false, userFull != null && userFull.video_calls_available, mt7Var2.getParentActivity(), userFull, mt7Var2.getAccountInstance());
                                            break;
                                        default:
                                            mt7 mt7Var3 = bu7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            hvc.m(user, true, userFull2 != null && userFull2.video_calls_available, mt7Var3.getParentActivity(), userFull2, mt7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, hi6.M0(2131743166, null), new Runnable() { // from class: vt7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b;
                                    bu7 bu7Var2 = bu7Var;
                                    switch (b5) {
                                        case 0:
                                            mt7 mt7Var2 = bu7Var2.a;
                                            TLRPC.UserFull userFull = Y1;
                                            hvc.m(user, false, userFull != null && userFull.video_calls_available, mt7Var2.getParentActivity(), userFull, mt7Var2.getAccountInstance());
                                            break;
                                        default:
                                            mt7 mt7Var3 = bu7Var2.a;
                                            TLRPC.UserFull userFull2 = Y1;
                                            hvc.m(user, true, userFull2 != null && userFull2.video_calls_available, mt7Var3.getParentActivity(), userFull2, mt7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, hi6.M0(2131743077, null), new wt7(bu7Var, str5, z ? (byte) 1 : (byte) 0), false);
                        L.b(R.drawable.msg_copy, hi6.M0(2131751719, null), new wt7(bu7Var, str5, b), false);
                        L.k();
                        L.n(user, hi6.M0(2131743101, null), new fj7(bu7Var, j3aVar, user, (byte) 14));
                    }
                    if (characterStyle instanceof mic) {
                        String url = ((mic) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, rv7.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    bu7Var.h(j3aVar, L, fd6Var, characterStyle, spannableString2);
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
                az7.a = null;
                if (!((boolean[]) obj6)[0]) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        ofVar.run();
                        break;
                    } else {
                        az7.a = vy0Var;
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

    public /* synthetic */ sa5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
