// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class kj4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public kj4(q7b q7bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = q7bVar;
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
                lj4 lj4Var = (lj4) view;
                lj4Var.b(i == 5 ? 0.0f : -f, i + 1);
                lj4Var.E = 0.0f;
                lj4Var.invalidate();
                break;
            case 1:
                q7b q7bVar = (q7b) view;
                q7bVar.d0 = f;
                if (q7bVar.getValue() != i) {
                    q7bVar.e(q7bVar.getValue());
                }
                q7bVar.invalidate();
                break;
            default:
                ((r5d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ kj4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
