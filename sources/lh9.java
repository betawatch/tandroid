// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lh9 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mh9 b;

    public /* synthetic */ lh9(mh9 mh9Var, byte b) {
        this.a = b;
        this.b = mh9Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        mh9 mh9Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(mh9Var.n - translationX), Math.round(mh9Var.r - translationY), Math.round(mh9Var.s - translationX), Math.round(mh9Var.w - translationY), mh9Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(mh9Var.e0, mh9Var.f0, view.getWidth() - mh9Var.e0, view.getHeight() - mh9Var.g0, ((height - r3) - mh9Var.g0) / 2.0f);
                break;
        }
    }
}
