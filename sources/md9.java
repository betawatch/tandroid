// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class md9 extends n31 {
    public final nd9 c;

    public md9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        nd9 nd9Var = new nd9();
        this.c = nd9Var;
        imageView.setImageDrawable(nd9Var);
    }

    @Override // z21
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        nd9 nd9Var = this.c;
        nd9Var.getClass();
        nd9Var.g = System.currentTimeMillis();
        nd9Var.invalidateSelf();
    }

    @Override // z21
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        nd9 nd9Var = this.c;
        nd9Var.g = -1L;
        nd9Var.invalidateSelf();
    }
}
