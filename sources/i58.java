// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class i58 extends k58 {
    public int H;
    public final /* synthetic */ g68 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i58(g68 g68Var, Context context, kqb kqbVar) {
        super(context, kqbVar);
        this.I = g68Var;
        this.H = 0;
    }

    @Override // k58
    public final void a() {
        g68 g68Var = this.I;
        if (g68Var.getParentActivity() != null) {
            gl.l3(g68Var.getParentActivity(), g68Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = g68Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = g68Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        g68Var.J0();
        g68Var.C0();
    }
}
