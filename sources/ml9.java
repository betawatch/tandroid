// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class ml9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ nl9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml9(nl9 nl9Var, Context context) {
        super(context);
        this.b = nl9Var;
        this.a = pm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        pl9 pl9Var = this.b.w;
        int measuredWidth = pl9Var.getMeasuredWidth();
        int measuredHeight = pl9Var.getMeasuredHeight();
        int i5 = this.a;
        pl9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        pl9 pl9Var = this.b.w;
        pl9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = pl9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), pl9Var.getMeasuredHeight());
    }
}
