// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class s78 extends u78 {
    public int H;
    public final /* synthetic */ q88 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s78(q88 q88Var, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.I = q88Var;
        this.H = 0;
    }

    @Override // u78
    public final void a() {
        q88 q88Var = this.I;
        if (q88Var.getParentActivity() != null) {
            gl.l3(q88Var.getParentActivity(), q88Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = q88Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = q88Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        q88Var.J0();
        q88Var.C0();
    }
}
