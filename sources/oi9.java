// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class oi9 extends w31 {
    public final pi9 c;

    public oi9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        pi9 pi9Var = new pi9();
        this.c = pi9Var;
        imageView.setImageDrawable(pi9Var);
    }

    @Override // i31
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        pi9 pi9Var = this.c;
        pi9Var.getClass();
        pi9Var.g = System.currentTimeMillis();
        pi9Var.invalidateSelf();
    }

    @Override // i31
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        pi9 pi9Var = this.c;
        pi9Var.g = -1L;
        pi9Var.invalidateSelf();
    }
}
