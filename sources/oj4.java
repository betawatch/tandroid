// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public oj4(m8b m8bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = m8bVar;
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
                m8b m8bVar = (m8b) view;
                m8bVar.d0 = f;
                if (m8bVar.getValue() != i) {
                    m8bVar.e(m8bVar.getValue());
                }
                m8bVar.invalidate();
                break;
            default:
                ((k6d) view).c(i, f, false);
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
