// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class rs3 extends vh0 {
    public ws3 d;

    @Override // vh0
    public final jg9 a() {
        ws3 ws3Var = new ws3(glc.t0, this.a);
        this.d = ws3Var;
        ws3Var.r = this;
        return ws3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ws3 ws3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = ws3Var.f;
        ys3 ys3Var = new ys3(context, ws3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ys3Var.a((xs3) arrayList.get(i4));
            ys3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((xs3) arrayList.get(i4)).e = i3;
            i3 += ys3Var.getMeasuredHeight();
        }
        ws3Var.n = i3;
    }
}
