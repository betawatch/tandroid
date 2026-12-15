// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class tj9 extends w31 {
    public final uj9 c;

    public tj9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        uj9 uj9Var = new uj9();
        this.c = uj9Var;
        imageView.setImageDrawable(uj9Var);
    }

    @Override // i31
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        uj9 uj9Var = this.c;
        uj9Var.getClass();
        uj9Var.g = System.currentTimeMillis();
        uj9Var.invalidateSelf();
    }

    @Override // i31
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        uj9 uj9Var = this.c;
        uj9Var.g = -1L;
        uj9Var.invalidateSelf();
    }
}
