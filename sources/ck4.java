// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ck4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public ck4(x9b x9bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = x9bVar;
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
                dk4 dk4Var = (dk4) view;
                dk4Var.b(i == 5 ? 0.0f : -f, i + 1);
                dk4Var.E = 0.0f;
                dk4Var.invalidate();
                break;
            case 1:
                x9b x9bVar = (x9b) view;
                x9bVar.d0 = f;
                if (x9bVar.getValue() != i) {
                    x9bVar.e(x9bVar.getValue());
                }
                x9bVar.invalidate();
                break;
            default:
                ((e8d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ ck4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
