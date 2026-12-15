// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ou9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ pu9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ou9(pu9 pu9Var, Context context) {
        super(context);
        this.b = pu9Var;
        this.a = bm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ru9 ru9Var = this.b.w;
        int measuredWidth = ru9Var.getMeasuredWidth();
        int measuredHeight = ru9Var.getMeasuredHeight();
        int i5 = this.a;
        ru9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        ru9 ru9Var = this.b.w;
        ru9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = ru9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), ru9Var.getMeasuredHeight());
    }
}
