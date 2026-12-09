// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class qt9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ rt9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qt9(rt9 rt9Var, Context context) {
        super(context);
        this.b = rt9Var;
        this.a = bm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        tt9 tt9Var = this.b.w;
        int measuredWidth = tt9Var.getMeasuredWidth();
        int measuredHeight = tt9Var.getMeasuredHeight();
        int i5 = this.a;
        tt9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        tt9 tt9Var = this.b.w;
        tt9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = tt9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), tt9Var.getMeasuredHeight());
    }
}
