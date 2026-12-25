// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class lr9 extends m51 {
    public final mr9 c;

    public lr9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        mr9 mr9Var = new mr9();
        this.c = mr9Var;
        imageView.setImageDrawable(mr9Var);
    }

    @Override // y41
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        mr9 mr9Var = this.c;
        mr9Var.getClass();
        mr9Var.g = System.currentTimeMillis();
        mr9Var.invalidateSelf();
    }

    @Override // y41
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        mr9 mr9Var = this.c;
        mr9Var.g = -1L;
        mr9Var.invalidateSelf();
    }
}
