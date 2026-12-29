// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class aa9 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ba9 b;

    public /* synthetic */ aa9(ba9 ba9Var, byte b) {
        this.a = b;
        this.b = ba9Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        ba9 ba9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(ba9Var.n - translationX), Math.round(ba9Var.r - translationY), Math.round(ba9Var.s - translationX), Math.round(ba9Var.w - translationY), ba9Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(ba9Var.e0, ba9Var.f0, view.getWidth() - ba9Var.e0, view.getHeight() - ba9Var.g0, ((height - r3) - ba9Var.g0) / 2.0f);
                break;
        }
    }
}
