// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jm5 extends FrameLayout {
    public final /* synthetic */ nj5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jm5(nj5 nj5Var, Context context) {
        super(context);
        this.a = nj5Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.x0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        nj5 nj5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) nj5Var.l1.getLayoutParams();
        if (z) {
            int M = cm.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = cm.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int E = wz8.E(200.0f, View.MeasureSpec.getSize(i), 2);
        nj5Var.k1.setPadding(E, 0, E, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cm.M(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(nj5Var.m1, 0, 0, View.MeasureSpec.makeMeasureSpec(cm.M(64.0f), TLObject.FLAG_30), 0);
    }
}
