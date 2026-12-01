// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class de5 extends FrameLayout {
    public final /* synthetic */ fb5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de5(fb5 fb5Var, Context context) {
        super(context);
        this.a = fb5Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        fb5 fb5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fb5Var.i1.getLayoutParams();
        if (z) {
            int M = gl.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = gl.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int D = zo8.D(200.0f, View.MeasureSpec.getSize(i), 2);
        fb5Var.h1.setPadding(D, 0, D, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(fb5Var.j1, 0, 0, View.MeasureSpec.makeMeasureSpec(gl.M(64.0f), TLObject.FLAG_30), 0);
    }
}
