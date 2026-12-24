// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class b14 extends p94 {
    public int X2;
    public boolean Y2;
    public boolean Z2;
    public final /* synthetic */ g14 a3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b14(g14 g14Var, e eVar, boolean z, Context context, boolean z2, boolean z3, h8c h8cVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, h8cVar, false, z4);
        this.a3 = g14Var;
    }

    @Override // p94, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        g14 g14Var = this.a3;
        int i = g14Var.O;
        if (i == 2 || i == 3) {
            g14Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // p94, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        g14 g14Var = this.a3;
        if (g14Var.b()) {
            int i6 = i4 - i2;
            if (!this.Y2 && g14Var.y) {
                this.Z2 = true;
            }
            if (this.Z2 && (i5 = this.X2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                j19.u(animate().translationY(0.0f), kb.w, 250L);
                this.Z2 = false;
            }
            this.Y2 = g14Var.y;
            this.X2 = i6;
        }
    }
}
