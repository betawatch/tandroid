// default package

import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import java.io.Serializable;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jq2 implements b8f, c08, c8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tq2 b;

    public /* synthetic */ jq2(tq2 tq2Var, byte b) {
        this.a = b;
        this.b = tq2Var;
    }

    @Override // c8f
    public final Boolean f(d3f d3fVar, View view, Integer num, Float f, Float f2) {
        boolean z;
        long j;
        boolean z2;
        boolean z3;
        int i = tq2.O1;
        Object obj = d3fVar.H;
        boolean z4 = obj instanceof tub;
        tq2 tq2Var = this.b;
        boolean z5 = true;
        if (!z4) {
            if (obj instanceof qzc) {
                qzc qzcVar = (qzc) obj;
                long j2 = qzcVar.id;
                boolean v = n6f.v(qzcVar);
                tub tubVar = tq2Var.o1;
                z = tubVar != null && ((qzcVar.bot && qzcVar.bot_can_edit) || pe2.y(27, tubVar));
                j = j2;
                z2 = v;
                z3 = false;
            }
            z5 = false;
            return Boolean.valueOf(z5);
        }
        tub tubVar2 = (tub) obj;
        long j3 = -tubVar2.id;
        boolean V = pe2.V(tubVar2);
        tub tubVar3 = tq2Var.o1;
        z = tubVar3 != null && (tubVar2.creator || pe2.y(27, tubVar3));
        j = j3;
        z3 = V;
        z2 = false;
        if (z) {
            g16 I = g16.I(tq2Var.c, null, view);
            I.b(R.drawable.msg_cancel, ki6.M0(2131751838, null), new nn1(tq2Var, z2, z3, j, (byte) 2), true);
            I.Z(tq2Var.t1.d.c1(view, true));
            I.c0();
            return Boolean.valueOf(z5);
        }
        z5 = false;
        return Boolean.valueOf(z5);
    }

    @Override // b8f
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        long j;
        tub tubVar;
        byte b = this.a;
        tq2 tq2Var = this.b;
        d3f d3fVar = (d3f) obj;
        View view = (View) obj2;
        switch (b) {
            case 0:
                tq2Var.C0(d3fVar);
                break;
            case 1:
            default:
                int i = tq2.O1;
                tq2Var.z0(d3fVar);
                break;
            case 2:
                int i2 = tq2.O1;
                tq2Var.C0(d3fVar);
                break;
            case 3:
                int i3 = tq2.O1;
                e eVar = tq2Var.s1;
                if (!tq2Var.z0(d3fVar)) {
                    int i4 = d3fVar.d;
                    boolean z = false;
                    if (i4 != 101) {
                        if (i4 != 100) {
                            Object obj3 = d3fVar.H;
                            if (obj3 instanceof tub) {
                                tub tubVar2 = (tub) obj3;
                                z = pe2.V(tubVar2);
                                j = -tubVar2.id;
                                tubVar = tubVar2;
                            } else if (obj3 instanceof qzc) {
                                j = ((qzc) obj3).id;
                                tubVar = null;
                            }
                            int b2 = cr2.b(tq2Var.a, j);
                            if (b2 != 1 && b2 != 2) {
                                if (b2 != 3) {
                                    if (b2 == 4) {
                                        du2.v(null, z ? 2131751853 : 2131751850, new u41((FrameLayout) tq2Var.b, tq2Var.K0), R.raw.e_hand_2, 36);
                                        break;
                                    }
                                } else {
                                    g36 g36Var = new g36(tq2Var.getContext(), tubVar, null, tq2Var.s1, tq2Var.K0);
                                    g36Var.r1 = new u41((FrameLayout) tq2Var.b, tq2Var.K0);
                                    g36Var.show();
                                    break;
                                }
                            } else {
                                if (eVar instanceof yv1) {
                                    yv1 yv1Var = (yv1) eVar;
                                    tub tubVar3 = yv1Var.e;
                                    qzc i5 = yv1Var.i();
                                    if ((tubVar3 != null && tubVar3.id == (-j)) || (i5 != null && i5.id == j)) {
                                        tq2Var.dismiss();
                                        break;
                                    }
                                }
                                Bundle bundle = new Bundle();
                                if (j > 0) {
                                    bundle.putLong("user_id", j);
                                } else {
                                    bundle.putLong("chat_id", -j);
                                }
                                if (!pe2.c0(tubVar)) {
                                    eVar.presentFragment(new yv1(bundle));
                                } else if (pe2.a(tubVar)) {
                                    yv1 yv1Var2 = new yv1(bundle);
                                    kt4.a(yv1Var2, wl7.a(j, gj7.w1(tq2Var.a).d4.getLong(ss6.n(tubVar.id, "forumlasttopic"), 1L)));
                                    eVar.presentFragment(yv1Var2);
                                } else {
                                    eVar.presentFragment(new uue(bundle));
                                }
                                tq2Var.dismiss();
                                break;
                            }
                        } else {
                            tq2Var.m1.E(1);
                            tq2Var.F1.e();
                            break;
                        }
                    } else {
                        tq2Var.p1 = !tq2Var.p1;
                        gj7.w1(tq2Var.a).z5(tq2Var.n1, tq2Var.p1);
                        if (!(view instanceof wfe)) {
                            tq2Var.t1.d.j3.O(false);
                            break;
                        } else {
                            ((wfe) view).getCheckBox().c(tq2Var.p1, true);
                            break;
                        }
                    }
                }
                break;
        }
    }

    @Override // c08
    public final g0g q1(View view, g0g g0gVar) {
        d0g d0gVar = g0gVar.a;
        dx5 f = d0gVar.f(527);
        tq2 tq2Var = this.b;
        tq2Var.M1 = f;
        tq2Var.N1 = d0gVar.f(519);
        tq2Var.y1.j(nm.M(56.0f) + tq2Var.M1.b, tq2Var.M1.d, false);
        tq2Var.A1.invalidate();
        return g0g.b;
    }
}
