// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class i49 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j49 b;

    public /* synthetic */ i49(j49 j49Var, byte b) {
        this.a = b;
        this.b = j49Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        j49 j49Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(j49Var.n - translationX), Math.round(j49Var.r - translationY), Math.round(j49Var.s - translationX), Math.round(j49Var.w - translationY), j49Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(j49Var.b0, j49Var.c0, view.getWidth() - j49Var.b0, view.getHeight() - j49Var.d0, ((height - r3) - j49Var.d0) / 2.0f);
                break;
        }
    }
}
