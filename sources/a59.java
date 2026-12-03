// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a59 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b59 b;

    public /* synthetic */ a59(b59 b59Var, byte b) {
        this.a = b;
        this.b = b59Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        b59 b59Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(b59Var.n - translationX), Math.round(b59Var.r - translationY), Math.round(b59Var.s - translationX), Math.round(b59Var.w - translationY), b59Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(b59Var.b0, b59Var.c0, view.getWidth() - b59Var.b0, view.getHeight() - b59Var.d0, ((height - r3) - b59Var.d0) / 2.0f);
                break;
        }
    }
}
