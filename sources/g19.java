// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g19 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h19 b;

    public /* synthetic */ g19(h19 h19Var, byte b) {
        this.a = b;
        this.b = h19Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        h19 h19Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(h19Var.n - translationX), Math.round(h19Var.r - translationY), Math.round(h19Var.s - translationX), Math.round(h19Var.w - translationY), h19Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(h19Var.e0, h19Var.f0, view.getWidth() - h19Var.e0, view.getHeight() - h19Var.g0, ((height - r3) - h19Var.g0) / 2.0f);
                break;
        }
    }
}
