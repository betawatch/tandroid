// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ac8 extends cc8 {
    public int H;
    public final /* synthetic */ yc8 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ac8(yc8 yc8Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.I = yc8Var;
        this.H = 0;
    }

    @Override // cc8
    public final void a() {
        yc8 yc8Var = this.I;
        if (yc8Var.getParentActivity() != null) {
            bm.n3(yc8Var.getParentActivity(), yc8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = yc8Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = yc8Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        yc8Var.L0();
        yc8Var.E0();
    }
}
