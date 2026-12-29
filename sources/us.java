// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class us implements qg9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ us(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (ax7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // qg9
    public final void f(int i, View view) {
        bda bdaVar;
        k2d user;
        d5d d5dVar;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        ax7 ax7Var = this.b;
        boolean z = false;
        z = false;
        byte b4 = 1;
        switch (b) {
            case 0:
                at atVar = (at) ax7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                zs zsVar = (zs) view;
                f96 f96Var = (f96) atVar.i3.get(i);
                if (!f96Var.e || t9f.n()) {
                    if (!duh.a(f96Var)) {
                        xs xsVar = new xs(context);
                        xsVar.a = i;
                        atVar.j3.v0(xsVar);
                        duh.b(f96Var);
                        int i2 = zs.h;
                        zsVar.b(true, true);
                        for (int i3 = 0; i3 < atVar.getChildCount(); i3++) {
                            zs zsVar2 = (zs) atVar.getChildAt(i3);
                            if (zsVar2 != zsVar) {
                                zsVar2.b(false, true);
                            }
                        }
                        ex7.e().k(ex7.Y4, 5, f96Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new dv8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                a45 a45Var = (a45) ax7Var;
                LinkedHashMap linkedHashMap = a45Var.Y1;
                y35 y35Var = (y35) obj;
                cl2 cl2Var = (cl2) obj2;
                uy0 uy0Var = a45Var.c;
                v6f G = a45Var.h2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (y35Var != null) {
                            if (G.J(x35.class)) {
                                a45Var.e1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof k2d) {
                                    a45Var.e1(((k2d) obj3).id);
                                    break;
                                } else if (obj3 instanceof bxb) {
                                    a45Var.e1(-((bxb) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof k2d) {
                                if (cl2Var != null) {
                                    k2d k2dVar = (k2d) obj4;
                                    ch9 ch9Var = a45Var.m1;
                                    if (linkedHashMap.remove(Long.valueOf(k2dVar.id)) == null) {
                                        int size = linkedHashMap.size();
                                        a45Var.T1.getClass();
                                        if (size >= 10) {
                                            new v41(uy0Var, a45Var.K0).Q(R.raw.chats_infotip, 36, fj6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                uy0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(k2dVar.id), k2dVar);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(k2dVar.id));
                                    for (int i4 = 0; i4 < a45Var.h2.H.size(); i4++) {
                                        v6f G2 = a45Var.h2.G(i4);
                                        if (G2 != null && (G2.H instanceof k2d) && G2.y == k2dVar.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < ch9Var.getChildCount(); i5++) {
                                        View childAt = ch9Var.getChildAt(i5);
                                        if ((childAt instanceof bda) && (user = (bdaVar = (bda) childAt).getUser()) != null && user.id == k2dVar.id) {
                                            bdaVar.c(containsKey, true);
                                        }
                                    }
                                    w61 w61Var = a45Var.Z1;
                                    if (w61Var != null) {
                                        w61Var.c(linkedHashMap.size(), true);
                                        w61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    k2d k2dVar2 = (k2d) obj4;
                                    nm.x1(a45Var.o2);
                                    if (a45Var.R1) {
                                        w8b w8bVar = new w8b(a45Var.getContext(), a45Var.K0, k2dVar2, new q35(a45Var, b3));
                                        if (!nm.S1()) {
                                            w8bVar.U(a45Var.i1);
                                        }
                                        w8bVar.show();
                                        break;
                                    } else if (faf.b(k2dVar2.id)) {
                                        h50.w(fj6.a0(null, null, 2131743157, gj3.s(k2dVar2.id)), new v41(uy0Var, a45Var.K0), R.raw.error, 36);
                                        break;
                                    } else {
                                        x45 x45Var = new x45(a45Var.getContext(), a45Var.a, k2dVar2.id, mp0.d(mp0.c(1, a45Var.g2)), new r35(a45Var, b3));
                                        long j = k2dVar2.id;
                                        zzf zzfVar = a45Var.S1;
                                        if (zzfVar != null && zzfVar.e(j)) {
                                            z = true;
                                        }
                                        x45Var.W0(z);
                                        x45Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        qk.l(a45Var.getContext(), fj6.M0(2131751161, null), fj6.M0(2131751166, null), null, new r35(a45Var, false ? (byte) 1 : (byte) 0), new q35(a45Var, b4), false, false, a45Var.K0).P();
                        break;
                    }
                }
                break;
            case 2:
                if8 if8Var = (if8) ax7Var;
                hg6 hg6Var = (hg6) view;
                mg6 mg6Var = hg6Var.O;
                h16 I = h16.I((amb) obj, new y73(), view);
                I.p(15, -1, fj6.a0(null, null, 2131748444, fj6.x(mg6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, fj6.M0(2131747318, null), new m66((lmb) obj2, mg6Var, (byte) 19), false);
                I.l(R.drawable.msg_copy, fj6.M0(2131751690, null), new m66(if8Var, hg6Var, (byte) 20), !mg6Var.e);
                I.l(R.drawable.msg_delete, fj6.M0(2131751521, null), new m66(if8Var, mg6Var, (byte) 21), if8Var.Q == t9f.h(if8Var.R).e() || if8Var.e());
                I.c0();
                break;
            case 3:
                ((j59) ax7Var).w0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                uba ubaVar = (uba) ax7Var;
                ubf ubfVar = (ubf) obj;
                y73 y73Var = (y73) obj2;
                if (view instanceof yoa) {
                    dc7 message = ((yoa) view).getMessage();
                    if (message != null) {
                        bu3.q(ubaVar.a).v(ubaVar);
                        if (ubaVar.a2 != null) {
                            pg4.I(ubaVar.a).g(ubaVar.a2.I0());
                            ubaVar.a2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                ubaVar.a2 = message;
                                bu3.q(ubaVar.a).a(W0, message, ubaVar);
                                pg4.I(ubaVar.a).a0(message.I0(), message, 1, 0);
                                break;
                            }
                        } else {
                            ubaVar.Z1.a(message);
                            uba ubaVar2 = ubaVar.U1;
                            if (ubaVar2 != null) {
                                ubaVar2.dismiss();
                            }
                            ubaVar.dismiss();
                            break;
                        }
                    }
                } else {
                    v6f G3 = ubaVar.i2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new uba(ubaVar.getContext(), true, ubaVar, ubfVar, y73Var).show();
                            break;
                        } else if (i6 == 2) {
                            ubaVar.Y1.b();
                            break;
                        } else if (i6 == 3) {
                            ubaVar.Y0();
                            break;
                        } else if (i6 == 4) {
                            ubaVar.X0();
                            break;
                        }
                    }
                }
                break;
            default:
                uib uibVar = (uib) ax7Var;
                Context context2 = (Context) obj2;
                hlb hlbVar = (hlb) obj;
                qx3 qx3Var = uibVar.T1;
                qx3 qx3Var2 = uibVar.S1;
                v6f G4 = uibVar.R1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(sib.class) && (d5dVar = uibVar.a2) != null && !uib.X0(d5dVar)) {
                        oib oibVar = new oib(context2, uibVar.a);
                        fd6 fd6Var = new fd6();
                        fd6Var.c = qx3Var2.d.getText().toString();
                        fd6Var.b = uibVar.g2 ? qx3Var.d.getText().toString() : null;
                        d5d d5dVar2 = uibVar.a2;
                        fd6Var.d = d5dVar2;
                        fd6Var.e = uibVar.i2;
                        fd6Var.f = uibVar.h2;
                        fq9 fq9Var = new fq9(uibVar, b2);
                        oibVar.K = fd6Var;
                        int i7 = (d5dVar2 == null || (d5dVar2.photo == null && !dc7.Y4(d5dVar2.document))) ? 8 : 0;
                        bd7 bd7Var = oibVar.y;
                        bd7Var.setVisibility(i7);
                        oibVar.f.b(oibVar.a, fd6Var, false);
                        oibVar.x.a(!fd6Var.f, false);
                        bd7Var.a(!fd6Var.e, false);
                        oibVar.L = fq9Var;
                        oibVar.e.setImageDrawable(new zm5(hlbVar, (byte) 7));
                        oibVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof tie)) {
                        boolean z2 = !uibVar.g2;
                        uibVar.g2 = z2;
                        ((tie) view).setChecked(z2);
                        uibVar.R1.O(true);
                        if (uibVar.g2) {
                            qx3Var.requestFocus();
                            break;
                        } else {
                            qx3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ us(ax7 ax7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = ax7Var;
        this.d = context;
        this.c = obj;
    }
}
