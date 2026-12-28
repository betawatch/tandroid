// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.LinkedHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class us implements ye9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uv7 b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ us(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = (uv7) obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // ye9
    public final void f(int i, View view) {
        hba hbaVar;
        qzc user;
        j2d j2dVar;
        byte b = this.a;
        byte b2 = 20;
        byte b3 = 2;
        Object obj = this.c;
        Object obj2 = this.d;
        uv7 uv7Var = this.b;
        boolean z = false;
        z = false;
        byte b4 = 1;
        switch (b) {
            case 0:
                at atVar = (at) uv7Var;
                e eVar = (e) obj;
                Context context = (Context) obj2;
                zs zsVar = (zs) view;
                b96 b96Var = (b96) atVar.i3.get(i);
                if (!b96Var.e || b6f.n()) {
                    if (!kqh.a(b96Var)) {
                        xs xsVar = new xs(context);
                        xsVar.a = i;
                        atVar.j3.v0(xsVar);
                        kqh.b(b96Var);
                        int i2 = zs.h;
                        zsVar.b(true, true);
                        for (int i3 = 0; i3 < atVar.getChildCount(); i3++) {
                            zs zsVar2 = (zs) atVar.getChildAt(i3);
                            if (zsVar2 != zsVar) {
                                zsVar2.b(false, true);
                            }
                        }
                        yv7.e().k(yv7.Y4, 5, b96Var);
                        break;
                    }
                } else {
                    eVar.showDialog(new lt8(eVar, 10, true));
                    break;
                }
                break;
            case 1:
                z35 z35Var = (z35) uv7Var;
                LinkedHashMap linkedHashMap = z35Var.Y1;
                x35 x35Var = (x35) obj;
                bl2 bl2Var = (bl2) obj2;
                uy0 uy0Var = z35Var.c;
                d3f G = z35Var.h2.G(i - 1);
                if (G != null) {
                    if (G.d != 1 || G.a != 3) {
                        if (x35Var != null) {
                            if (G.J(w35.class)) {
                                z35Var.e1(G.d);
                                break;
                            } else {
                                Object obj3 = G.H;
                                if (obj3 instanceof qzc) {
                                    z35Var.e1(((qzc) obj3).id);
                                    break;
                                } else if (obj3 instanceof tub) {
                                    z35Var.e1(-((tub) obj3).id);
                                    break;
                                }
                            }
                        } else {
                            Object obj4 = G.H;
                            if (obj4 instanceof qzc) {
                                if (bl2Var != null) {
                                    qzc qzcVar = (qzc) obj4;
                                    kf9 kf9Var = z35Var.m1;
                                    if (linkedHashMap.remove(Long.valueOf(qzcVar.id)) == null) {
                                        int size = linkedHashMap.size();
                                        z35Var.T1.getClass();
                                        if (size >= 10) {
                                            new u41(uy0Var, z35Var.K0).Q(R.raw.chats_infotip, 36, ki6.G(10, "BotMultiContactsSelectorLimit", new Object[0])).k(true);
                                            try {
                                                uy0Var.performHapticFeedback(3, 2);
                                                break;
                                            } catch (Exception unused) {
                                                return;
                                            }
                                        } else {
                                            linkedHashMap.put(Long.valueOf(qzcVar.id), qzcVar);
                                        }
                                    }
                                    boolean containsKey = linkedHashMap.containsKey(Long.valueOf(qzcVar.id));
                                    for (int i4 = 0; i4 < z35Var.h2.H.size(); i4++) {
                                        d3f G2 = z35Var.h2.G(i4);
                                        if (G2 != null && (G2.H instanceof qzc) && G2.y == qzcVar.id) {
                                            G2.e = containsKey;
                                        }
                                    }
                                    for (int i5 = 0; i5 < kf9Var.getChildCount(); i5++) {
                                        View childAt = kf9Var.getChildAt(i5);
                                        if ((childAt instanceof hba) && (user = (hbaVar = (hba) childAt).getUser()) != null && user.id == qzcVar.id) {
                                            hbaVar.c(containsKey, true);
                                        }
                                    }
                                    v61 v61Var = z35Var.Z1;
                                    if (v61Var != null) {
                                        v61Var.c(linkedHashMap.size(), true);
                                        v61Var.setEnabled(!linkedHashMap.isEmpty());
                                        break;
                                    }
                                } else {
                                    qzc qzcVar2 = (qzc) obj4;
                                    nm.x1(z35Var.o2);
                                    if (z35Var.R1) {
                                        d7b d7bVar = new d7b(z35Var.getContext(), z35Var.K0, qzcVar2, new p35(z35Var, b3));
                                        if (!nm.S1()) {
                                            d7bVar.U(z35Var.i1);
                                        }
                                        d7bVar.show();
                                        break;
                                    } else if (n6f.b(qzcVar2.id)) {
                                        h50.w(ki6.a0(null, null, 2131743191, fj3.s(qzcVar2.id)), new u41(uy0Var, z35Var.K0), R.raw.error, 36);
                                        break;
                                    } else {
                                        w45 w45Var = new w45(z35Var.getContext(), z35Var.a, qzcVar2.id, mp0.d(mp0.c(1, z35Var.g2)), new q35(z35Var, b3));
                                        long j = qzcVar2.id;
                                        ewf ewfVar = z35Var.S1;
                                        if (ewfVar != null && ewfVar.e(j)) {
                                            z = true;
                                        }
                                        w45Var.W0(z);
                                        w45Var.show();
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        qk.l(z35Var.getContext(), ki6.M0(2131751161, null), ki6.M0(2131751166, null), null, new q35(z35Var, false ? (byte) 1 : (byte) 0), new p35(z35Var, b4), false, false, z35Var.K0).P();
                        break;
                    }
                }
                break;
            case 2:
                qd8 qd8Var = (qd8) uv7Var;
                dg6 dg6Var = (dg6) view;
                ig6 ig6Var = dg6Var.O;
                g16 I = g16.I((fkb) obj, new x73(), view);
                I.p(15, -1, ki6.a0(null, null, 2131748447, ki6.x(ig6Var.d, true)));
                I.k();
                I.b(R.drawable.msg_openprofile, ki6.M0(2131747351, null), new j66((qkb) obj2, ig6Var, (byte) 19), false);
                I.l(R.drawable.msg_copy, ki6.M0(2131751690, null), new j66(qd8Var, dg6Var, (byte) 20), !ig6Var.e);
                I.l(R.drawable.msg_delete, ki6.M0(2131751521, null), new j66(qd8Var, ig6Var, (byte) 21), qd8Var.Q == b6f.h(qd8Var.R).e() || qd8Var.e());
                I.c0();
                break;
            case 3:
                ((r39) uv7Var).w0((Context) obj2, (String) obj, view, i);
                break;
            case 4:
                z9a z9aVar = (z9a) uv7Var;
                d8f d8fVar = (d8f) obj;
                x73 x73Var = (x73) obj2;
                if (view instanceof dna) {
                    xa7 message = ((dna) view).getMessage();
                    if (message != null) {
                        au3.q(z9aVar.a).v(z9aVar);
                        if (z9aVar.a2 != null) {
                            og4.I(z9aVar.a).g(z9aVar.a2.I0());
                            z9aVar.a2 = null;
                        }
                        if (!message.y0 && !message.z0) {
                            String W0 = message.W0();
                            if (!TextUtils.isEmpty(W0)) {
                                z9aVar.a2 = message;
                                au3.q(z9aVar.a).a(W0, message, z9aVar);
                                og4.I(z9aVar.a).a0(message.I0(), message, 1, 0);
                                break;
                            }
                        } else {
                            z9aVar.Z1.a(message);
                            z9a z9aVar2 = z9aVar.U1;
                            if (z9aVar2 != null) {
                                z9aVar2.dismiss();
                            }
                            z9aVar.dismiss();
                            break;
                        }
                    }
                } else {
                    d3f G3 = z9aVar.i2.G(i - 1);
                    if (G3 != null) {
                        int i6 = G3.d;
                        if (i6 == 1) {
                            new z9a(z9aVar.getContext(), true, z9aVar, d8fVar, x73Var).show();
                            break;
                        } else if (i6 == 2) {
                            z9aVar.Y1.b();
                            break;
                        } else if (i6 == 3) {
                            z9aVar.Y0();
                            break;
                        } else if (i6 == 4) {
                            z9aVar.X0();
                            break;
                        }
                    }
                }
                break;
            default:
                zgb zgbVar = (zgb) uv7Var;
                Context context2 = (Context) obj2;
                mjb mjbVar = (mjb) obj;
                px3 px3Var = zgbVar.T1;
                px3 px3Var2 = zgbVar.S1;
                d3f G4 = zgbVar.R1.G(i - 1);
                if (G4 != null) {
                    if (G4.J(xgb.class) && (j2dVar = zgbVar.a2) != null && !zgb.X0(j2dVar)) {
                        tgb tgbVar = new tgb(context2, zgbVar.a);
                        bd6 bd6Var = new bd6();
                        bd6Var.c = px3Var2.d.getText().toString();
                        bd6Var.b = zgbVar.g2 ? px3Var.d.getText().toString() : null;
                        j2d j2dVar2 = zgbVar.a2;
                        bd6Var.d = j2dVar2;
                        bd6Var.e = zgbVar.i2;
                        bd6Var.f = zgbVar.h2;
                        mo9 mo9Var = new mo9(zgbVar, b2);
                        tgbVar.K = bd6Var;
                        int i7 = (j2dVar2 == null || (j2dVar2.photo == null && !xa7.X4(j2dVar2.document))) ? 8 : 0;
                        vb7 vb7Var = tgbVar.y;
                        vb7Var.setVisibility(i7);
                        tgbVar.f.b(tgbVar.a, bd6Var, false);
                        tgbVar.x.a(!bd6Var.f, false);
                        vb7Var.a(!bd6Var.e, false);
                        tgbVar.L = mo9Var;
                        tgbVar.e.setImageDrawable(new xm5(mjbVar, (byte) 7));
                        tgbVar.show();
                        break;
                    } else if (G4.d == 2 && (view instanceof xfe)) {
                        boolean z2 = !zgbVar.g2;
                        zgbVar.g2 = z2;
                        ((xfe) view).setChecked(z2);
                        zgbVar.R1.O(true);
                        if (zgbVar.g2) {
                            px3Var.requestFocus();
                            break;
                        } else {
                            px3Var2.requestFocus();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ us(uv7 uv7Var, Context context, Object obj, byte b) {
        this.a = b;
        this.b = uv7Var;
        this.d = context;
        this.c = obj;
    }
}
