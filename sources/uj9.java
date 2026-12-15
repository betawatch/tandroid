// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class uj9 extends w31 {
    public final vj9 c;

    public uj9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        vj9 vj9Var = new vj9();
        this.c = vj9Var;
        imageView.setImageDrawable(vj9Var);
    }

    @Override // i31
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        vj9 vj9Var = this.c;
        vj9Var.getClass();
        vj9Var.g = System.currentTimeMillis();
        vj9Var.invalidateSelf();
    }

    @Override // i31
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        vj9 vj9Var = this.c;
        vj9Var.g = -1L;
        vj9Var.invalidateSelf();
    }
}
