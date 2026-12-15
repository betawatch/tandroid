// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ak4 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public ak4(u9b u9bVar, float f, int i) {
        this.a = (byte) 1;
        this.d = u9bVar;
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
                bk4 bk4Var = (bk4) view;
                bk4Var.b(i == 5 ? 0.0f : -f, i + 1);
                bk4Var.E = 0.0f;
                bk4Var.invalidate();
                break;
            case 1:
                u9b u9bVar = (u9b) view;
                u9bVar.d0 = f;
                if (u9bVar.getValue() != i) {
                    u9bVar.e(u9bVar.getValue());
                }
                u9bVar.invalidate();
                break;
            default:
                ((u7d) view).c(i, f, false);
                break;
        }
    }

    public /* synthetic */ ak4(View view, int i, float f, byte b) {
        this.a = b;
        this.d = view;
        this.c = i;
        this.b = f;
    }
}
