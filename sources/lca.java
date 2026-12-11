// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class lca extends bva {
    public int T;
    public final /* synthetic */ rca U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lca(rca rcaVar, Context context) {
        super(context, null);
        this.U = rcaVar;
        this.T = -1;
    }

    @Override // bva
    public final boolean H() {
        return false;
    }

    @Override // bva
    public final boolean I() {
        return false;
    }

    @Override // bva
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

    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        rca rcaVar = this.U;
        LinearLayout linearLayout = rcaVar.Z1;
        linearLayout.setTranslationY(((i4 - i2) - linearLayout.getMeasuredHeight()) / 2.0f);
        mm1 mm1Var = rcaVar.b2;
        mm1Var.i0(mm1Var.getY() + linearLayout.getY(), getBackgroundSizeY());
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
