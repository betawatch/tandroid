// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gh9 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh9 b;

    public /* synthetic */ gh9(hh9 hh9Var, byte b) {
        this.a = b;
        this.b = hh9Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        hh9 hh9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(hh9Var.n - translationX), Math.round(hh9Var.r - translationY), Math.round(hh9Var.s - translationX), Math.round(hh9Var.w - translationY), hh9Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(hh9Var.e0, hh9Var.f0, view.getWidth() - hh9Var.e0, view.getHeight() - hh9Var.g0, ((height - r3) - hh9Var.g0) / 2.0f);
                break;
        }
    }
}
