// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gx3 extends p54 {
    public int V2;
    public boolean W2;
    public boolean X2;
    public final /* synthetic */ mx3 Y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx3(mx3 mx3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, cyb cybVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, cybVar, false, z4);
        this.Y2 = mx3Var;
    }

    @Override // p54, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        mx3 mx3Var = this.Y2;
        int i = mx3Var.L;
        if (i == 2 || i == 3) {
            mx3Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // p54, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        mx3 mx3Var = this.Y2;
        if (mx3Var.b()) {
            int i6 = i4 - i2;
            if (!this.W2 && mx3Var.y) {
                this.X2 = true;
            }
            if (this.X2 && (i5 = this.V2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                ft8.u(animate().translationY(0.0f), kb.w, 250L);
                this.X2 = false;
            }
            this.W2 = mx3Var.y;
            this.V2 = i6;
        }
    }
}
