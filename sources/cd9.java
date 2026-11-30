// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cd9 extends o21 {
    public final dd9 c;

    public cd9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        dd9 dd9Var = new dd9();
        this.c = dd9Var;
        imageView.setImageDrawable(dd9Var);
    }

    @Override // a21
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        dd9 dd9Var = this.c;
        dd9Var.getClass();
        dd9Var.g = System.currentTimeMillis();
        dd9Var.invalidateSelf();
    }

    @Override // a21
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        dd9 dd9Var = this.c;
        dd9Var.g = -1L;
        dd9Var.invalidateSelf();
    }
}
