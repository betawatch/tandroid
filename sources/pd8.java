// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.widget.ImageView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class pd8 extends rd8 {
    public int K;
    public final /* synthetic */ ne8 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd8(ne8 ne8Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.L = ne8Var;
        this.K = 0;
    }

    @Override // rd8
    public final void a() {
        ne8 ne8Var = this.L;
        if (ne8Var.getParentActivity() != null) {
            nm.p3(ne8Var.getParentActivity(), ne8Var.isLightStatusBar());
        }
        int actionBarButtonColor = getActionBarButtonColor();
        if (this.K != actionBarButtonColor) {
            ImageView imageView = ne8Var.N;
            if (imageView != null) {
                this.K = actionBarButtonColor;
                imageView.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
            ImageView imageView2 = ne8Var.O;
            if (imageView2 != null) {
                this.K = actionBarButtonColor;
                imageView2.setColorFilter(new PorterDuffColorFilter(actionBarButtonColor, PorterDuff.Mode.SRC_IN));
            }
        }
        ne8Var.S0();
        ne8Var.L0();
    }
}
