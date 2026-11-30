// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class bq3 extends lg0 {
    public gq3 d;

    @Override // lg0
    public final r99 a() {
        gq3 gq3Var = new gq3(pdc.t0, this.a);
        this.d = gq3Var;
        gq3Var.r = this;
        return gq3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        gq3 gq3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = gq3Var.f;
        iq3 iq3Var = new iq3(context, gq3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            iq3Var.a((hq3) arrayList.get(i4));
            iq3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((hq3) arrayList.get(i4)).e = i3;
            i3 += iq3Var.getMeasuredHeight();
        }
        gq3Var.n = i3;
    }
}
