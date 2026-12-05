// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class k69 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l69 b;

    public /* synthetic */ k69(l69 l69Var, byte b) {
        this.a = b;
        this.b = l69Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        l69 l69Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(l69Var.n - translationX), Math.round(l69Var.r - translationY), Math.round(l69Var.s - translationX), Math.round(l69Var.w - translationY), l69Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(l69Var.b0, l69Var.c0, view.getWidth() - l69Var.b0, view.getHeight() - l69Var.d0, ((height - r3) - l69Var.d0) / 2.0f);
                break;
        }
    }
}
