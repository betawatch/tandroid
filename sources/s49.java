// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s49 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t49 b;

    public /* synthetic */ s49(t49 t49Var, byte b) {
        this.a = b;
        this.b = t49Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        t49 t49Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(t49Var.n - translationX), Math.round(t49Var.r - translationY), Math.round(t49Var.s - translationX), Math.round(t49Var.w - translationY), t49Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(t49Var.e0, t49Var.f0, view.getWidth() - t49Var.e0, view.getHeight() - t49Var.g0, ((height - r3) - t49Var.g0) / 2.0f);
                break;
        }
    }
}
