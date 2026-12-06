// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class nw3 extends w44 {
    public int V2;
    public boolean W2;
    public boolean X2;
    public final /* synthetic */ tw3 Y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nw3(tw3 tw3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, nvb nvbVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, nvbVar, false, z4);
        this.Y2 = tw3Var;
    }

    @Override // w44, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        tw3 tw3Var = this.Y2;
        int i = tw3Var.L;
        if (i == 2 || i == 3) {
            tw3Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // w44, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        tw3 tw3Var = this.Y2;
        if (tw3Var.b()) {
            int i6 = i4 - i2;
            if (!this.W2 && tw3Var.y) {
                this.X2 = true;
            }
            if (this.X2 && (i5 = this.V2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                er8.t(animate().translationY(0.0f), jb.w, 250L);
                this.X2 = false;
            }
            this.W2 = tw3Var.y;
            this.V2 = i6;
        }
    }
}
