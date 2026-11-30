// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class mp9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ np9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mp9(np9 np9Var, Context context) {
        super(context);
        this.b = np9Var;
        this.a = hl.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pp9 pp9Var = this.b.w;
        int measuredWidth = pp9Var.getMeasuredWidth();
        int measuredHeight = pp9Var.getMeasuredHeight();
        int i5 = this.a;
        pp9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        pp9 pp9Var = this.b.w;
        pp9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = pp9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), pp9Var.getMeasuredHeight());
    }
}
