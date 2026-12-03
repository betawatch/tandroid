// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class iw3 extends s44 {
    public int V2;
    public boolean W2;
    public boolean X2;
    public final /* synthetic */ ow3 Y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw3(ow3 ow3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, stb stbVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, stbVar, false, z4);
        this.Y2 = ow3Var;
    }

    @Override // s44, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ow3 ow3Var = this.Y2;
        int i = ow3Var.L;
        if (i == 2 || i == 3) {
            ow3Var.h(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // s44, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        ow3 ow3Var = this.Y2;
        if (ow3Var.b()) {
            int i6 = i4 - i2;
            if (!this.W2 && ow3Var.y) {
                this.X2 = true;
            }
            if (this.X2 && (i5 = this.V2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                op8.t(animate().translationY(0.0f), hb.w, 250L);
                this.X2 = false;
            }
            this.W2 = ow3Var.y;
            this.V2 = i6;
        }
    }
}
