// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tda extends nwa {
    public int U;
    public final /* synthetic */ zda V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tda(zda zdaVar, Context context) {
        super(context, null);
        this.V = zdaVar;
        this.U = -1;
    }

    @Override // nwa
    public final boolean H() {
        return false;
    }

    @Override // nwa
    public final boolean I() {
        return false;
    }

    @Override // nwa
    public final void L() {
        this.V.j1.invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // nwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        zda zdaVar = this.V;
        LinearLayout linearLayout = zdaVar.Z1;
        linearLayout.setTranslationY(((i4 - i2) - linearLayout.getMeasuredHeight()) / 2.0f);
        vb2 vb2Var = zdaVar.b2;
        vb2Var.g0(vb2Var.getY() + linearLayout.getY(), getBackgroundSizeY());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.U != -1) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight();
            int i3 = this.U;
            if (measuredHeight < i3) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max(i3, getMeasuredHeight()), TLObject.FLAG_31);
            }
        }
        super.onMeasure(i, i2);
        int i4 = this.U;
        if (i4 == -1) {
            this.U = Math.max(i4, getMeasuredHeight());
        }
    }
}
