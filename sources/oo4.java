// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class oo4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public oo4(lib libVar, float f, int i) {
        this.a = (byte) 1;
        this.d = libVar;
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
                po4 po4Var = (po4) view;
                po4Var.b(i == 5 ? 0.0f : -f, i + 1);
                po4Var.H = 0.0f;
                po4Var.invalidate();
                break;
            case 1:
                lib libVar = (lib) view;
                libVar.g0 = f;
                if (libVar.getValue() != i) {
                    libVar.e(libVar.getValue());
                }
                libVar.invalidate();
                break;
            default:
                ((v2f) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ oo4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
