// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qs3 extends vh0 {
    public vs3 d;

    @Override // vh0
    public final ig9 a() {
        vs3 vs3Var = new vs3(dlc.t0, this.a);
        this.d = vs3Var;
        vs3Var.r = this;
        return vs3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        vs3 vs3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = vs3Var.f;
        xs3 xs3Var = new xs3(context, vs3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            xs3Var.a((ws3) arrayList.get(i4));
            xs3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((ws3) arrayList.get(i4)).e = i3;
            i3 += xs3Var.getMeasuredHeight();
        }
        vs3Var.n = i3;
    }
}
