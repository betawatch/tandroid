// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur implements ac9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ as7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ur(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (as7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // ac9
    public final void c(int i, View view) {
        p8a p8aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 5;
        byte b3 = 6;
        byte b4 = 3;
        byte b5 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        as7 as7Var = this.b;
        boolean z = false;
        z = false;
        byte b6 = 1;
        switch (b) {
            case 0:
                as asVar = (as) as7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                zr zrVar = (zr) view;
                d66 d66Var = (d66) asVar.f3.get(i);
                if (!d66Var.e || ygc.n()) {
                    if (!sye.a(d66Var)) {
                        xr xrVar = new xr(context);
                        xrVar.a = i;
                        asVar.g3.v0(xrVar);
                        sye.b(d66Var);
                        int i2 = zr.h;
                        zrVar.b(true, true);
                        for (int i3 = 0; i3 < asVar.getChildCount(); i3++) {
                            zr zrVar2 = (zr) asVar.getChildAt(i3);
                            if (zrVar2 != zrVar) {
                                zrVar2.b(false, true);
                            }
                        }
                        es7.e().k(es7.S4, 5, d66Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new dq8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                k05 k05Var = (k05) as7Var;
                LinkedHashMap linkedHashMap = k05Var.V1;
                i05 i05Var = (i05) obj;
                g05 g05Var = (g05) obj2;
                by0 by0Var = k05Var.c;
                cec G = k05Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (i05Var != null) {
                            if (G.I(h05.class)) {
                                k05Var.c1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    k05Var.c1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    k05Var.c1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (g05Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    mc9 mc9Var = k05Var.j1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        k05Var.Q1.getClass();
                                        if (size >= 10) {
                                            new b41(by0Var, k05Var.H0).Q(R.raw.chats_infotip, 36, pf6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                by0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(user2.id), user2);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(user2.id));
                                    for (int i4 = 0; i4 < k05Var.e2.E.size(); i4++) {
                                        cec G2 = k05Var.e2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < mc9Var.getChildCount(); i5++) {
                                        View childAt = mc9Var.getChildAt(i5);
                                        if ((childAt instanceof p8a) && (user = (p8aVar = (p8a) childAt).getUser()) != null && user.id == user2.id) {
                                            p8aVar.c(containsKey, true);
                                        }
                                    }
                                    a61 a61Var = k05Var.W1;
                                    if (a61Var != null) {
                                        a61Var.c(linkedHashMap.size(), true);
                                        a61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    ol.u1(k05Var.l2);
                                    if (k05Var.O1) {
                                        r4b r4bVar = new r4b(k05Var.getContext(), k05Var.H0, user3, new zz4(k05Var, b6));
                                        if (!ol.P1()) {
                                            r4bVar.U(k05Var.f1);
                                        }
                                        r4bVar.show();
                                        break;
                                    } else if (mhc.b(user3.id)) {
                                        z00.v(pf6.a0(null, null, 2131743383, uh3.s(user3.id)), new b41(by0Var, k05Var.H0), R.raw.error, 36);
                                        break;
                                    } else {
                                        h15 h15Var = new h15(k05Var.getContext(), k05Var.a, user3.id, lo0.d(lo0.c(1, k05Var.d2)), new a05(k05Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        lk0 lk0Var = k05Var.P1;
                                        if (lk0Var != null && lk0Var.a(j)) {
                                            z = true;
                                        }
                                        h15Var.V0(z);
                                        h15Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        qj.l(k05Var.getContext(), pf6.M0(2131751195, null), pf6.M0(2131751200, null), null, new a05(k05Var, b5), new zz4(k05Var, b4), false, false, k05Var.H0).W0();
                        break;
                    }
                }
                break;
            case 2:
                ba8 ba8Var = (ba8) as7Var;
                id6 id6Var = (id6) view;
                nd6 nd6Var = id6Var.L;
                cy5 I = cy5.I((whb) obj, new w73(), view);
                I.p(15, -1, pf6.a0(null, null, 2131748551, pf6.x(nd6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, pf6.M0(2131747500, null), new x96((hib) obj2, nd6Var, b2), false);
                I.l(R.drawable.msg_copy, pf6.M0(2131751724, null), new x96(ba8Var, id6Var, b3), !nd6Var.e);
                I.l(R.drawable.msg_delete, pf6.M0(2131751555, null), new x96(ba8Var, nd6Var, (byte) 7), ba8Var.N == ygc.h(ba8Var.O).e() || ba8Var.e());
                I.c0();
                break;
            case 3:
                ((j09) as7Var).o0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                c7a c7aVar = (c7a) as7Var;
                qic qicVar = (qic) obj;
                w73 w73Var = (w73) obj2;
                if (view instanceof kka) {
                    t87 message = ((kka) view).getMessage();
                    if (message != null) {
                        ms3.q(c7aVar.a).v(c7aVar);
                        if (c7aVar.X1 != null) {
                            qe4.H(c7aVar.a).g(c7aVar.X1.F0());
                            c7aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String S0 = message.S0();
                            if (!TextUtils.isEmpty(S0)) {
                                c7aVar.X1 = message;
                                ms3.q(c7aVar.a).a(S0, message, c7aVar);
                                qe4.H(c7aVar.a).Z(message.F0(), message, 1, 0);
                                break;
                            }
                        } else {
                            c7aVar.W1.a(message);
                            c7a c7aVar2 = c7aVar.R1;
                            if (c7aVar2 != null) {
                                c7aVar2.dismiss();
                            }
                            c7aVar.dismiss();
                            break;
                        }
                    }
                } else {
                    cec G3 = c7aVar.f2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new c7a(c7aVar.getContext(), true, c7aVar, qicVar, w73Var).show();
                            break;
                        } else if (i6 == 2) {
                            c7aVar.V1.b();
                            break;
                        } else if (i6 == 3) {
                            c7aVar.X0();
                            break;
                        } else if (i6 == 4) {
                            c7aVar.W0();
                            break;
                        }
                    }
                }
                break;
            default:
                meb mebVar = (meb) as7Var;
                Context context2 = (Context) obj2;
                dhb dhbVar = (dhb) obj;
                bw3 bw3Var = mebVar.Q1;
                bw3 bw3Var2 = mebVar.P1;
                cec G4 = mebVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.I(keb.class) && (webPage = mebVar.X1) != null && !meb.W0(webPage)) {
                        feb febVar = new feb(context2, mebVar.a);
                        ea6 ea6Var = new ea6();
                        ea6Var.c = bw3Var2.d.getText().toString();
                        ea6Var.b = mebVar.d2 ? bw3Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = mebVar.X1;
                        ea6Var.d = webPage2;
                        ea6Var.e = mebVar.f2;
                        ea6Var.f = mebVar.e2;
                        bn9 bn9Var = new bn9(mebVar, (byte) 16);
                        febVar.H = ea6Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !t87.J4(webPage2.document))) ? 8 : 0;
                        u97 u97Var = febVar.y;
                        u97Var.setVisibility(i7);
                        febVar.f.b(febVar.a, ea6Var, false);
                        febVar.x.a(!ea6Var.f, false);
                        u97Var.a(!ea6Var.e, false);
                        febVar.I = bn9Var;
                        febVar.e.setImageDrawable(new ek5(dhbVar, b3));
                        febVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof uqb)) {
                        boolean z2 = !mebVar.d2;
                        mebVar.d2 = z2;
                        ((uqb) view).setChecked(z2);
                        mebVar.O1.O(true);
                        if (mebVar.d2) {
                            bw3Var.requestFocus();
                            break;
                        } else {
                            bw3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ ur(as7 as7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = as7Var;
        this.d = context;
        this.c = obj;
    }
}
