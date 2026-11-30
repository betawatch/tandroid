// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nu3 extends x24 {
    public int V2;
    public boolean W2;
    public boolean X2;
    public final /* synthetic */ su3 Y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nu3(su3 su3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, kqb kqbVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, kqbVar, false, z4);
        this.Y2 = su3Var;
    }

    @Override // x24, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        su3 su3Var = this.Y2;
        int i = su3Var.M;
        if (i == 2 || i == 3) {
            su3Var.g(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // x24, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        su3 su3Var = this.Y2;
        if (su3Var.b()) {
            int i6 = i4 - i2;
            if (!this.W2 && su3Var.y) {
                this.X2 = true;
            }
            if (this.X2 && (i5 = this.V2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                km8.t(animate().translationY(0.0f), gb.w, 250L);
                this.X2 = false;
            }
            this.W2 = su3Var.y;
            this.V2 = i6;
        }
    }
}
