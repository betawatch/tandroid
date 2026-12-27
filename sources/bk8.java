// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class bk8 extends dk8 {
    public int K;
    public final /* synthetic */ yk8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk8(yk8 yk8Var, Context context, krd krdVar) {
        super(context, krdVar);
        this.L = yk8Var;
        this.K = 0;
    }

    @Override // dk8
    public final void a() {
        yk8 yk8Var = this.L;
        if (yk8Var.getParentActivity() != null) {
            an.p3(yk8Var.getParentActivity(), yk8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = yk8Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = yk8Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        yk8Var.S0();
        yk8Var.L0();
    }
}
