// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class oo9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ po9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oo9(po9 po9Var, Context context) {
        super(context);
        this.b = po9Var;
        this.a = hm.L(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ro9 ro9Var = this.b.w;
        int measuredWidth = ro9Var.getMeasuredWidth();
        int measuredHeight = ro9Var.getMeasuredHeight();
        int i5 = this.a;
        ro9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        ro9 ro9Var = this.b.w;
        ro9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = ro9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), ro9Var.getMeasuredHeight());
    }
}
