// default package

import android.animation.AnimatorSet;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gx0 implements tu3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tu3
    public final void a(axa axaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((co) obj).e();
                break;
            case 1:
                u31 u31Var = (u31) obj;
                if (u31Var.d == axaVar) {
                    u31Var.d = null;
                    break;
                }
                break;
            case 2:
                j21 j21Var = (j21) obj;
                if (!z) {
                    j21Var.run();
                    break;
                }
                break;
            case 3:
                mb1 mb1Var = (mb1) obj;
                axa axaVar2 = mb1Var.F;
                if (axaVar2 != null) {
                    axaVar2.d();
                    mb1Var.F = null;
                    break;
                }
                break;
            case 4:
                w22 w22Var = (w22) obj;
                if (w22Var.R3 == axaVar && (animatorSet = w22Var.y) != null && !animatorSet.isRunning()) {
                    no1 no1Var = w22Var.T3;
                    w22Var.T3 = null;
                    if (no1Var != null) {
                        no1Var.run();
                        break;
                    }
                }
                break;
            case 5:
                p52 p52Var = (p52) obj;
                p52Var.x0 = null;
                p52Var.y0 = 1.0f;
                p52Var.A0();
                break;
            case 6:
                ir7 ir7Var = (ir7) obj;
                if (ir7Var.e) {
                    f = ir7Var.b;
                }
                ir7Var.a = f;
                ir7Var.e = false;
                ir7Var.g.q1();
                break;
            case 7:
                f98 f98Var = (f98) obj;
                if (axaVar == f98Var.c) {
                    f98Var.c = null;
                    break;
                }
                break;
            case 8:
                ((dj8) obj).E();
                break;
            case 9:
                uea ueaVar = (uea) obj;
                ueaVar.r = false;
                ueaVar.dismiss();
                break;
            case 10:
                wea weaVar = (wea) obj;
                weaVar.s = false;
                weaVar.r = false;
                if (!z) {
                    axaVar.d();
                }
                if (axaVar == weaVar.f) {
                    weaVar.f = null;
                    break;
                }
                break;
            case 11:
                fla flaVar = (fla) obj;
                flaVar.v1.setVisibility(8);
                flaVar.q2.setVisibility(8);
                dla dlaVar = flaVar.C1;
                dlaVar.f = null;
                dlaVar.f();
                flaVar.s2 = null;
                flaVar.D2 = false;
                break;
            case 12:
                fla flaVar2 = ((nka) obj).d;
                flaVar2.w1.setVisibility(8);
                flaVar2.x1.setVisibility(8);
                flaVar2.p2.setVisibility(8);
                flaVar2.s2 = null;
                break;
            case 13:
                ((ila) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((vzc) obj).f(z, f);
                break;
            default:
                x1d x1dVar = (x1d) obj;
                x1dVar.b0 = null;
                x1dVar.c0 = 1.0f;
                x1dVar.G0();
                break;
        }
    }
}
