// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class nv9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ ov9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nv9(ov9 ov9Var, Context context) {
        super(context);
        this.b = ov9Var;
        this.a = nm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        qv9 qv9Var = this.b.w;
        int measuredWidth = qv9Var.getMeasuredWidth();
        int measuredHeight = qv9Var.getMeasuredHeight();
        int i5 = this.a;
        qv9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        qv9 qv9Var = this.b.w;
        qv9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = qv9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), qv9Var.getMeasuredHeight());
    }
}
