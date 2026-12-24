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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tg5 implements kyc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ tg5(f81 f81Var, f81 f81Var2, xy7 xy7Var, h8c h8cVar, qn4 qn4Var, bh5 bh5Var) {
        this.a = (byte) 1;
        this.b = f81Var;
        this.c = f81Var2;
        this.e = xy7Var;
        this.d = h8cVar;
        this.f = qn4Var;
        this.g = bh5Var;
    }

    @Override // kyc
    public final void a(Object obj) {
        yo3 yo3Var;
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
                oz7 oz7Var = (oz7) obj4;
                h8c h8cVar = (h8c) obj3;
                x37 x37Var = (x37) obj2;
                String str = (String) obj;
                ((f81) obj7).setLoading(false);
                ((f81) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    d61.d0(str, oz7Var.H, h8cVar);
                    x37Var.run();
                    break;
                } else {
                    oz7Var.dismiss();
                    break;
                }
            case 1:
                f81 f81Var = (f81) obj6;
                xy7 xy7Var = (xy7) obj5;
                h8c h8cVar2 = (h8c) obj3;
                qn4 qn4Var = (qn4) obj4;
                bh5 bh5Var = (bh5) obj2;
                String str2 = (String) obj;
                ((f81) obj7).setLoading(false);
                f81Var.setLoading(false);
                if (str2 != null) {
                    d61.d0(str2, xy7Var.H, h8cVar2);
                    qn4Var.run();
                    f81Var.setEnabled((bh5Var.n || bh5Var.o) ? false : true);
                    break;
                } else {
                    xy7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                l31 l31Var = (l31) obj6;
                pc6 pc6Var = (pc6) obj5;
                bk1 bk1Var = (bk1) obj4;
                Long l = (Long) obj3;
                eg2 eg2Var = (eg2) obj2;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = (TL_stories.TL_premium_boostsStatus) obj;
                String str3 = LaunchActivity.J1;
                if (tL_premium_boostsStatus != null) {
                    bk1Var.b(l.longValue(), tL_premium_boostsStatus, new tg5(launchActivity, l31Var, l, tL_premium_boostsStatus, eg2Var, pc6Var, (byte) 3));
                    break;
                } else {
                    if (l31Var != null) {
                        l31Var.b();
                    }
                    if (pc6Var != null) {
                        pc6Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                l31 l31Var2 = (l31) obj6;
                Long l2 = (Long) obj5;
                TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus2 = (TL_stories.TL_premium_boostsStatus) obj4;
                eg2 eg2Var2 = (eg2) obj3;
                pc6 pc6Var2 = (pc6) obj2;
                ak1 ak1Var = (ak1) obj;
                String str4 = LaunchActivity.J1;
                if (l31Var2 != null) {
                    l31Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof sw6) {
                    R = ((sw6) R).j0();
                }
                e eVar = R;
                if (eVar != null) {
                    h8c resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().N0) {
                        resourceProvider = eVar.getLastStoryViewer().H;
                    }
                    rh6 rh6Var = new rh6(19, launchActivity2.S, resourceProvider, launchActivity2, eVar);
                    rh6Var.n1(ak1Var);
                    if (!(eVar instanceof yx1) ? !(!(eVar instanceof gq3) || (yo3Var = ((gq3) eVar).K3) == null || yo3Var.getCurrentFragmetDialogId() != l2.longValue()) : ((yx1) eVar).a() == l2.longValue()) {
                        z = true;
                    }
                    rh6Var.m1(tL_premium_boostsStatus2, z);
                    rh6Var.o1(l2.longValue());
                    rh6Var.a2 = eg2Var2;
                    eVar.showDialog(rh6Var);
                    if (pc6Var2 != null) {
                        try {
                            pc6Var2.run();
                            break;
                        } catch (Exception e) {
                            tk4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final r18 r18Var = (r18) obj7;
                vj6 vj6Var = (vj6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                j03 j03Var = (j03) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                c18 c18Var = r18Var.a;
                if (c18Var.getParentActivity() != null) {
                    final TLRPC.UserFull b22 = user != null ? r18Var.a().b2(user.id) : null;
                    g76 L = g76.L(c18Var, vj6Var);
                    qca qcaVar = new qca(c18Var.getParentActivity(), r18Var.b);
                    L.p = new fp1(qcaVar, b3);
                    n18 n18Var = new n18(r18Var, user, str5, z ? (byte) 1 : (byte) 0);
                    g76 M = L.M();
                    M.b(R.drawable.ic_ab_back, xo6.M0(2131753710, null), new yq1(L, z ? (byte) 1 : (byte) 0), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, xo6.M0(2131751640, null), new vn7(r18Var, L, str5, (byte) 20), false);
                    byte b4 = 26;
                    M.b(R.drawable.menu_contact_existing, xo6.M0(2131754368, null), new j57(n18Var, b4), false);
                    if (tL_contact == null && (user == null || !j03Var.j0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, xo6.M0(2131754370, null), new u30(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, xo6.M0(2131748746, null), new vn7(r18Var, str5, j03Var, (byte) 21), false);
                        L.b(R.drawable.msg_calls_regular, xo6.M0(2131742965, null), new m18(r18Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, xo6.M0(2131751683, null), new m18(r18Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, xo6.M0(2131747395, null));
                    } else {
                        spannableString = null;
                        L.b(R.drawable.msg_discussion, xo6.M0(2131745154, null), new ar7(r18Var, user, b4), false);
                        if (uwc.D(user)) {
                            b = 1;
                        } else {
                            CharSequence M0 = xo6.M0(2131742964, null);
                            final byte b5 = z ? (byte) 1 : (byte) 0;
                            L.b(R.drawable.msg_calls, M0, new Runnable() { // from class: l18
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    r18 r18Var2 = r18Var;
                                    switch (b6) {
                                        case 0:
                                            c18 c18Var2 = r18Var2.a;
                                            TLRPC.UserFull userFull = b22;
                                            d8d.m(user, false, userFull != null && userFull.video_calls_available, c18Var2.getParentActivity(), userFull, c18Var2.getAccountInstance());
                                            break;
                                        default:
                                            c18 c18Var3 = r18Var2.a;
                                            TLRPC.UserFull userFull2 = b22;
                                            d8d.m(user, true, userFull2 != null && userFull2.video_calls_available, c18Var3.getParentActivity(), userFull2, c18Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, xo6.M0(2131743054, null), new Runnable() { // from class: l18
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b;
                                    r18 r18Var2 = r18Var;
                                    switch (b6) {
                                        case 0:
                                            c18 c18Var2 = r18Var2.a;
                                            TLRPC.UserFull userFull = b22;
                                            d8d.m(user, false, userFull != null && userFull.video_calls_available, c18Var2.getParentActivity(), userFull, c18Var2.getAccountInstance());
                                            break;
                                        default:
                                            c18 c18Var3 = r18Var2.a;
                                            TLRPC.UserFull userFull2 = b22;
                                            d8d.m(user, true, userFull2 != null && userFull2.video_calls_available, c18Var3.getParentActivity(), userFull2, c18Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, xo6.M0(2131742965, null), new m18(r18Var, str5, z ? (byte) 1 : (byte) 0), false);
                        L.b(R.drawable.msg_copy, xo6.M0(2131751683, null), new m18(r18Var, str5, b), false);
                        L.k();
                        L.n(user, xo6.M0(2131742989, null), new vn7(r18Var, qcaVar, user, (byte) 19));
                    }
                    if (characterStyle instanceof ntc) {
                        String url = ((ntc) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, j38.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    r18Var.h(qcaVar, L, vj6Var, characterStyle, spannableString2);
                    break;
                }
                break;
            default:
                TL_wallet.inputTonConnectOauthSession[] inputtonconnectoauthsessionArr = (TL_wallet.inputTonConnectOauthSession[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                i01 i01Var = (i01) obj3;
                pg pgVar = (pg) obj2;
                TL_wallet.inputTonConnectOauthSession inputtonconnectoauthsession = (TL_wallet.inputTonConnectOauthSession) obj;
                ((i01[]) obj7)[0] = null;
                t68.a = null;
                if (!((boolean[]) obj6)[0]) {
                    inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        pgVar.run();
                        break;
                    } else {
                        t68.a = i01Var;
                        i01Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ tg5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
