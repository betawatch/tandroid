// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class a0b extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a2b b;

    public /* synthetic */ a0b(a2b a2bVar, byte b) {
        this.a = b;
        this.b = a2bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        a2b a2bVar = this.b;
        switch (b) {
            case 0:
                a2bVar.C0 = null;
                break;
            default:
                t7 t7Var = a2bVar.e0;
                a2bVar.Y0 = null;
                boolean z = a2bVar.b1;
                w0b[] w0bVarArr = a2bVar.b0;
                if (z) {
                    w0bVarArr[1].setVisibility(8);
                    if (t7Var == null || a2bVar.q()) {
                        a2bVar.f0 = a2bVar.W(0.0f);
                        a2bVar.P1(0.0f);
                    } else {
                        a2bVar.setSearchItemVisibility(a2bVar.y0() ? 8 : 4);
                        a2bVar.f0 = 0.0f;
                    }
                    a2bVar.L1(false);
                    a2bVar.o0 = (byte) 0;
                } else {
                    w0b w0bVar = w0bVarArr[0];
                    w0bVarArr[0] = w0bVarArr[1];
                    w0bVarArr[1] = w0bVar;
                    w0bVar.setVisibility(8);
                    if (t7Var != null && a2bVar.o0 == 2) {
                        a2bVar.setSearchItemVisibility(a2bVar.y0() ? 8 : 4);
                    }
                    a2bVar.o0 = (byte) 0;
                    a2bVar.m1(1.0f, w0bVarArr[0].y);
                    a2bVar.Y0();
                    a2bVar.v1();
                }
                a2bVar.Z0 = false;
                a2bVar.n1 = false;
                a2bVar.m1 = false;
                a2bVar.setHeaderEnabled(true);
                a2bVar.z0.setEnabled(true);
                break;
        }
    }
}
