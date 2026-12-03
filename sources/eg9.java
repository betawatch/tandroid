// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class eg9 extends m31 {
    public final fg9 c;

    public eg9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        fg9 fg9Var = new fg9();
        this.c = fg9Var;
        imageView.setImageDrawable(fg9Var);
    }

    @Override // y21
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        fg9 fg9Var = this.c;
        fg9Var.getClass();
        fg9Var.g = System.currentTimeMillis();
        fg9Var.invalidateSelf();
    }

    @Override // y21
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        fg9 fg9Var = this.c;
        fg9Var.g = -1L;
        fg9Var.invalidateSelf();
    }
}
