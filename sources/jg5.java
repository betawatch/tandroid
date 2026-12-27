// default package

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.widget.ImageView;
import java.util.Arrays;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jg5 implements ege {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ jg5(y71 y71Var, y71 y71Var2, gy7 gy7Var, bqd bqdVar, in4 in4Var, rg5 rg5Var) {
        this.a = (byte) 1;
        this.b = y71Var;
        this.c = y71Var2;
        this.e = gy7Var;
        this.d = bqdVar;
        this.f = in4Var;
        this.g = rg5Var;
    }

    @Override // ege
    public final void a(Object obj) {
        qo3 qo3Var;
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
                xy7 xy7Var = (xy7) obj4;
                bqd bqdVar = (bqd) obj3;
                c37 c37Var = (c37) obj2;
                String str = (String) obj;
                ((y71) obj7).setLoading(false);
                ((y71) obj6).setEnabled(true);
                ((ImageView) obj5).setEnabled(true);
                if (str != null) {
                    w51.d0(str, xy7Var.H, bqdVar);
                    c37Var.run();
                    break;
                } else {
                    xy7Var.dismiss();
                    break;
                }
            case 1:
                y71 y71Var = (y71) obj6;
                gy7 gy7Var = (gy7) obj5;
                bqd bqdVar2 = (bqd) obj3;
                in4 in4Var = (in4) obj4;
                rg5 rg5Var = (rg5) obj2;
                String str2 = (String) obj;
                ((y71) obj7).setLoading(false);
                y71Var.setLoading(false);
                if (str2 != null) {
                    w51.d0(str2, gy7Var.H, bqdVar2);
                    in4Var.run();
                    y71Var.setEnabled((rg5Var.n || rg5Var.o) ? false : true);
                    break;
                } else {
                    gy7Var.dismiss();
                    break;
                }
                break;
            case 2:
                LaunchActivity launchActivity = (LaunchActivity) obj7;
                e31 e31Var = (e31) obj6;
                fc6 fc6Var = (fc6) obj5;
                uj1 uj1Var = (uj1) obj4;
                Long l = (Long) obj3;
                vf2 vf2Var = (vf2) obj2;
                goc gocVar = (goc) obj;
                String str3 = LaunchActivity.I1;
                if (gocVar != null) {
                    uj1Var.b(l.longValue(), gocVar, new jg5(launchActivity, e31Var, l, gocVar, vf2Var, fc6Var, (byte) 3));
                    break;
                } else {
                    if (e31Var != null) {
                        e31Var.b();
                    }
                    if (fc6Var != null) {
                        fc6Var.run();
                        break;
                    }
                }
                break;
            case 3:
                LaunchActivity launchActivity2 = (LaunchActivity) obj7;
                e31 e31Var2 = (e31) obj6;
                Long l2 = (Long) obj5;
                goc gocVar2 = (goc) obj4;
                vf2 vf2Var2 = (vf2) obj3;
                fc6 fc6Var2 = (fc6) obj2;
                tj1 tj1Var = (tj1) obj;
                String str4 = LaunchActivity.I1;
                if (e31Var2 != null) {
                    e31Var2.b();
                }
                e R = LaunchActivity.R();
                if (R instanceof jw6) {
                    R = ((jw6) R).k0();
                }
                e eVar = R;
                if (eVar != null) {
                    bqd resourceProvider = eVar.getResourceProvider();
                    if (eVar.getLastStoryViewer() != null && eVar.getLastStoryViewer().N0) {
                        resourceProvider = eVar.getLastStoryViewer().H;
                    }
                    ih6 ih6Var = new ih6(19, launchActivity2.S, resourceProvider, launchActivity2, eVar);
                    ih6Var.n1(tj1Var);
                    ih6Var.m1(gocVar2, !(eVar instanceof qx1) ? !((eVar instanceof yp3) && (qo3Var = ((yp3) eVar).K3) != null && qo3Var.getCurrentFragmetDialogId() == l2.longValue()) : ((qx1) eVar).a() != l2.longValue());
                    ih6Var.o1(l2.longValue());
                    ih6Var.a2 = vf2Var2;
                    eVar.showDialog(ih6Var);
                    if (fc6Var2 != null) {
                        try {
                            fc6Var2.run();
                            break;
                        } catch (Exception e) {
                            lk4.g(e, true);
                            return;
                        }
                    }
                }
                break;
            case 4:
                final y08 y08Var = (y08) obj7;
                nj6 nj6Var = (nj6) obj6;
                String str5 = (String) obj5;
                TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) obj4;
                a03 a03Var = (a03) obj3;
                CharacterStyle characterStyle = (CharacterStyle) obj2;
                final TLRPC.User user = (TLRPC.User) obj;
                k08 k08Var = y08Var.a;
                if (k08Var.getParentActivity() != null) {
                    final TLRPC.UserFull c2 = user != null ? y08Var.a().c2(user.id) : null;
                    w66 L = w66.L(k08Var, nj6Var);
                    jba jbaVar = new jba(k08Var.getParentActivity(), y08Var.b);
                    L.p = new yo1(jbaVar, b3);
                    xm7 xm7Var = new xm7(y08Var, user, str5, b3);
                    w66 M = L.M();
                    M.b(R.drawable.ic_ab_back, oo6.M0(2131753710, null), new rq1(L, b4), false);
                    M.k();
                    M.b(R.drawable.msg_addbot, oo6.M0(2131751640, null), new cn7(y08Var, L, str5, (byte) 20), false);
                    M.b(R.drawable.menu_contact_existing, oo6.M0(2131754368, null), new o47(xm7Var, (byte) 26), false);
                    if (tL_contact == null && (user == null || !a03Var.j0.containsKey(Long.valueOf(user.id)))) {
                        L.b(R.drawable.msg_contact_add, oo6.M0(2131754370, null), new s30(L, M, (byte) 7), false);
                        L.k();
                    }
                    if (user == null) {
                        spannableString = null;
                        L.b(R.drawable.menu_invit_telegram, oo6.M0(2131748749, null), new cn7(y08Var, str5, a03Var, (byte) 21), false);
                        L.b(R.drawable.msg_calls_regular, oo6.M0(2131742968, null), new u08(y08Var, str5, (byte) 2), false);
                        L.b(R.drawable.msg_copy, oo6.M0(2131751683, null), new u08(y08Var, str5, (byte) 3), false);
                        L.k();
                        L.p(13, -1, oo6.M0(2131747398, null));
                    } else {
                        spannableString = null;
                        final byte b5 = 0;
                        L.b(R.drawable.msg_discussion, oo6.M0(2131745157, null), new qq7(y08Var, user, (byte) 25), false);
                        if (nee.D(user)) {
                            b = 1;
                        } else {
                            L.b(R.drawable.msg_calls, oo6.M0(2131742967, null), new Runnable() { // from class: t08
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b5;
                                    y08 y08Var2 = y08Var;
                                    switch (b6) {
                                        case 0:
                                            k08 k08Var2 = y08Var2.a;
                                            TLRPC.UserFull userFull = c2;
                                            wpe.m(user, false, userFull != null && userFull.video_calls_available, k08Var2.getParentActivity(), userFull, k08Var2.getAccountInstance());
                                            break;
                                        default:
                                            k08 k08Var3 = y08Var2.a;
                                            TLRPC.UserFull userFull2 = c2;
                                            wpe.m(user, true, userFull2 != null && userFull2.video_calls_available, k08Var3.getParentActivity(), userFull2, k08Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                            b = 1;
                            L.b(R.drawable.msg_videocall, oo6.M0(2131743057, null), new Runnable() { // from class: t08
                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b6 = b;
                                    y08 y08Var2 = y08Var;
                                    switch (b6) {
                                        case 0:
                                            k08 k08Var2 = y08Var2.a;
                                            TLRPC.UserFull userFull = c2;
                                            wpe.m(user, false, userFull != null && userFull.video_calls_available, k08Var2.getParentActivity(), userFull, k08Var2.getAccountInstance());
                                            break;
                                        default:
                                            k08 k08Var3 = y08Var2.a;
                                            TLRPC.UserFull userFull2 = c2;
                                            wpe.m(user, true, userFull2 != null && userFull2.video_calls_available, k08Var3.getParentActivity(), userFull2, k08Var3.getAccountInstance());
                                            break;
                                    }
                                }
                            }, false);
                        }
                        L.b(R.drawable.msg_calls_regular, oo6.M0(2131742968, null), new u08(y08Var, str5, b5), false);
                        L.b(R.drawable.msg_copy, oo6.M0(2131751683, null), new u08(y08Var, str5, b), false);
                        L.k();
                        L.n(user, oo6.M0(2131742992, null), new cn7(y08Var, jbaVar, user, (byte) 19));
                    }
                    if (characterStyle instanceof fbe) {
                        String url = ((fbe) characterStyle).getURL();
                        if (url == null) {
                            url = "";
                        }
                        String trim = url.trim();
                        if (trim.startsWith("tel:")) {
                            trim = trim.substring(4);
                        }
                        if (trim.length() > 204) {
                            trim = trim.substring(0, q28.h3).concat("…");
                        }
                        SpannableString spannableString3 = new SpannableString(trim);
                        spannableString3.setSpan(characterStyle, 0, spannableString3.length(), 33);
                        spannableString2 = spannableString3;
                    } else {
                        spannableString2 = spannableString;
                    }
                    y08Var.h(jbaVar, L, nj6Var, characterStyle, spannableString2);
                    break;
                }
                break;
            default:
                d4c[] d4cVarArr = (d4c[]) obj5;
                TLRPC.TL_urlAuthResultRequest tL_urlAuthResultRequest = (TLRPC.TL_urlAuthResultRequest) obj4;
                d01 d01Var = (d01) obj3;
                og ogVar = (og) obj2;
                d4c d4cVar = (d4c) obj;
                ((d01[]) obj7)[0] = null;
                a68.a = null;
                if (!((boolean[]) obj6)[0]) {
                    d4cVarArr[0] = d4cVar;
                    if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
                        ogVar.run();
                        break;
                    } else {
                        a68.a = d01Var;
                        d01Var.show();
                        break;
                    }
                } else {
                    Arrays.fill(d4cVar.challenge_answer, (byte) 0);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ jg5(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.e = obj3;
        this.f = obj4;
        this.d = obj5;
        this.g = obj6;
    }
}
