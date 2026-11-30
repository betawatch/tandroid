// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class g39 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h39 b;

    public /* synthetic */ g39(h39 h39Var, byte b) {
        this.a = b;
        this.b = h39Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        h39 h39Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(h39Var.n - translationX), Math.round(h39Var.r - translationY), Math.round(h39Var.s - translationX), Math.round(h39Var.w - translationY), h39Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(h39Var.b0, h39Var.c0, view.getWidth() - h39Var.b0, view.getHeight() - h39Var.d0, ((height - r3) - h39Var.d0) / 2.0f);
                break;
        }
    }
}
