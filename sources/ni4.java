// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ni4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public ni4(b3b b3bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = b3bVar;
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
                oi4 oi4Var = (oi4) view;
                oi4Var.b(i == 5 ? 0.0f : -f, i + 1);
                oi4Var.H = 0.0f;
                oi4Var.invalidate();
                break;
            case 1:
                b3b b3bVar = (b3b) view;
                b3bVar.g0 = f;
                if (b3bVar.getValue() != i) {
                    b3bVar.e(b3bVar.getValue());
                }
                b3bVar.invalidate();
                break;
            default:
                ((j6g) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ ni4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
