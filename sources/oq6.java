// default package

import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oq6 implements Runnable {
    public final /* synthetic */ yq6 a;

    public oq6(yq6 yq6Var) {
        this.a = yq6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yq6 yq6Var = this.a;
        if (yq6Var.b == null) {
            return;
        }
        for (int i = 0; i < yq6Var.b.getChildCount(); i++) {
            View childAt = yq6Var.b.getChildAt(i);
            if (childAt instanceof vq6) {
                vq6 vq6Var = (vq6) childAt;
                if (vq6Var.J) {
                    vq6Var.b(vq6Var.n, vq6Var.r);
                }
            }
        }
        bm.g3(this, 500L);
    }
}
