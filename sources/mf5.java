// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class mf5 extends FrameLayout {
    public final /* synthetic */ pc5 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf5(pc5 pc5Var, Context context) {
        super(context);
        this.a = pc5Var;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.a.y0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        boolean z = View.MeasureSpec.getSize(i) > View.MeasureSpec.getSize(i2);
        pc5 pc5Var = this.a;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) pc5Var.i1.getLayoutParams();
        if (z) {
            int M = ul.M(80.0f);
            marginLayoutParams.leftMargin = M;
            marginLayoutParams.rightMargin = M;
        } else {
            int M2 = ul.M(16.0f);
            marginLayoutParams.leftMargin = M2;
            marginLayoutParams.rightMargin = M2;
        }
        int E = er8.E(200.0f, View.MeasureSpec.getSize(i), 2);
        pc5Var.h1.setPadding(E, 0, E, 0);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(ul.M(370.0f), TLObject.FLAG_30));
        measureChildWithMargins(pc5Var.j1, 0, 0, View.MeasureSpec.makeMeasureSpec(ul.M(64.0f), TLObject.FLAG_30), 0);
    }
}
