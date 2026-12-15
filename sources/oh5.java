// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class oh5 extends FrameLayout {
    public final /* synthetic */ se5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oh5(se5 se5Var, Context context) {
        super(context);
        this.a = se5Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        se5 se5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) se5Var.i1.getLayoutParams();
        if (z) {
            int M = bm.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = bm.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int E = dt8.E(200.0f, View.MeasureSpec.getSize(i), 2);
        se5Var.h1.setPadding(E, 0, E, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(se5Var.j1, 0, 0, View.MeasureSpec.makeMeasureSpec(bm.M(64.0f), TLObject.FLAG_30), 0);
    }
}
