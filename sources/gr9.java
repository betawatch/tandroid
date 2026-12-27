// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gr9 extends h51 {
    public final hr9 c;

    public gr9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        hr9 hr9Var = new hr9();
        this.c = hr9Var;
        imageView.setImageDrawable(hr9Var);
    }

    @Override // t41
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        hr9 hr9Var = this.c;
        hr9Var.getClass();
        hr9Var.g = System.currentTimeMillis();
        hr9Var.invalidateSelf();
    }

    @Override // t41
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        hr9 hr9Var = this.c;
        hr9Var.g = -1L;
        hr9Var.invalidateSelf();
    }
}
