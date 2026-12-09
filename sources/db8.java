// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class db8 extends fb8 {
    public int H;
    public final /* synthetic */ bc8 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db8(bc8 bc8Var, Context context, iwb iwbVar) {
        super(context, iwbVar);
        this.I = bc8Var;
        this.H = 0;
    }

    @Override // fb8
    public final void a() {
        bc8 bc8Var = this.I;
        if (bc8Var.getParentActivity() != null) {
            bm.n3(bc8Var.getParentActivity(), bc8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = bc8Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = bc8Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        bc8Var.K0();
        bc8Var.D0();
    }
}
