// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class su9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ tu9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public su9(tu9 tu9Var, Context context) {
        super(context);
        this.b = tu9Var;
        this.a = bm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vu9 vu9Var = this.b.w;
        int measuredWidth = vu9Var.getMeasuredWidth();
        int measuredHeight = vu9Var.getMeasuredHeight();
        int i5 = this.a;
        vu9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        vu9 vu9Var = this.b.w;
        vu9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = vu9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), vu9Var.getMeasuredHeight());
    }
}
