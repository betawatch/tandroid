// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sw3 extends a54 {
    public int V2;
    public boolean W2;
    public boolean X2;
    public final /* synthetic */ xw3 Y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sw3(xw3 xw3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, iwb iwbVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, iwbVar, false, z4);
        this.Y2 = xw3Var;
    }

    @Override // a54, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        xw3 xw3Var = this.Y2;
        int i = xw3Var.L;
        if (i == 2 || i == 3) {
            xw3Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // a54, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        xw3 xw3Var = this.Y2;
        if (xw3Var.b()) {
            int i6 = i4 - i2;
            if (!this.W2 && xw3Var.y) {
                this.X2 = true;
            }
            if (this.X2 && (i5 = this.V2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                js8.t(animate().translationY(0.0f), kb.w, 250L);
                this.X2 = false;
            }
            this.W2 = xw3Var.y;
            this.V2 = i6;
        }
    }
}
