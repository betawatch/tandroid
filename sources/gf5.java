// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gf5 extends FrameLayout {
    public final /* synthetic */ jc5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gf5(jc5 jc5Var, Context context) {
        super(context);
        this.a = jc5Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        jc5 jc5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) jc5Var.i1.getLayoutParams();
        if (z) {
            int M = pl.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = pl.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int D = xq8.D(200.0f, View.MeasureSpec.getSize(i), 2);
        jc5Var.h1.setPadding(D, 0, D, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(jc5Var.j1, 0, 0, View.MeasureSpec.makeMeasureSpec(pl.M(64.0f), TLObject.FLAG_30), 0);
    }
}
