// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ra9 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sa9 b;

    public /* synthetic */ ra9(sa9 sa9Var, byte b) {
        this.a = b;
        this.b = sa9Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        sa9 sa9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(sa9Var.n - translationX), Math.round(sa9Var.r - translationY), Math.round(sa9Var.s - translationX), Math.round(sa9Var.w - translationY), sa9Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(sa9Var.b0, sa9Var.c0, view.getWidth() - sa9Var.b0, view.getHeight() - sa9Var.d0, ((height - r3) - sa9Var.d0) / 2.0f);
                break;
        }
    }
}
