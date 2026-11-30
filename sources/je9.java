// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class je9 extends o21 {
    public final ke9 c;

    public je9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        ke9 ke9Var = new ke9();
        this.c = ke9Var;
        imageView.setImageDrawable(ke9Var);
    }

    @Override // a21
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        ke9 ke9Var = this.c;
        ke9Var.getClass();
        ke9Var.g = System.currentTimeMillis();
        ke9Var.invalidateSelf();
    }

    @Override // a21
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        ke9 ke9Var = this.c;
        ke9Var.g = -1L;
        ke9Var.invalidateSelf();
    }
}
