// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class fr9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ gr9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr9(gr9 gr9Var, Context context) {
        super(context);
        this.b = gr9Var;
        this.a = ol.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ir9 ir9Var = this.b.w;
        int measuredWidth = ir9Var.getMeasuredWidth();
        int measuredHeight = ir9Var.getMeasuredHeight();
        int i5 = this.a;
        ir9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        ir9 ir9Var = this.b.w;
        ir9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = ir9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), ir9Var.getMeasuredHeight());
    }
}
