// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ux0 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ux0(Object obj, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        int i;
        mf9 adapter;
        byte b = this.a;
        Object obj = this.d;
        int i2 = this.c;
        int i3 = this.b;
        switch (b) {
            case 0:
                fy0 fy0Var = (fy0) obj;
                fy0Var.T = vo2.f(1.0f, i3, i2);
                fy0Var.i();
                break;
            case 1:
                cf5 cf5Var = (cf5) obj;
                cf5Var.M = i3;
                cf5Var.N = i2;
                cf5Var.G.setColorFilter(new PorterDuffColorFilter(cf5Var.M, PorterDuff.Mode.MULTIPLY));
                cf5Var.F.setColor(cf5Var.M);
                cf5Var.r.setColor(cf5Var.N);
                cf5Var.K.d(vo2.o(cf5Var.N, 38));
                break;
            case 2:
                yf5 yf5Var = (yf5) obj;
                yf5Var.B0 = i3;
                yf5Var.C0 = i3;
                yf5Var.D0 = i2;
                yf5Var.T.setColor(i2);
                if (yf5Var.S > 0.0f) {
                    yf5Var.invalidate();
                    break;
                }
                break;
            case 3:
                kra kraVar = (kra) obj;
                eqa[] eqaVarArr = kraVar.n0;
                kraVar.M1.e();
                kraVar.r1 = false;
                int[] iArr = kraVar.p1;
                iArr[i3] = i2;
                for (int i4 = 0; i4 < eqaVarArr.length; i4++) {
                    eqa eqaVar = eqaVarArr[i4];
                    if (eqaVar != null && eqaVar.h != null && (((i = eqaVar.F) == 0 || kra.m0(i)) && (adapter = eqaVarArr[i4].h.getAdapter()) != null)) {
                        int b2 = adapter.b();
                        if (i4 == 0) {
                            kraVar.w1[0].g(false);
                        }
                        eqaVarArr[i4].x.x1(iArr[i3]);
                        eqaVarArr[i4].h.c0();
                        if (adapter.b() == b2) {
                            bm.Y3(eqaVarArr[i4].h);
                        } else {
                            adapter.f();
                        }
                        eqaVarArr[i4].n.setVisibility(8);
                    }
                }
                kraVar.i1();
                break;
            default:
                if (i3 != i2) {
                    ((gkb) obj).Q(i3, i2);
                    break;
                }
                break;
        }
    }
}
