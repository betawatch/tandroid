// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class rl9 extends t31 {
    public final sl9 c;

    public rl9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        sl9 sl9Var = new sl9();
        this.c = sl9Var;
        imageView.setImageDrawable(sl9Var);
    }

    @Override // f31
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        sl9 sl9Var = this.c;
        sl9Var.getClass();
        sl9Var.g = System.currentTimeMillis();
        sl9Var.invalidateSelf();
    }

    @Override // f31
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        sl9 sl9Var = this.c;
        sl9Var.g = -1L;
        sl9Var.invalidateSelf();
    }
}
