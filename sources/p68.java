// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class p68 extends r68 {
    public int H;
    public final /* synthetic */ n78 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p68(n78 n78Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.I = n78Var;
        this.H = 0;
    }

    @Override // r68
    public final void a() {
        n78 n78Var = this.I;
        if (n78Var.getParentActivity() != null) {
            hl.l3(n78Var.getParentActivity(), n78Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = n78Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = n78Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        n78Var.J0();
        n78Var.C0();
    }
}
