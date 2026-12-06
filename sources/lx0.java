// default package

import android.animation.AnimatorSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx0 implements xu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // xu3
    public final void a(jxa jxaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((io) obj).e();
                break;
            case 1:
                z31 z31Var = (z31) obj;
                if (z31Var.d == jxaVar) {
                    z31Var.d = null;
                    break;
                }
                break;
            case 2:
                o21 o21Var = (o21) obj;
                if (!z) {
                    o21Var.run();
                    break;
                }
                break;
            case 3:
                rb1 rb1Var = (rb1) obj;
                jxa jxaVar2 = rb1Var.F;
                if (jxaVar2 != null) {
                    jxaVar2.d();
                    rb1Var.F = null;
                    break;
                }
                break;
            case 4:
                b32 b32Var = (b32) obj;
                if (b32Var.R3 == jxaVar && (animatorSet = b32Var.y) != null && !animatorSet.isRunning()) {
                    to1 to1Var = b32Var.T3;
                    b32Var.T3 = null;
                    if (to1Var != null) {
                        to1Var.run();
                        break;
                    }
                }
                break;
            case 5:
                u52 u52Var = (u52) obj;
                u52Var.x0 = null;
                u52Var.y0 = 1.0f;
                u52Var.A0();
                break;
            case 6:
                or7 or7Var = (or7) obj;
                if (or7Var.e) {
                    f = or7Var.b;
                }
                or7Var.a = f;
                or7Var.e = false;
                or7Var.g.t1();
                break;
            case 7:
                m98 m98Var = (m98) obj;
                if (jxaVar == m98Var.c) {
                    m98Var.c = null;
                    break;
                }
                break;
            case 8:
                ((lj8) obj).E();
                break;
            case 9:
                ffa ffaVar = (ffa) obj;
                ffaVar.r = false;
                ffaVar.dismiss();
                break;
            case 10:
                hfa hfaVar = (hfa) obj;
                hfaVar.s = false;
                hfaVar.r = false;
                if (!z) {
                    jxaVar.d();
                }
                if (jxaVar == hfaVar.f) {
                    hfaVar.f = null;
                    break;
                }
                break;
            case 11:
                qla qlaVar = (qla) obj;
                qlaVar.v1.setVisibility(8);
                qlaVar.q2.setVisibility(8);
                ola olaVar = qlaVar.C1;
                olaVar.f = null;
                olaVar.f();
                qlaVar.s2 = null;
                qlaVar.D2 = false;
                break;
            case 12:
                qla qlaVar2 = ((yka) obj).d;
                qlaVar2.w1.setVisibility(8);
                qlaVar2.x1.setVisibility(8);
                qlaVar2.p2.setVisibility(8);
                qlaVar2.s2 = null;
                break;
            case 13:
                ((tla) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((c0d) obj).f(z, f);
                break;
            default:
                e2d e2dVar = (e2d) obj;
                e2dVar.b0 = null;
                e2dVar.c0 = 1.0f;
                e2dVar.G0();
                break;
        }
    }
}
