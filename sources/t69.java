// default package

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t69 extends ViewOutlineProvider {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u69 b;

    public /* synthetic */ t69(u69 u69Var, byte b) {
        this.a = b;
        this.b = u69Var;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        byte b = this.a;
        u69 u69Var = this.b;
        switch (b) {
            case 0:
                float translationY = view.getTranslationY() + view.getTop();
                float translationX = view.getTranslationX() + view.getLeft();
                outline.setRoundRect(Math.round(u69Var.n - translationX), Math.round(u69Var.r - translationY), Math.round(u69Var.s - translationX), Math.round(u69Var.w - translationY), u69Var.x);
                break;
            default:
                int height = view.getHeight();
                outline.setRoundRect(u69Var.b0, u69Var.c0, view.getWidth() - u69Var.b0, view.getHeight() - u69Var.d0, ((height - r3) - u69Var.d0) / 2.0f);
                break;
        }
    }
}
