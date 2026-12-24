// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ls9 extends o51 {
    public final ms9 c;

    public ls9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        ms9 ms9Var = new ms9();
        this.c = ms9Var;
        imageView.setImageDrawable(ms9Var);
    }

    @Override // a51
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        ms9 ms9Var = this.c;
        ms9Var.getClass();
        ms9Var.g = System.currentTimeMillis();
        ms9Var.invalidateSelf();
    }

    @Override // a51
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        ms9 ms9Var = this.c;
        ms9Var.g = -1L;
        ms9Var.invalidateSelf();
    }
}
