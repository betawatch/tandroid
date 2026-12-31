// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a98 extends c98 {
    public int K;
    public final /* synthetic */ w98 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a98(w98 w98Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.L = w98Var;
        this.K = 0;
    }

    @Override // c98
    public final void a() {
        w98 w98Var = this.L;
        if (w98Var.getParentActivity() != null) {
            pm.p3(w98Var.getParentActivity(), w98Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = w98Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = w98Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        w98Var.S0();
        w98Var.L0();
    }
}
