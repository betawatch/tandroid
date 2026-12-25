// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class b65 extends View {
    public final /* synthetic */ g65 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b65(g65 g65Var, Context context) {
        super(context);
        this.a = g65Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = g65.W1;
        g65 g65Var = this.a;
        ArrayList arrayList = g65Var.m1;
        ew ewVar = g65Var.s1;
        int measuredHeight = ewVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = cn.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + g65Var.E1) - ewVar.getPaddingTop()) - M) - ewVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
