// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rd8 extends td8 {
    public int H;
    public final /* synthetic */ oe8 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd8(oe8 oe8Var, Context context, k0c k0cVar) {
        super(context, k0cVar);
        this.I = oe8Var;
        this.H = 0;
    }

    @Override // td8
    public final void a() {
        oe8 oe8Var = this.I;
        if (oe8Var.getParentActivity() != null) {
            bm.o3(oe8Var.getParentActivity(), oe8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = oe8Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = oe8Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        oe8Var.L0();
        oe8Var.E0();
    }
}
