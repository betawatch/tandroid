// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class b59 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c59 b;

    public /* synthetic */ b59(c59 c59Var, byte b) {
        this.a = b;
        this.b = c59Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        c59 c59Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(c59Var.n - translationX), Math.round(c59Var.r - translationY), Math.round(c59Var.s - translationX), Math.round(c59Var.w - translationY), c59Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(c59Var.b0, c59Var.c0, view.getWidth() - c59Var.b0, view.getHeight() - c59Var.d0, ((height - r3) - c59Var.d0) / 2.0f);
                break;
        }
    }
}
