// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class aj9 extends f41 {
    public final bj9 c;

    public aj9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        bj9 bj9Var = new bj9();
        this.c = bj9Var;
        imageView.setImageDrawable(bj9Var);
    }

    @Override // s31
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        bj9 bj9Var = this.c;
        bj9Var.getClass();
        bj9Var.g = System.currentTimeMillis();
        bj9Var.invalidateSelf();
    }

    @Override // s31
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        bj9 bj9Var = this.c;
        bj9Var.g = -1L;
        bj9Var.invalidateSelf();
    }
}
