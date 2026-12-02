// default package

import android.app.Activity;
import android.widget.ImageView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class eg9 extends l31 {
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

    @Override // x21
    public final void onEnterTransitionEnd() {
        super.onEnterTransitionEnd();
        fg9 fg9Var = this.c;
        fg9Var.getClass();
        fg9Var.g = System.currentTimeMillis();
        fg9Var.invalidateSelf();
    }

    @Override // x21
    public final void onExitTransitionEnd() {
        super.onExitTransitionEnd();
        fg9 fg9Var = this.c;
        fg9Var.g = -1L;
        fg9Var.invalidateSelf();
    }
}
