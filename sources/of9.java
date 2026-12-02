// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class of9 extends z21 {
    public final pf9 c;

    public of9(Activity activity, String str) {
        super(activity, null);
        this.b.setText(str);
        this.b.setTranslationY(-1.0f);
        ImageView imageView = this.a;
        pf9 pf9Var = new pf9();
        this.c = pf9Var;
        imageView.setImageDrawable(pf9Var);
    }

    @Override // l21
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        pf9 pf9Var = this.c;
        pf9Var.getClass();
        pf9Var.g = System.currentTimeMillis();
        pf9Var.invalidateSelf();
    }

    @Override // l21
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        pf9 pf9Var = this.c;
        pf9Var.g = -1L;
        pf9Var.invalidateSelf();
    }
}
