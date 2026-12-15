// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class os3 extends vh0 {
    public ts3 d;

    @Override // vh0
    public final fg9 a() {
        ts3 ts3Var = new ts3(wkc.t0, this.a);
        this.d = ts3Var;
        ts3Var.r = this;
        return ts3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ts3 ts3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = ts3Var.f;
        vs3 vs3Var = new vs3(context, ts3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            vs3Var.a((us3) arrayList.get(i4));
            vs3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((us3) arrayList.get(i4)).e = i3;
            i3 += vs3Var.getMeasuredHeight();
        }
        ts3Var.n = i3;
    }
}
