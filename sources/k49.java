// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class k49 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l49 b;

    public /* synthetic */ k49(l49 l49Var, byte b) {
        this.a = b;
        this.b = l49Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        l49 l49Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(l49Var.n - translationX), Math.round(l49Var.r - translationY), Math.round(l49Var.s - translationX), Math.round(l49Var.w - translationY), l49Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(l49Var.b0, l49Var.c0, view.getWidth() - l49Var.b0, view.getHeight() - l49Var.d0, ((height - r3) - l49Var.d0) / 2.0f);
                break;
        }
    }
}
