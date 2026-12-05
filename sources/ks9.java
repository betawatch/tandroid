// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ks9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ ls9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ks9(ls9 ls9Var, Context context) {
        super(context);
        this.b = ls9Var;
        this.a = pl.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ns9 ns9Var = this.b.w;
        int measuredWidth = ns9Var.getMeasuredWidth();
        int measuredHeight = ns9Var.getMeasuredHeight();
        int i5 = this.a;
        ns9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        ns9 ns9Var = this.b.w;
        ns9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = ns9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), ns9Var.getMeasuredHeight());
    }
}
