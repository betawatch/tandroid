// default package

import android.animation.AnimatorSet;
import java.util.Arrays;
import java.util.Iterator;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fx0 implements ru3 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ fx0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ru3
    public final void a(mva mvaVar, boolean z, float f, float f2) {
        AnimatorSet animatorSet;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((bo) obj).e();
                break;
            case 1:
                t31 t31Var = (t31) obj;
                if (t31Var.d == mvaVar) {
                    t31Var.d = null;
                    break;
                }
                break;
            case 2:
                i21 i21Var = (i21) obj;
                if (!z) {
                    i21Var.run();
                    break;
                }
                break;
            case 3:
                lb1 lb1Var = (lb1) obj;
                mva mvaVar2 = lb1Var.F;
                if (mvaVar2 != null) {
                    mvaVar2.d();
                    lb1Var.F = null;
                    break;
                }
                break;
            case 4:
                w22 w22Var = (w22) obj;
                if (w22Var.R3 == mvaVar && (animatorSet = w22Var.y) != null && !animatorSet.isRunning()) {
                    po1 po1Var = w22Var.T3;
                    w22Var.T3 = null;
                    if (po1Var != null) {
                        po1Var.run();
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
                uq7 uq7Var = (uq7) obj;
                if (uq7Var.e) {
                    f = uq7Var.b;
                }
                uq7Var.a = f;
                uq7Var.e = false;
                wq7 wq7Var = uq7Var.f;
                tq7[] tq7VarArr = wq7Var.b;
                uq7 uq7Var2 = wq7Var.V;
                if (!wq7Var.h) {
                    wq7Var.V0();
                    if (!uq7Var2.b()) {
                        Iterator it = wq7Var.W.values().iterator();
                        boolean z2 = false;
                        while (it.hasNext()) {
                            uq7 uq7Var3 = (uq7) it.next();
                            if (uq7Var3.b()) {
                                z2 = true;
                            } else if (uq7Var3.b == uq7Var2.b) {
                                it.remove();
                            }
                        }
                        Iterator it2 = wq7Var.X.values().iterator();
                        while (it2.hasNext()) {
                            z2 |= ((uq7) it2.next()).b();
                        }
                        if (!z2) {
                            Arrays.fill(wq7Var.Y, (Object) null);
                            for (tq7 tq7Var : tq7VarArr) {
                                sq7 sq7Var = tq7Var.g;
                                if (np8.A(sq7Var)) {
                                    int i = sq7.w3;
                                    sq7Var.S1();
                                }
                            }
                            for (int i2 = 0; i2 < tq7VarArr.length; i2++) {
                                wq7Var.b1(i2);
                                wq7Var.Z0(i2);
                            }
                            break;
                        }
                    }
                }
                break;
            case 7:
                w78 w78Var = (w78) obj;
                if (mvaVar == w78Var.c) {
                    w78Var.c = null;
                    break;
                }
                break;
            case 8:
                ((vh8) obj).E();
                break;
            case 9:
                mda mdaVar = (mda) obj;
                mdaVar.q = false;
                mdaVar.dismiss();
                break;
            case 10:
                oda odaVar = (oda) obj;
                odaVar.s = false;
                odaVar.r = false;
                if (!z) {
                    mvaVar.d();
                }
                if (mvaVar == odaVar.f) {
                    odaVar.f = null;
                    break;
                }
                break;
            case 11:
                yja yjaVar = (yja) obj;
                yjaVar.v1.setVisibility(8);
                yjaVar.q2.setVisibility(8);
                wja wjaVar = yjaVar.C1;
                wjaVar.f = null;
                wjaVar.f();
                yjaVar.s2 = null;
                yjaVar.D2 = false;
                break;
            case 12:
                yja yjaVar2 = ((gja) obj).d;
                yjaVar2.w1.setVisibility(8);
                yjaVar2.x1.setVisibility(8);
                yjaVar2.p2.setVisibility(8);
                yjaVar2.s2 = null;
                break;
            case 13:
                ((bka) obj).c.setTag(R.id.spring_tag, null);
                break;
            case 14:
                ((eyc) obj).f(z, f);
                break;
            default:
                j0d j0dVar = (j0d) obj;
                j0dVar.b0 = null;
                j0dVar.c0 = 1.0f;
                j0dVar.G0();
                break;
        }
    }
}
