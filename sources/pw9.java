// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class pw9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ qw9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw9(qw9 qw9Var, Context context) {
        super(context);
        this.b = qw9Var;
        this.a = bm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        sw9 sw9Var = this.b.w;
        int measuredWidth = sw9Var.getMeasuredWidth();
        int measuredHeight = sw9Var.getMeasuredHeight();
        int i5 = this.a;
        sw9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        sw9 sw9Var = this.b.w;
        sw9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = sw9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), sw9Var.getMeasuredHeight());
    }
}
