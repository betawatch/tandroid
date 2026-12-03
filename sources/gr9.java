// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class gr9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ hr9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gr9(hr9 hr9Var, Context context) {
        super(context);
        this.b = hr9Var;
        this.a = pl.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        jr9 jr9Var = this.b.w;
        int measuredWidth = jr9Var.getMeasuredWidth();
        int measuredHeight = jr9Var.getMeasuredHeight();
        int i5 = this.a;
        jr9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        jr9 jr9Var = this.b.w;
        jr9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = jr9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), jr9Var.getMeasuredHeight());
    }
}
