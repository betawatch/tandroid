// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class cc8 extends ec8 {
    public int H;
    public final /* synthetic */ ad8 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc8(ad8 ad8Var, Context context, cyb cybVar) {
        super(context, cybVar);
        this.I = ad8Var;
        this.H = 0;
    }

    @Override // ec8
    public final void a() {
        ad8 ad8Var = this.I;
        if (ad8Var.getParentActivity() != null) {
            bm.n3(ad8Var.getParentActivity(), ad8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = ad8Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = ad8Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        ad8Var.L0();
        ad8Var.E0();
    }
}
