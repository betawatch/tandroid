// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ci4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public ci4(a5b a5bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = a5bVar;
        this.b = f;
        this.c = i;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        float f = this.b;
        int i = this.c;
        View view = this.d;
        switch (b) {
            case 0:
                di4 di4Var = (di4) view;
                di4Var.b(i == 5 ? 0.0f : -f, i + 1);
                di4Var.E = 0.0f;
                di4Var.invalidate();
                break;
            case 1:
                a5b a5bVar = (a5b) view;
                a5bVar.d0 = f;
                if (a5bVar.getValue() != i) {
                    a5bVar.e(a5bVar.getValue());
                }
                a5bVar.invalidate();
                break;
            default:
                ((v2d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ ci4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
