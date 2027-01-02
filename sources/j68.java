// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class j68 extends l68 {
    public int K;
    public final /* synthetic */ d78 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j68(d78 d78Var, Context context, ave aveVar) {
        super(context, aveVar);
        this.L = d78Var;
        this.K = 0;
    }

    @Override // l68
    public final void a() {
        d78 d78Var = this.L;
        if (d78Var.getParentActivity() != null) {
            pm.p3(d78Var.getParentActivity(), d78Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = d78Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = d78Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        d78Var.S0();
        d78Var.L0();
    }
}
