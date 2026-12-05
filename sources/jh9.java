// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jh9 extends m31 {
    public final kh9 c;

    public jh9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        kh9 kh9Var = new kh9();
        this.c = kh9Var;
        imageView.setImageDrawable(kh9Var);
    }

    @Override // y21
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        kh9 kh9Var = this.c;
        kh9Var.getClass();
        kh9Var.g = System.currentTimeMillis();
        kh9Var.invalidateSelf();
    }

    @Override // y21
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        kh9 kh9Var = this.c;
        kh9Var.g = -1L;
        kh9Var.invalidateSelf();
    }
}
