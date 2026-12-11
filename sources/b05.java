// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class b05 extends View {
    public final /* synthetic */ g05 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b05(g05 g05Var, Context context) {
        super(context);
        this.a = g05Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = g05.N1;
        g05 g05Var = this.a;
        ArrayList arrayList = g05Var.j1;
        bv bvVar = g05Var.q1;
        int measuredHeight = bvVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = am.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + g05Var.C1) - bvVar.getPaddingTop()) - M) - bvVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
