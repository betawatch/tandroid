// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tq9 extends o41 {
    public final uq9 c;

    public tq9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        uq9 uq9Var = new uq9();
        this.c = uq9Var;
        imageView.setImageDrawable(uq9Var);
    }

    @Override // a41
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        uq9 uq9Var = this.c;
        uq9Var.getClass();
        uq9Var.g = System.currentTimeMillis();
        uq9Var.invalidateSelf();
    }

    @Override // a41
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        uq9 uq9Var = this.c;
        uq9Var.g = -1L;
        uq9Var.invalidateSelf();
    }
}
