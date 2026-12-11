// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public oj4(h8b h8bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = h8bVar;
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
                pj4 pj4Var = (pj4) view;
                pj4Var.b(i == 5 ? 0.0f : -f, i + 1);
                pj4Var.E = 0.0f;
                pj4Var.invalidate();
                break;
            case 1:
                h8b h8bVar = (h8b) view;
                h8bVar.d0 = f;
                if (h8bVar.getValue() != i) {
                    h8bVar.e(h8bVar.getValue());
                }
                h8bVar.invalidate();
                break;
            default:
                ((a6d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ oj4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
