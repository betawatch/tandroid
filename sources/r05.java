// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r05 extends View {
    public final /* synthetic */ w05 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r05(w05 w05Var, Context context) {
        super(context);
        this.a = w05Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i);
        Object obj = w05.N1;
        w05 w05Var = this.a;
        ArrayList arrayList = w05Var.j1;
        cv cvVar = w05Var.q1;
        int measuredHeight = cvVar.getMeasuredHeight();
        int i3 = 0;
        if (measuredHeight > 0) {
            if (arrayList.isEmpty()) {
                M = 0;
            } else {
                M = bm.M(44.0f) * (arrayList.size() + 1);
            }
            i3 = Math.max(0, (((measuredHeight + w05Var.C1) - cvVar.getPaddingTop()) - M) - cvVar.getPaddingBottom());
        }
        setMeasuredDimension(size, i3);
    }
}
