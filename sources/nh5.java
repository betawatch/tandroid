// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class nh5 extends FrameLayout {
    public final /* synthetic */ re5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nh5(re5 re5Var, Context context) {
        super(context);
        this.a = re5Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        re5 re5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) re5Var.i1.getLayoutParams();
        if (z) {
            int M = bm.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = bm.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int E = ct8.E(200.0f, View.MeasureSpec.getSize(i), 2);
        re5Var.h1.setPadding(E, 0, E, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(re5Var.j1, 0, 0, View.MeasureSpec.makeMeasureSpec(bm.M(64.0f), TLObject.FLAG_30), 0);
    }
}
