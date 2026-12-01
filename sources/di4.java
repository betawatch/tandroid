// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class di4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public di4(z4b z4bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = z4bVar;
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
                ei4 ei4Var = (ei4) view;
                ei4Var.b(i == 5 ? 0.0f : -f, i + 1);
                ei4Var.E = 0.0f;
                ei4Var.invalidate();
                break;
            case 1:
                z4b z4bVar = (z4b) view;
                z4bVar.d0 = f;
                if (z4bVar.getValue() != i) {
                    z4bVar.e(z4bVar.getValue());
                }
                z4bVar.invalidate();
                break;
            default:
                ((u2d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ di4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
