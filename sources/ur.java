// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ur implements zb9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zr7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ur(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (zr7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // zb9
    public final void c(int i, View view) {
        o8a o8aVar;
        TLRPC.User user;
        TLRPC.WebPage webPage;
        byte b = this.a;
        byte b2 = 5;
        byte b3 = 6;
        byte b4 = 3;
        byte b5 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        zr7 zr7Var = this.b;
        boolean z = false;
        z = false;
        byte b6 = 1;
        switch (b) {
            case 0:
                as asVar = (as) zr7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                zr zrVar = (zr) view;
                c66 c66Var = (c66) asVar.f3.get(i);
                if (!c66Var.e || xgc.n()) {
                    if (!rye.a(c66Var)) {
                        xr xrVar = new xr(context);
                        xrVar.a = i;
                        asVar.g3.v0(xrVar);
                        rye.b(c66Var);
                        int i2 = zr.h;
                        zrVar.b(true, true);
                        for (int i3 = 0; i3 < asVar.getChildCount(); i3++) {
                            zr zrVar2 = (zr) asVar.getChildAt(i3);
                            if (zrVar2 != zrVar) {
                                zrVar2.b(false, true);
                            }
                        }
                        ds7.e().k(ds7.S4, 5, c66Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new cq8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                j05 j05Var = (j05) zr7Var;
                LinkedHashMap linkedHashMap = j05Var.V1;
                h05 h05Var = (h05) obj;
                f05 f05Var = (f05) obj2;
                by0 by0Var = j05Var.c;
                bec G = j05Var.e2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (h05Var != null) {
                            if (G.I(g05.class)) {
                                j05Var.c1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof TLRPC.User) {
                                    j05Var.c1(((TLRPC.User) obj3).id);
                                    break;
                                } else if (obj3 instanceof TLRPC.Chat) {
                                    j05Var.c1(-((TLRPC.Chat) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof TLRPC.User) {
                                if (f05Var != null) {
                                    TLRPC.User user2 = (TLRPC.User) obj4;
                                    lc9 lc9Var = j05Var.j1;
                                    if (linkedHashMap.remove(Long.valueOf(user2.id)) == null) {
                                        int size = linkedHashMap.size();
                                        j05Var.Q1.getClass();
                                        if (size >= 10) {
                                            new b41(by0Var, j05Var.H0).Q(R.raw.chats_infotip, 36, of6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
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
                                    for (int i4 = 0; i4 < j05Var.e2.E.size(); i4++) {
                                        bec G2 = j05Var.e2.G(i4);
                                        if (G2 != null && (G2.H instanceof TLRPC.User) && G2.y == user2.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < lc9Var.getChildCount(); i5++) {
                                        View childAt = lc9Var.getChildAt(i5);
                                        if ((childAt instanceof o8a) && (user = (o8aVar = (o8a) childAt).getUser()) != null && user.id == user2.id) {
                                            o8aVar.c(containsKey, true);
                                        }
                                    }
                                    a61 a61Var = j05Var.W1;
                                    if (a61Var != null) {
                                        a61Var.c(linkedHashMap.size(), true);
                                        a61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    TLRPC.User user3 = (TLRPC.User) obj4;
                                    ol.u1(j05Var.l2);
                                    if (j05Var.O1) {
                                        q4b q4bVar = new q4b(j05Var.getContext(), j05Var.H0, user3, new yz4(j05Var, b6));
                                        if (!ol.P1()) {
                                            q4bVar.U(j05Var.f1);
                                        }
                                        q4bVar.show();
                                        break;
                                    } else if (lhc.b(user3.id)) {
                                        z00.v(of6.a0(null, null, 2131743383, uh3.s(user3.id)), new b41(by0Var, j05Var.H0), R.raw.error, 36);
                                        break;
                                    } else {
                                        g15 g15Var = new g15(j05Var.getContext(), j05Var.a, user3.id, lo0.d(lo0.c(1, j05Var.d2)), new zz4(j05Var, false ? (byte) 1 : (byte) 0));
                                        long j = user3.id;
                                        lk0 lk0Var = j05Var.P1;
                                        if (lk0Var != null && lk0Var.a(j)) {
                                            z = true;
                                        }
                                        g15Var.V0(z);
                                        g15Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        qj.l(j05Var.getContext(), of6.M0(2131751195, null), of6.M0(2131751200, null), null, new zz4(j05Var, b5), new yz4(j05Var, b4), false, false, j05Var.H0).W0();
                        break;
                    }
                }
                break;
            case 2:
                aa8 aa8Var = (aa8) zr7Var;
                hd6 hd6Var = (hd6) view;
                md6 md6Var = hd6Var.L;
                by5 I = by5.I((vhb) obj, new w73(), view);
                I.p(15, -1, of6.a0(null, null, 2131748551, of6.x(md6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, of6.M0(2131747500, null), new w96((gib) obj2, md6Var, b2), false);
                I.l(R.drawable.msg_copy, of6.M0(2131751724, null), new w96(aa8Var, hd6Var, b3), !md6Var.e);
                I.l(R.drawable.msg_delete, of6.M0(2131751555, null), new w96(aa8Var, md6Var, (byte) 7), aa8Var.N == xgc.h(aa8Var.O).e() || aa8Var.e());
                I.c0();
                break;
            case 3:
                ((i09) zr7Var).o0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                b7a b7aVar = (b7a) zr7Var;
                pic picVar = (pic) obj;
                w73 w73Var = (w73) obj2;
                if (view instanceof jka) {
                    s87 message = ((jka) view).getMessage();
                    if (message != null) {
                        ms3.q(b7aVar.a).v(b7aVar);
                        if (b7aVar.X1 != null) {
                            pe4.H(b7aVar.a).g(b7aVar.X1.F0());
                            b7aVar.X1 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String S0 = message.S0();
                            if (!TextUtils.isEmpty(S0)) {
                                b7aVar.X1 = message;
                                ms3.q(b7aVar.a).a(S0, message, b7aVar);
                                pe4.H(b7aVar.a).Z(message.F0(), message, 1, 0);
                                break;
                            }
                        } else {
                            b7aVar.W1.a(message);
                            b7a b7aVar2 = b7aVar.R1;
                            if (b7aVar2 != null) {
                                b7aVar2.dismiss();
                            }
                            b7aVar.dismiss();
                            break;
                        }
                    }
                } else {
                    bec G3 = b7aVar.f2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new b7a(b7aVar.getContext(), true, b7aVar, picVar, w73Var).show();
                            break;
                        } else if (i6 == 2) {
                            b7aVar.V1.b();
                            break;
                        } else if (i6 == 3) {
                            b7aVar.X0();
                            break;
                        } else if (i6 == 4) {
                            b7aVar.W0();
                            break;
                        }
                    }
                }
                break;
            default:
                leb lebVar = (leb) zr7Var;
                Context context2 = (Context) obj2;
                chb chbVar = (chb) obj;
                bw3 bw3Var = lebVar.Q1;
                bw3 bw3Var2 = lebVar.P1;
                bec G4 = lebVar.O1.G(i - 1);
                if (G4 != null) {
                    if (G4.I(jeb.class) && (webPage = lebVar.X1) != null && !leb.W0(webPage)) {
                        eeb eebVar = new eeb(context2, lebVar.a);
                        da6 da6Var = new da6();
                        da6Var.c = bw3Var2.d.getText().toString();
                        da6Var.b = lebVar.d2 ? bw3Var.d.getText().toString() : null;
                        TLRPC.WebPage webPage2 = lebVar.X1;
                        da6Var.d = webPage2;
                        da6Var.e = lebVar.f2;
                        da6Var.f = lebVar.e2;
                        an9 an9Var = new an9(lebVar, (byte) 16);
                        eebVar.H = da6Var;
                        int i7 = (webPage2 == null || (webPage2.photo == null && !s87.J4(webPage2.document))) ? 8 : 0;
                        t97 t97Var = eebVar.y;
                        t97Var.setVisibility(i7);
                        eebVar.f.b(eebVar.a, da6Var, false);
                        eebVar.x.a(!da6Var.f, false);
                        t97Var.a(!da6Var.e, false);
                        eebVar.I = an9Var;
                        eebVar.e.setImageDrawable(new dk5(chbVar, b3));
                        eebVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof tqb)) {
                        boolean z2 = !lebVar.d2;
                        lebVar.d2 = z2;
                        ((tqb) view).setChecked(z2);
                        lebVar.O1.O(true);
                        if (lebVar.d2) {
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

    public /* synthetic */ ur(zr7 zr7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = zr7Var;
        this.d = context;
        this.c = obj;
    }
}
