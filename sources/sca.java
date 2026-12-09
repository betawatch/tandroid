// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sca extends hva {
    public int T;
    public final /* synthetic */ yca U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sca(yca ycaVar, Context context) {
        super(context, null);
        this.U = ycaVar;
        this.T = -1;
    }

    @Override // hva
    public final boolean H() {
        return false;
    }

    @Override // hva
    public final boolean I() {
        return false;
    }

    @Override // hva
    public final void L() {
        this.U.j1.invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // hva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        yca ycaVar = this.U;
        LinearLayout linearLayout = ycaVar.Z1;
        linearLayout.setTranslationY(((i4 - i2) - linearLayout.getMeasuredHeight()) / 2.0f);
        pm1 pm1Var = ycaVar.b2;
        pm1Var.i0(pm1Var.getY() + linearLayout.getY(), getBackgroundSizeY());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.T != -1) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight();
            int i3 = this.T;
            if (measuredHeight < i3) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max(i3, getMeasuredHeight()), TLObject.FLAG_31);
            }
        }
        super.onMeasure(i, i2);
        int i4 = this.T;
        if (i4 == -1) {
            this.T = Math.max(i4, getMeasuredHeight());
        }
    }
}
