// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dk4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public dk4(aab aabVar, float f, int i) {
        this.a = (byte) 1;
        this.d = aabVar;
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
                aab aabVar = (aab) view;
                aabVar.d0 = f;
                if (aabVar.getValue() != i) {
                    aabVar.e(aabVar.getValue());
                }
                aabVar.invalidate();
                break;
            default:
                ((i8d) view).c(i, f, false);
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
