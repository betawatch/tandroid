// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class tz3 extends i84 {
    public int X2;
    public boolean Y2;
    public boolean Z2;
    public final /* synthetic */ yz3 a3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tz3(yz3 yz3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, f6c f6cVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, f6cVar, false, z4);
        this.a3 = yz3Var;
    }

    @Override // i84, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        yz3 yz3Var = this.a3;
        int i = yz3Var.O;
        if (i == 2 || i == 3) {
            yz3Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // i84, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        yz3 yz3Var = this.a3;
        if (yz3Var.b()) {
            int i6 = i4 - i2;
            if (!this.Y2 && yz3Var.y) {
                this.Z2 = true;
            }
            if (this.Z2 && (i5 = this.X2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                wz8.u(animate().translationY(0.0f), kb.w, 250L);
                this.Z2 = false;
            }
            this.Y2 = yz3Var.y;
            this.X2 = i6;
        }
    }
}
