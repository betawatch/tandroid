// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.LinearLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class qla extends l4b {
    public int a0;
    public final /* synthetic */ wla b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qla(wla wlaVar, Context context) {
        super(context, null);
        this.b0 = wlaVar;
        this.a0 = -1;
    }

    @Override // l4b
    public final boolean H() {
        return false;
    }

    @Override // l4b
    public final boolean I() {
        return false;
    }

    @Override // l4b
    public final void L() {
        this.b0.m1.invalidate();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.P) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        wla wlaVar = this.b0;
        LinearLayout linearLayout = wlaVar.c2;
        linearLayout.setTranslationY(((i4 - i2) - linearLayout.getMeasuredHeight()) / 2.0f);
        yc2 yc2Var = wlaVar.e2;
        yc2Var.g0(yc2Var.getY() + linearLayout.getY(), getBackgroundSizeY());
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (this.a0 != -1) {
            super.onMeasure(i, i2);
            int measuredHeight = getMeasuredHeight();
            int i3 = this.a0;
            if (measuredHeight < i3) {
                i2 = View.MeasureSpec.makeMeasureSpec(Math.max(i3, getMeasuredHeight()), TLObject.FLAG_31);
            }
        }
        super.onMeasure(i, i2);
        int i4 = this.a0;
        if (i4 == -1) {
            this.a0 = Math.max(i4, getMeasuredHeight());
        }
    }
}
