// default package

import android.animation.AnimatorSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx0 implements zu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zu3
    public final void a(zxa zxaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((po) obj).e();
                break;
            case 1:
                e41 e41Var = (e41) obj;
                if (e41Var.d == zxaVar) {
                    e41Var.d = null;
                    break;
                }
                break;
            case 2:
                t21 t21Var = (t21) obj;
                if (!z) {
                    t21Var.run();
                    break;
                }
                break;
            case 3:
                wb1 wb1Var = (wb1) obj;
                zxa zxaVar2 = wb1Var.F;
                if (zxaVar2 != null) {
                    zxaVar2.d();
                    wb1Var.F = null;
                    break;
                }
                break;
            case 4:
                b32 b32Var = (b32) obj;
                if (b32Var.R3 == zxaVar && (animatorSet = b32Var.y) != null && !animatorSet.isRunning()) {
                    wo1 wo1Var = b32Var.T3;
                    b32Var.T3 = null;
                    if (wo1Var != null) {
                        wo1Var.run();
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
                js7 js7Var = (js7) obj;
                if (js7Var.e) {
                    f = js7Var.b;
                }
                js7Var.a = f;
                js7Var.e = false;
                js7Var.g.y1();
                break;
            case 7:
                ia8 ia8Var = (ia8) obj;
                if (zxaVar == ia8Var.c) {
                    ia8Var.c = null;
                    break;
                }
                break;
            case 8:
                ((ik8) obj).E();
                break;
            case 9:
                sfa sfaVar = (sfa) obj;
                sfaVar.r = false;
                sfaVar.dismiss();
                break;
            case 10:
                ufa ufaVar = (ufa) obj;
                ufaVar.s = false;
                ufaVar.r = false;
                if (!z) {
                    zxaVar.d();
                }
                if (zxaVar == ufaVar.f) {
                    ufaVar.f = null;
                    break;
                }
                break;
            case 11:
                gma gmaVar = (gma) obj;
                gmaVar.v1.setVisibility(8);
                gmaVar.q2.setVisibility(8);
                ema emaVar = gmaVar.C1;
                emaVar.f = null;
                emaVar.f();
                gmaVar.s2 = null;
                gmaVar.D2 = false;
                break;
            case 12:
                gma gmaVar2 = ((nla) obj).d;
                gmaVar2.w1.setVisibility(8);
                gmaVar2.x1.setVisibility(8);
                gmaVar2.p2.setVisibility(8);
                gmaVar2.s2 = null;
                break;
            case 13:
                ((jma) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((m0d) obj).f(z, f);
                break;
            default:
                p2d p2dVar = (p2d) obj;
                p2dVar.b0 = null;
                p2dVar.c0 = 1.0f;
                p2dVar.H0();
                break;
        }
    }
}
