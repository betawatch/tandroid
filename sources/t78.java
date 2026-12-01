// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class t78 extends v78 {
    public int H;
    public final /* synthetic */ r88 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t78(r88 r88Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.I = r88Var;
        this.H = 0;
    }

    @Override // v78
    public final void a() {
        r88 r88Var = this.I;
        if (r88Var.getParentActivity() != null) {
            gl.l3(r88Var.getParentActivity(), r88Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.H != actionBarButtonColor) {
            ImageView imageView = r88Var.K;
            if (imageView != null) {
                this.H = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = r88Var.L;
            if (imageView2 != null) {
                this.H = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        r88Var.K0();
        r88Var.D0();
    }
}
