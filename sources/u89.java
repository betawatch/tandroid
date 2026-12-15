// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u89 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ v89 b;

    public /* synthetic */ u89(v89 v89Var, byte b) {
        this.a = b;
        this.b = v89Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        v89 v89Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(v89Var.n - translationX), Math.round(v89Var.r - translationY), Math.round(v89Var.s - translationX), Math.round(v89Var.w - translationY), v89Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(v89Var.b0, v89Var.c0, view.getWidth() - v89Var.b0, view.getHeight() - v89Var.d0, ((height - r3) - v89Var.d0) / 2.0f);
                break;
        }
    }
}
