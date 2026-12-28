// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class h89 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i89 b;

    public /* synthetic */ h89(i89 i89Var, byte b) {
        this.a = b;
        this.b = i89Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        i89 i89Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(i89Var.n - translationX), Math.round(i89Var.r - translationY), Math.round(i89Var.s - translationX), Math.round(i89Var.w - translationY), i89Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(i89Var.e0, i89Var.f0, view.getWidth() - i89Var.e0, view.getHeight() - i89Var.g0, ((height - r3) - i89Var.g0) / 2.0f);
                break;
        }
    }
}
