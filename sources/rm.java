// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class rm extends FrameLayout {
    public boolean a;
    public int b;
    public xo c;
    public xo d;

    public xo getSubtitleTextView() {
        return this.d;
    }

    public xo getTitle() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        xo xoVar = this.d;
        xo xoVar2 = this.c;
        int E = qp8.E(42.0f, a.getCurrentActionBarHeight(), 2) + (this.a ? pm.m : 0);
        int i5 = this.b;
        if (xoVar.getVisibility() != 8) {
            xoVar2.layout(i5, (pm.M(1.0f) + E) - xoVar2.getPaddingTop(), xoVar2.getMeasuredWidth() + i5, xoVar2.getPaddingBottom() + ((pm.M(1.3f) + (xoVar2.getTextHeight() + E)) - xoVar2.getPaddingTop()));
        } else {
            xoVar2.layout(i5, (pm.M(11.0f) + E) - xoVar2.getPaddingTop(), xoVar2.getMeasuredWidth() + i5, xoVar2.getPaddingBottom() + ((pm.M(11.0f) + (xoVar2.getTextHeight() + E)) - xoVar2.getPaddingTop()));
        }
        xoVar.layout(i5, pm.M(20.0f) + E, xoVar.getMeasuredWidth() + i5, pm.M(24.0f) + xoVar.getTextHeight() + E);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        xo xoVar = this.c;
        int paddingRight = xoVar.getPaddingRight() + size;
        int M = paddingRight - pm.M(16.0f);
        xoVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(xoVar.getPaddingRight() + pm.M(32.0f), TLObject.FLAG_31));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pm.M(20.0f), TLObject.FLAG_31));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}
