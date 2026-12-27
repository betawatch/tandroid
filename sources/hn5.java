// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hn5 extends FrameLayout {
    public final /* synthetic */ mk5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hn5(mk5 mk5Var, Context context) {
        super(context);
        this.a = mk5Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.z0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        mk5 mk5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) mk5Var.l1.getLayoutParams();
        if (z) {
            int M = an.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = an.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int E = g19.E(200.0f, View.MeasureSpec.getSize(i), 2);
        mk5Var.k1.setPadding(E, 0, E, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(mk5Var.m1, 0, 0, View.MeasureSpec.makeMeasureSpec(an.M(64.0f), TLObject.FLAG_30), 0);
    }
}
