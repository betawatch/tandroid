// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p79 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r79 b;

    public /* synthetic */ p79(r79 r79Var, byte b) {
        this.a = b;
        this.b = r79Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        r79 r79Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(r79Var.n - translationX), Math.round(r79Var.r - translationY), Math.round(r79Var.s - translationX), Math.round(r79Var.w - translationY), r79Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(r79Var.b0, r79Var.c0, view.getWidth() - r79Var.b0, view.getHeight() - r79Var.d0, ((height - r3) - r79Var.d0) / 2.0f);
                break;
        }
    }
}
