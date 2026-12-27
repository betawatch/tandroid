// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v04 extends i94 {
    public int X2;
    public boolean Y2;
    public boolean Z2;
    public final /* synthetic */ a14 a3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v04(a14 a14Var, e eVar, boolean z, Context context, boolean z2, boolean z3, bqd bqdVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, bqdVar, false, z4);
        this.a3 = a14Var;
    }

    @Override // i94, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a14 a14Var = this.a3;
        int i = a14Var.O;
        if (i == 2 || i == 3) {
            a14Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // i94, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        a14 a14Var = this.a3;
        if (a14Var.b()) {
            int i6 = i4 - i2;
            if (!this.Y2 && a14Var.y) {
                this.Z2 = true;
            }
            if (this.Z2 && (i5 = this.X2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                g09.u(animate().translationY(0.0f), kb.w, 250L);
                this.Z2 = false;
            }
            this.Y2 = a14Var.y;
            this.X2 = i6;
        }
    }
}
