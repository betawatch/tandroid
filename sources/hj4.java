// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public hj4(h7b h7bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = h7bVar;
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
                ij4 ij4Var = (ij4) view;
                ij4Var.b(i == 5 ? 0.0f : -f, i + 1);
                ij4Var.E = 0.0f;
                ij4Var.invalidate();
                break;
            case 1:
                h7b h7bVar = (h7b) view;
                h7bVar.d0 = f;
                if (h7bVar.getValue() != i) {
                    h7bVar.e(h7bVar.getValue());
                }
                h7bVar.invalidate();
                break;
            default:
                ((k5d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ hj4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
