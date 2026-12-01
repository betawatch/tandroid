// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class pq9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ qq9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq9(qq9 qq9Var, Context context) {
        super(context);
        this.b = qq9Var;
        this.a = gl.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sq9 sq9Var = this.b.w;
        int measuredWidth = sq9Var.getMeasuredWidth();
        int measuredHeight = sq9Var.getMeasuredHeight();
        int i5 = this.a;
        sq9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        sq9 sq9Var = this.b.w;
        sq9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = sq9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), sq9Var.getMeasuredHeight());
    }
}
