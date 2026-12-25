// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ej8 extends gj8 {
    public int K;
    public final /* synthetic */ ck8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej8(ck8 ck8Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.L = ck8Var;
        this.K = 0;
    }

    @Override // gj8
    public final void a() {
        ck8 ck8Var = this.L;
        if (ck8Var.getParentActivity() != null) {
            cn.o3(ck8Var.getParentActivity(), ck8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = ck8Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = ck8Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        ck8Var.S0();
        ck8Var.L0();
    }
}
