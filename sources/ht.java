// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ht implements dn9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m28 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ht(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (m28) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // dn9
    public final void e(int i, View view) {
        jka jkaVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 3;
        byte b4 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        m28 m28Var = this.b;
        boolean z = false;
        z = false;
        byte b5 = 1;
        switch (b) {
            case 0:
                ot otVar = (ot) m28Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                nt ntVar = (nt) view;
                bf6 bf6Var = (bf6) otVar.i3.get(i);
                if (!bf6Var.e || aee.n()) {
                    if (!eyg.a(bf6Var)) {
                        lt ltVar = new lt(context);
                        ltVar.a = i;
                        otVar.j3.v0(ltVar);
                        eyg.b(bf6Var);
                        int i2 = nt.h;
                        ntVar.b(true, true);
                        for (int i3 = 0; i3 < otVar.getChildCount(); i3++) {
                            nt ntVar2 = (nt) otVar.getChildAt(i3);
                            if (ntVar2 != ntVar) {
                                ntVar2.b(false, true);
                            }
                        }
                        q28.e().k(q28.Y4, 5, bf6Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new w09(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                a85 a85Var = (a85) m28Var;
                LinkedHashMap linkedHashMap = a85Var.Y1;
                y75 y75Var = (y75) obj;
                w75 w75Var = (w75) obj2;
                uz0 uz0Var = a85Var.c;
                zae G = a85Var.h2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (y75Var != null) {
                            if (G.J(x75.class)) {
                                a85Var.e1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    a85Var.e1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    a85Var.e1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (w75Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    pn9 pn9Var = a85Var.m1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        a85Var.T1.getClass();
                                        if (size >= 10) {
                                            new w51(uz0Var, a85Var.K0).Q(R.raw.chats_infotip, 36, oo6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                uz0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(user2.id), user2);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                    for (int i4 = 0; i4 < a85Var.h2.H.size(); i4++) {
                                        zae G2 = a85Var.h2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < pn9Var.getChildCount(); i5++) {
                                        View childAt = pn9Var.getChildAt(i5);
                                        if ((childAt instanceof jka) && (user = (jkaVar = (jka) childAt).getUser()) != null && user.id == user2.id) {
                                            jkaVar.c(containsKey, true);
                                        }
                                    }
                                    y71 y71Var = a85Var.Z1;
                                    if (y71Var != null) {
                                        y71Var.c(linkedHashMap.size(), true);
                                        y71Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    an.x1(a85Var.o2);
                                    if (a85Var.R1) {
                                        ihb ihbVar = new ihb(a85Var.getContext(), a85Var.K0, user3, new p75(a85Var, b5));
                                        if (!an.S1()) {
                                            ihbVar.U(a85Var.i1);
                                        }
                                        ihbVar.show();
                                        break;
                                    } else if (nee.b(user3.id)) {
                                        w50.w(oo6.a0(null, null, 2131743191, cm3.s(user3.id)), new w51(uz0Var, a85Var.K0), R.raw.error, 36);
                                        break;
                                    } else {
                                        w85 w85Var = new w85(a85Var.getContext(), a85Var.a, user3.id, jq0.d(jq0.c(1, a85Var.g2)), new q75(a85Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        fm0 fm0Var = a85Var.S1;
                                        if (fm0Var != null && fm0Var.a(j)) {
                                            z = true;
                                        }
                                        w85Var.W0(z);
                                        w85Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        dl.l(a85Var.getContext(), oo6.M0(2131751161, null), oo6.M0(2131751166, null), null, new q75(a85Var, b4), new p75(a85Var, b3), false, false, a85Var.K0).b1();
                        break;
                    }
                }
                break;
            case 2:
                tk8 tk8Var = (tk8) m28Var;
                hm6 hm6Var = (hm6) view;
                mm6 mm6Var = hm6Var.O;
                w66 I = w66.I((vub) obj, new ta3(), view);
                I.p(15, -1, oo6.a0(null, null, 2131748447, oo6.x(mm6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, oo6.M0(2131747351, null), new fc6((gvb) obj2, mm6Var, (byte) 19), false);
                I.l(R.drawable.msg_copy, oo6.M0(2131751690, null), new fc6(tk8Var, hm6Var, (byte) 20), !mm6Var.e);
                I.l(R.drawable.msg_delete, oo6.M0(2131751521, null), new fc6(tk8Var, mm6Var, (byte) 21), tk8Var.Q == aee.h(tk8Var.R).e() || tk8Var.e());
                I.c0();
                break;
            case 3:
                ((ob9) m28Var).w0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                uia uiaVar = (uia) m28Var;
                ege egeVar = (ege) obj;
                ta3 ta3Var = (ta3) obj2;
                if (view instanceof nwa) {
                    hh7 message = ((nwa) view).getMessage();
                    if (message != null) {
                        bx3.q(uiaVar.a).v(uiaVar);
                        if (uiaVar.a2 != null) {
                            gk4.I(uiaVar.a).g(uiaVar.a2.I0());
                            uiaVar.a2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                uiaVar.a2 = message;
                                bx3.q(uiaVar.a).a(W0, message, uiaVar);
                                gk4.I(uiaVar.a).a0(message.I0(), message, 1, 0);
                                break;
                            }
                        } else {
                            uiaVar.Z1.a(message);
                            uia uiaVar2 = uiaVar.U1;
                            if (uiaVar2 != null) {
                                uiaVar2.dismiss();
                            }
                            uiaVar.dismiss();
                            break;
                        }
                    }
                } else {
                    zae G3 = uiaVar.i2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new uia(uiaVar.getContext(), true, uiaVar, egeVar, ta3Var).show();
                            break;
                        } else if (i6 == 2) {
                            uiaVar.Y1.b();
                            break;
                        } else if (i6 == 3) {
                            uiaVar.Y0();
                            break;
                        } else if (i6 == 4) {
                            uiaVar.X0();
                            break;
                        }
                    }
                }
                break;
            default:
                lrb lrbVar = (lrb) m28Var;
                Context context2 = (Context) obj2;
                cub cubVar = (cub) obj;
                p04 p04Var = lrbVar.T1;
                p04 p04Var2 = lrbVar.S1;
                zae G4 = lrbVar.R1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(jrb.class) && (webPage = lrbVar.a2) != null && !lrb.X0(webPage)) {
                        frb frbVar = new frb(context2, lrbVar.a);
                        ej6 ej6Var = new ej6();
                        ej6Var.c = p04Var2.d.getText().toString();
                        ej6Var.b = lrbVar.g2 ? p04Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = lrbVar.a2;
                        ej6Var.d = webPage2;
                        ej6Var.e = lrbVar.i2;
                        ej6Var.f = lrbVar.h2;
                        sw9 sw9Var = new sw9(lrbVar, b2);
                        frbVar.K = ej6Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !hh7.W4(webPage2.document))) ? 8 : 0;
                        ii7 ii7Var = frbVar.y;
                        ii7Var.setVisibility(i7);
                        frbVar.f.b(frbVar.a, ej6Var, false);
                        frbVar.x.a(!ej6Var.f, false);
                        ii7Var.a(!ej6Var.e, false);
                        frbVar.L = sw9Var;
                        frbVar.e.setImageDrawable(new ks5(cubVar, (byte) 7));
                        frbVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof cnd)) {
                        boolean z2 = !lrbVar.g2;
                        lrbVar.g2 = z2;
                        ((cnd) view).setChecked(z2);
                        lrbVar.R1.O(true);
                        if (lrbVar.g2) {
                            p04Var.requestFocus();
                            break;
                        } else {
                            p04Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ht(m28 m28Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = m28Var;
        this.d = context;
        this.c = obj;
    }
}
