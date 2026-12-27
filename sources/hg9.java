// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hg9 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig9 b;

    public /* synthetic */ hg9(ig9 ig9Var, byte b) {
        this.a = b;
        this.b = ig9Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        ig9 ig9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(ig9Var.n - translationX), Math.round(ig9Var.r - translationY), Math.round(ig9Var.s - translationX), Math.round(ig9Var.w - translationY), ig9Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(ig9Var.e0, ig9Var.f0, view.getWidth() - ig9Var.e0, view.getHeight() - ig9Var.g0, ((height - r3) - ig9Var.g0) / 2.0f);
                break;
        }
    }
}
