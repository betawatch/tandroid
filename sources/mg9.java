// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mg9 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ng9 b;

    public /* synthetic */ mg9(ng9 ng9Var, byte b) {
        this.a = b;
        this.b = ng9Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        ng9 ng9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(ng9Var.n - translationX), Math.round(ng9Var.r - translationY), Math.round(ng9Var.s - translationX), Math.round(ng9Var.w - translationY), ng9Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(ng9Var.e0, ng9Var.f0, view.getWidth() - ng9Var.e0, view.getHeight() - ng9Var.g0, ((height - r3) - ng9Var.g0) / 2.0f);
                break;
        }
    }
}
