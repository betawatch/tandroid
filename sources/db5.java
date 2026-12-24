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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db5 implements cqc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ db5(l61 l61Var, l61 l61Var2, ls7 ls7Var, k0c k0cVar, ui4 ui4Var, lb5 lb5Var) {
        this.a = (byte) 1;
        this.b = l61Var;
        this.c = l61Var2;
        this.e = ls7Var;
        this.d = k0cVar;
        this.f = ui4Var;
        this.g = lb5Var;
    }

    @Override // cqc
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
                ct7 ct7Var = (ct7) obj4;
                k0c k0cVar = (k0c) obj3;
                vx6 vx6Var = (vx6) obj2;
                String str = (String) obj;
                ((l61) obj7).setLoading(false);
                ((l61) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    j41.d0(str, ct7Var.E, k0cVar);
                    vx6Var.run();
                    break;
                } else {
                    ct7Var.dismiss();
                    break;
                }
            case 1:
                l61 l61Var = (l61) obj6;
                ls7 ls7Var = (ls7) obj5;
                k0c k0cVar2 = (k0c) obj3;
                ui4 ui4Var = (ui4) obj4;
                lb5 lb5Var = (lb5) obj2;
                String str2 = (String) obj;
                ((l61) obj7).setLoading(false);
                l61Var.setLoading(false);
                if (str2 != null) {
                    j41.d0(str2, ls7Var.E, k0cVar2);
                    ui4Var.run();
                    l61Var.setEnabled((lb5Var.n || lb5Var.o) ? false : true);
                    break;
                } else {
                    ls7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                r11 r11Var = (r11) obj6;
                n86 n86Var = (n86) obj5;
                gi1 gi1Var = (gi1) obj4;
                Long l = (Long) obj3;
                yd2 yd2Var = (yd2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.G1;
                if (tL_premium_boostsStatus != null) {
                    gi1Var.b(l.longValue(), tL_premium_boostsStatus, new db5(launchActivity, r11Var, l, tL_premium_boostsStatus, yd2Var, n86Var, (byte) 3));
                    break;
                } else {
                    if (r11Var != null) {
                        r11Var.b();
                    }
                    if (n86Var != null) {
                        n86Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                r11 r11Var2 = (r11) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                yd2 yd2Var2 = (yd2) obj3;
                n86 n86Var2 = (n86) obj2;
                fi1 fi1Var = (fi1) obj;
                String str4 = LaunchActivity.G1;
                if (r11Var2 != null) {
                    r11Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof qq6) {
                    R = ((qq6) R).c0();
                }
                e eVar = R;
                if (eVar != null) {
                    k0c resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().K0) {
                        resourceProvider = eVar.getLastStoryViewer().E;
                    }
                    qb6 qb6Var = new qb6(19, launchActivity2.P, resourceProvider, launchActivity2, eVar);
                    qb6Var.n1(fi1Var);
                    if (!(eVar instanceof zv1) ? !(!(eVar instanceof om3) || (fl3Var = ((om3) eVar).H3) == null || fl3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((zv1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    qb6Var.m1(tL_premium_boostsStatus2, z);
                    qb6Var.o1(l2.longValue());
                    qb6Var.X1 = yd2Var2;
                    eVar.showDialog(qb6Var);
                    if (n86Var2 != null) {
                        try {
                            n86Var2.run();
                            break;
                        } catch (Exception e) {
                            zf4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final hv7 hv7Var = (hv7) obj7;
                ud6 ud6Var = (ud6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                yx2 yx2Var = (yx2) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                su7 su7Var = hv7Var.a;
                if (su7Var.getParentActivity() != null) {
                    final TLRPC.UserFull a2 = user != null ? hv7Var.a().a2(user.id) : null;
                    g16 L = g16.L(su7Var, ud6Var);
                    g5a g5aVar = new g5a(su7Var.getParentActivity(), hv7Var.b);
                    L.p = new in1(g5aVar, b3);
                    dv7 dv7Var = new dv7(hv7Var, user, str5, z ? (byte) 1 : (byte) 0);
                    g16 M = L.M();
                    M.b(R.drawable.ic_ab_back, wi6.M0(2131753742, null), new mo1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, wi6.M0(2131751673, null), new ki7((Object) hv7Var, (Object) L, (Object) str5, (byte) 19), false);
                    M.b(R.drawable.menu_contact_existing, wi6.M0(2131754368, null), new hb7(dv7Var, (byte) 18), false);
                    if (tL_contact == null && (user == null || !yx2Var.g0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, wi6.M0(2131754370, null), new j20(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, wi6.M0(2131748779, null), new ki7((Object) hv7Var, (Object) str5, (Object) yx2Var, (byte) 20), false);
                        L.b(R.drawable.msg_calls_regular, wi6.M0(2131742996, null), new cv7(hv7Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, wi6.M0(2131751716, null), new cv7(hv7Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, wi6.M0(2131747426, null));
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, wi6.M0(2131745185, null), new im7(hv7Var, user, (byte) 16), false);
                        if (moc.D(user)) {
                            b = 1;
                        } else {
                            CharSequence M0 = wi6.M0(2131742995, null);
                            final byte b4 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: bv7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    hv7 hv7Var2 = hv7Var;
                                    switch (b5) {
                                        case 0:
                                            su7 su7Var2 = hv7Var2.a;
                                            TLRPC.UserFull userFull = a2;
                                            syc.m(user, false, userFull != null && userFull.video_calls_available, su7Var2.getParentActivity(), userFull, su7Var2.getAccountInstance());
                                            break;
                                        default:
                                            su7 su7Var3 = hv7Var2.a;
                                            TLRPC.UserFull userFull2 = a2;
                                            syc.m(user, true, userFull2 != null && userFull2.video_calls_available, su7Var3.getParentActivity(), userFull2, su7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, wi6.M0(2131743085, null), new Runnable() { // from class: bv7
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b;
                                    hv7 hv7Var2 = hv7Var;
                                    switch (b5) {
                                        case 0:
                                            su7 su7Var2 = hv7Var2.a;
                                            TLRPC.UserFull userFull = a2;
                                            syc.m(user, false, userFull != null && userFull.video_calls_available, su7Var2.getParentActivity(), userFull, su7Var2.getAccountInstance());
                                            break;
                                        default:
                                            su7 su7Var3 = hv7Var2.a;
                                            TLRPC.UserFull userFull2 = a2;
                                            syc.m(user, true, userFull2 != null && userFull2.video_calls_available, su7Var3.getParentActivity(), userFull2, su7Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, wi6.M0(2131742996, null), new cv7(hv7Var, str5, z ? (byte) 1 : (byte) 0), false);
                        L.b(R.drawable.msg_copy, wi6.M0(2131751716, null), new cv7(hv7Var, str5, b), false);
                        L.k();
                        L.n(user, wi6.M0(2131743020, null), new ki7((Object) hv7Var, (Object) g5aVar, (Object) user, (byte) 18));
                    }
                    if (characterStyle instanceof elc) {
                        String url = ((elc) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, xw7.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    hv7Var.h(g5aVar, L, ud6Var, characterStyle, spannableString2);
                    break;
                }
                break;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                ry0 ry0Var = (ry0) obj3;
                of ofVar = (of) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((ry0[]) obj7)[0] = null;
                h08.a = null;
                if (!((boolean[]) obj6)[0]) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        ofVar.run();
                        break;
                    } else {
                        h08.a = ry0Var;
                        ry0Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ db5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
