// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hh4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public hh4(v2b v2bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = v2bVar;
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
                ih4 ih4Var = (ih4) view;
                ih4Var.b(i == 5 ? 0.0f : -f, i + 1);
                ih4Var.E = 0.0f;
                ih4Var.invalidate();
                break;
            case 1:
                v2b v2bVar = (v2b) view;
                v2bVar.d0 = f;
                if (v2bVar.getValue() != i) {
                    v2bVar.e(v2bVar.getValue());
                }
                v2bVar.invalidate();
                break;
            default:
                ((l0d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ hh4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
