// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fn5 extends FrameLayout {
    public final /* synthetic */ kk5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fn5(kk5 kk5Var, Context context) {
        super(context);
        this.a = kk5Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.z0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        kk5 kk5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) kk5Var.l1.getLayoutParams();
        if (z) {
            int M = an.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = an.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int E = g09.E(200.0f, View.MeasureSpec.getSize(i), 2);
        kk5Var.k1.setPadding(E, 0, E, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(kk5Var.m1, 0, 0, View.MeasureSpec.makeMeasureSpec(an.M(64.0f), TLObject.FLAG_30), 0);
    }
}
