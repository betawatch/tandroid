// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class sp9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ tp9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sp9(tp9 tp9Var, Context context) {
        super(context);
        this.b = tp9Var;
        this.a = pm.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        vp9 vp9Var = this.b.w;
        int measuredWidth = vp9Var.getMeasuredWidth();
        int measuredHeight = vp9Var.getMeasuredHeight();
        int i5 = this.a;
        vp9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        vp9 vp9Var = this.b.w;
        vp9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = vp9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), vp9Var.getMeasuredHeight());
    }
}
