// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class bm6 implements Runnable {
    public final /* synthetic */ lm6 a;

    public bm6(lm6 lm6Var) {
        this.a = lm6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lm6 lm6Var = this.a;
        if (lm6Var.b == null) {
            return;
        }
        for (int i = 0; i < lm6Var.b.getChildCount(); i++) {
            View childAt = lm6Var.b.getChildAt(i);
            if (childAt instanceof im6) {
                im6 im6Var = (im6) childAt;
                if (im6Var.J) {
                    im6Var.b(im6Var.n, im6Var.r);
                }
            }
        }
        hl.e3(this, 500L);
    }
}
