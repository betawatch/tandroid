// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class ru9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ su9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ru9(su9 su9Var, Context context) {
        super(context);
        this.b = su9Var;
        this.a = bm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        uu9 uu9Var = this.b.w;
        int measuredWidth = uu9Var.getMeasuredWidth();
        int measuredHeight = uu9Var.getMeasuredHeight();
        int i5 = this.a;
        uu9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        uu9 uu9Var = this.b.w;
        uu9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = uu9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), uu9Var.getMeasuredHeight());
    }
}
