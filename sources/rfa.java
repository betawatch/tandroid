// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class rfa extends oya {
    public int U;
    public final /* synthetic */ xfa V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rfa(xfa xfaVar, Context context) {
        super(context, null);
        this.V = xfaVar;
        this.U = -1;
    }

    @Override // oya
    public final boolean H() {
        return false;
    }

    @Override // oya
    public final boolean I() {
        return false;
    }

    @Override // oya
    public final void M() {
        this.V.j1.invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.M) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        xfa xfaVar = this.V;
        LinearLayout linearLayout = xfaVar.Z1;
        linearLayout.setTranslationY(((i4 - i2) - linearLayout.getMeasuredHeight()) / 2.0f);
        ub2 ub2Var = xfaVar.b2;
        ub2Var.g0(ub2Var.getY() + linearLayout.getY(), getBackgroundSizeY());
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
