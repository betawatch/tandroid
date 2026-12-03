// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class j88 extends l88 {
    public int H;
    public final /* synthetic */ h98 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j88(h98 h98Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.I = h98Var;
        this.H = 0;
    }

    @Override // l88
    public final void a() {
        h98 h98Var = this.I;
        if (h98Var.getParentActivity() != null) {
            pl.m3(h98Var.getParentActivity(), h98Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = h98Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = h98Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        h98Var.K0();
        h98Var.D0();
    }
}
