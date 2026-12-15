// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dk4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public dk4(y9b y9bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = y9bVar;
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
                ek4 ek4Var = (ek4) view;
                ek4Var.b(i == 5 ? 0.0f : -f, i + 1);
                ek4Var.E = 0.0f;
                ek4Var.invalidate();
                break;
            case 1:
                y9b y9bVar = (y9b) view;
                y9bVar.d0 = f;
                if (y9bVar.getValue() != i) {
                    y9bVar.e(y9bVar.getValue());
                }
                y9bVar.invalidate();
                break;
            default:
                ((g8d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ dk4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
