// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bi3 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ii3 b;

    public /* synthetic */ bi3(ii3 ii3Var, byte b) {
        this.a = b;
        this.b = ii3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ii3 ii3Var = this.b;
        switch (b) {
            case 0:
                ii3Var.V3 = 1.0f;
                ii3Var.Y3 = null;
                ii3Var.Z3 = null;
                ii3Var.a4 = null;
                ii3Var.invalidate();
                break;
            case 1:
                ii3Var.W3 = 1.0f;
                ii3Var.invalidate();
                break;
            default:
                int i = (ii3Var.S2 ? 1 : 0) + (ii3Var.Q2 ? 2 : 0) + (ii3Var.R2 ? 4 : 0);
                int i2 = ii3Var.v4;
                if (i2 != i) {
                    ii3Var.F(i2, i);
                } else {
                    ii3Var.z4 = false;
                    ii3Var.x4 = i2;
                }
                ii3Var.invalidate();
                break;
        }
    }
}
