// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class tt9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ ut9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tt9(ut9 ut9Var, Context context) {
        super(context);
        this.b = ut9Var;
        this.a = nm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        wt9 wt9Var = this.b.w;
        int measuredWidth = wt9Var.getMeasuredWidth();
        int measuredHeight = wt9Var.getMeasuredHeight();
        int i5 = this.a;
        wt9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        wt9 wt9Var = this.b.w;
        wt9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = wt9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), wt9Var.getMeasuredHeight());
    }
}
