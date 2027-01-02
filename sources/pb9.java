// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pb9 extends o31 {
    public final qb9 c;

    public pb9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        qb9 qb9Var = new qb9();
        this.c = qb9Var;
        imageView.setImageDrawable(qb9Var);
    }

    @Override // c31
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        qb9 qb9Var = this.c;
        qb9Var.getClass();
        qb9Var.g = System.currentTimeMillis();
        qb9Var.invalidateSelf();
    }

    @Override // c31
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        qb9 qb9Var = this.c;
        qb9Var.g = -1L;
        qb9Var.invalidateSelf();
    }
}
