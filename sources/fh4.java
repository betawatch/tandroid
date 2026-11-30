// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fh4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public fh4(v3b v3bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = v3bVar;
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
                gh4 gh4Var = (gh4) view;
                gh4Var.b(i == 5 ? 0.0f : -f, i + 1);
                gh4Var.E = 0.0f;
                gh4Var.invalidate();
                break;
            case 1:
                v3b v3bVar = (v3b) view;
                v3bVar.d0 = f;
                if (v3bVar.getValue() != i) {
                    v3bVar.e(v3bVar.getValue());
                }
                v3bVar.invalidate();
                break;
            default:
                ((r1d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ fh4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
