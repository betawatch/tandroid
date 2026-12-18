// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class sf9 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tf9 b;

    public /* synthetic */ sf9(tf9 tf9Var, byte b) {
        this.a = b;
        this.b = tf9Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        tf9 tf9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(tf9Var.n - translationX), Math.round(tf9Var.r - translationY), Math.round(tf9Var.s - translationX), Math.round(tf9Var.w - translationY), tf9Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(tf9Var.e0, tf9Var.f0, view.getWidth() - tf9Var.e0, view.getHeight() - tf9Var.g0, ((height - r3) - tf9Var.g0) / 2.0f);
                break;
        }
    }
}
