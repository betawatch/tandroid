// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ux3 extends t54 {
    public int X2;
    public boolean Y2;
    public boolean Z2;
    public final /* synthetic */ zx3 a3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux3(zx3 zx3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, wie wieVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, wieVar, false, z4);
        this.a3 = zx3Var;
    }

    @Override // t54, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        zx3 zx3Var = this.a3;
        int i = zx3Var.O;
        if (i == 2 || i == 3) {
            zx3Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // t54, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        zx3 zx3Var = this.a3;
        if (zx3Var.b()) {
            int i6 = i4 - i2;
            if (!this.Y2 && zx3Var.y) {
                this.Z2 = true;
            }
            if (this.Z2 && (i5 = this.X2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                vs8.u(animate().translationY(0.0f), ib.w, 250L);
                this.Z2 = false;
            }
            this.Y2 = zx3Var.y;
            this.X2 = i6;
        }
    }
}
