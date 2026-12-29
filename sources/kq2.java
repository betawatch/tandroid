// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class kq2 implements sbf, t18, tbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uq2 b;

    public /* synthetic */ kq2(uq2 uq2Var, byte b) {
        this.a = b;
        this.b = uq2Var;
    }

    @Override // tbf
    public final Boolean f(v6f v6fVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = uq2.O1;
        Object obj = v6fVar.H;
        boolean z4 = obj instanceof bxb;
        uq2 uq2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof k2d) {
                k2d k2dVar = (k2d) obj;
                long j2 = k2dVar.id;
                boolean v = faf.v(k2dVar);
                bxb bxbVar = uq2Var.o1;
                z = bxbVar != null && ((k2dVar.bot && k2dVar.bot_can_edit) || qe2.y(27, bxbVar));
                j = j2;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        bxb bxbVar2 = (bxb) obj;
        long j3 = -bxbVar2.id;
        boolean V = qe2.V(bxbVar2);
        bxb bxbVar3 = uq2Var.o1;
        z = bxbVar3 != null && (bxbVar2.creator || qe2.y(27, bxbVar3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            h16 I = h16.I(uq2Var.c, null, view);
            I.b(R.drawable.msg_cancel, fj6.M0(2131751838, null), new on1(uq2Var, z2, z3, j, (byte) 2), true);
            I.Z(uq2Var.t1.d.c1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override // sbf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        bxb bxbVar;
        byte b = this.a;
        uq2 uq2Var = this.b;
        v6f v6fVar = (v6f) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                uq2Var.C0(v6fVar);
                break;
            case 1:
            default:
                int i = uq2.O1;
                uq2Var.z0(v6fVar);
                break;
            case 2:
                int i2 = uq2.O1;
                uq2Var.C0(v6fVar);
                break;
            case 3:
                int i3 = uq2.O1;
                e eVar = uq2Var.s1;
                if (!uq2Var.z0(v6fVar)) {
                    int i4 = v6fVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = v6fVar.H;
                            if (obj3 instanceof bxb) {
                                bxb bxbVar2 = (bxb) obj3;
                                z = qe2.V(bxbVar2);
                                j = -bxbVar2.id;
                                bxbVar = bxbVar2;
                            } else if (obj3 instanceof k2d) {
                                j = ((k2d) obj3).id;
                                bxbVar = null;
                            }
                            int b2 = dr2.b(uq2Var.a, j);
                            if (b2 != 1 && b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 == 4) {
                                        eu2.v(null, z ? 2131751853 : 2131751850, new v41((FrameLayout) uq2Var.b, uq2Var.K0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    h36 h36Var = new h36(uq2Var.getContext(), bxbVar, null, uq2Var.s1, uq2Var.K0);
                                    h36Var.r1 = new v41((FrameLayout) uq2Var.b, uq2Var.K0);
                                    h36Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof yv1) {
                                    yv1 yv1Var = (yv1) eVar;
                                    bxb bxbVar3 = yv1Var.e;
                                    k2d i5 = yv1Var.i();
                                    if ((bxbVar3 != null && bxbVar3.id == (-j)) || (i5 != null && i5.id == j)) {
                                        uq2Var.dismiss();
                                        break;
                                    }
                                }
                                Bundle bundle = new Bundle();
                                if (j > 0) {
                                    bundle.putLong("user_id", j);
                                } else {
                                    bundle.putLong("chat_id", -j);
                                }
                                if (!qe2.c0(bxbVar)) {
                                    eVar.presentFragment(new yv1(bundle));
                                } else if (qe2.a(bxbVar)) {
                                    yv1 yv1Var2 = new yv1(bundle);
                                    lt4.a(yv1Var2, bn7.a(j, mk7.w1(uq2Var.a).d4.getLong(zt6.n(bxbVar.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(yv1Var2);
                                } else {
                                    eVar.presentFragment(new xxe(bundle));
                                }
                                uq2Var.dismiss();
                                break;
                            }
                        } else {
                            uq2Var.m1.E(1);
                            uq2Var.F1.e();
                            break;
                        }
                    } else {
                        uq2Var.p1 = !uq2Var.p1;
                        mk7.w1(uq2Var.a).x5(uq2Var.n1, uq2Var.p1);
                        if (!(view instanceof sie)) {
                            uq2Var.t1.d.j3.O(false);
                            break;
                        } else {
                            ((sie) view).getCheckBox().c(uq2Var.p1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // t18
    public final b4g w1(View view, b4g b4gVar) {
        y3g y3gVar = b4gVar.a;
        ex5 f = y3gVar.f(527);
        uq2 uq2Var = this.b;
        uq2Var.M1 = f;
        uq2Var.N1 = y3gVar.f(519);
        uq2Var.y1.j(nm.M(56.0f) + uq2Var.M1.b, uq2Var.M1.d, false);
        uq2Var.A1.invalidate();
        return b4g.b;
    }
}
