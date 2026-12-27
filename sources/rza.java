// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rza extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s1b b;

    public /* synthetic */ rza(s1b s1bVar, byte b) {
        this.a = b;
        this.b = s1bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        s1b s1bVar = this.b;
        switch (b) {
            case 0:
                s1bVar.C0 = null;
                break;
            default:
                t7 t7Var = s1bVar.e0;
                s1bVar.Y0 = null;
                boolean z = s1bVar.b1;
                o0b[] o0bVarArr = s1bVar.b0;
                if (z) {
                    o0bVarArr[1].setVisibility(8);
                    if (t7Var == null || s1bVar.q()) {
                        s1bVar.f0 = s1bVar.W(0.0f);
                        s1bVar.P1(0.0f);
                    } else {
                        s1bVar.setSearchItemVisibility(s1bVar.y0() ? 8 : 4);
                        s1bVar.f0 = 0.0f;
                    }
                    s1bVar.L1(false);
                    s1bVar.o0 = (byte) 0;
                } else {
                    o0b o0bVar = o0bVarArr[0];
                    o0bVarArr[0] = o0bVarArr[1];
                    o0bVarArr[1] = o0bVar;
                    o0bVar.setVisibility(8);
                    if (t7Var != null && s1bVar.o0 == 2) {
                        s1bVar.setSearchItemVisibility(s1bVar.y0() ? 8 : 4);
                    }
                    s1bVar.o0 = (byte) 0;
                    s1bVar.m1(1.0f, o0bVarArr[0].y);
                    s1bVar.Y0();
                    s1bVar.v1();
                }
                s1bVar.Z0 = false;
                s1bVar.n1 = false;
                s1bVar.m1 = false;
                s1bVar.setHeaderEnabled(true);
                s1bVar.z0.setEnabled(true);
                break;
        }
    }
}
