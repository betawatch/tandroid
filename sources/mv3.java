// default package

import android.content.Context;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mv3 extends t34 {
    public int V2;
    public boolean W2;
    public boolean X2;
    public final /* synthetic */ qv3 Y2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv3(qv3 qv3Var, e eVar, boolean z, Context context, boolean z2, boolean z3, wqb wqbVar, boolean z4) {
        super(eVar, z, false, false, context, z2, null, null, z3, wqbVar, false, z4);
        this.Y2 = qv3Var;
    }

    @Override // t34, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        qv3 qv3Var = this.Y2;
        int i = qv3Var.M;
        if (i == 2 || i == 3) {
            qv3Var.g(canvas, this);
        }
        super.dispatchDraw(canvas);
    }

    @Override // t34, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        qv3 qv3Var = this.Y2;
        if (qv3Var.b()) {
            int i6 = i4 - i2;
            if (!this.W2 && qv3Var.y) {
                this.X2 = true;
            }
            if (this.X2 && (i5 = this.V2) > 0 && i6 > 0 && i6 != i5) {
                setTranslationY(i6 - i5);
                um8.t(animate().translationY(0.0f), hb.w, 250L);
                this.X2 = false;
            }
            this.W2 = qv3Var.y;
            this.V2 = i6;
        }
    }
}
