// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class po4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public po4(kjb kjbVar, float f, int i) {
        this.a = (byte) 1;
        this.d = kjbVar;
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
                qo4 qo4Var = (qo4) view;
                qo4Var.b(i == 5 ? 0.0f : -f, i + 1);
                qo4Var.H = 0.0f;
                qo4Var.invalidate();
                break;
            case 1:
                kjb kjbVar = (kjb) view;
                kjbVar.g0 = f;
                if (kjbVar.getValue() != i) {
                    kjbVar.e(kjbVar.getValue());
                }
                kjbVar.invalidate();
                break;
            default:
                ((l4f) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ po4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
