// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dg9 extends l31 {
    public final eg9 c;

    public dg9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        eg9 eg9Var = new eg9();
        this.c = eg9Var;
        imageView.setImageDrawable(eg9Var);
    }

    @Override // x21
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        eg9 eg9Var = this.c;
        eg9Var.getClass();
        eg9Var.g = System.currentTimeMillis();
        eg9Var.invalidateSelf();
    }

    @Override // x21
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        eg9 eg9Var = this.c;
        eg9Var.g = -1L;
        eg9Var.invalidateSelf();
    }
}
