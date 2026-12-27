// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hw3 extends ej0 {
    public mw3 d;

    @Override // ej0
    public final un9 a() {
        mw3 mw3Var = new mw3(aee.w0, this.a);
        this.d = mw3Var;
        mw3Var.r = this;
        return mw3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        mw3 mw3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = mw3Var.f;
        ow3 ow3Var = new ow3(context, mw3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ow3Var.a((nw3) arrayList.get(i4));
            ow3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((nw3) arrayList.get(i4)).e = i3;
            i3 += ow3Var.getMeasuredHeight();
        }
        mw3Var.n = i3;
    }
}
