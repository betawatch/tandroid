// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r89 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s89 b;

    public /* synthetic */ r89(s89 s89Var, byte b) {
        this.a = b;
        this.b = s89Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        s89 s89Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(s89Var.n - translationX), Math.round(s89Var.r - translationY), Math.round(s89Var.s - translationX), Math.round(s89Var.w - translationY), s89Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(s89Var.b0, s89Var.c0, view.getWidth() - s89Var.b0, view.getHeight() - s89Var.d0, ((height - r3) - s89Var.d0) / 2.0f);
                break;
        }
    }
}
