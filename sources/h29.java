// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class h29 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ i29 b;

    public /* synthetic */ h29(i29 i29Var, byte b) {
        this.a = b;
        this.b = i29Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        i29 i29Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(i29Var.n - translationX), Math.round(i29Var.r - translationY), Math.round(i29Var.s - translationX), Math.round(i29Var.w - translationY), i29Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(i29Var.b0, i29Var.c0, view.getWidth() - i29Var.b0, view.getHeight() - i29Var.d0, ((height - r3) - i29Var.d0) / 2.0f);
                break;
        }
    }
}
