// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ow3 extends hj0 {
    public tw3 d;

    @Override // hj0
    public final zo9 a() {
        tw3 tw3Var = new tw3(hwc.w0, this.a);
        this.d = tw3Var;
        tw3Var.r = this;
        return tw3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        tw3 tw3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = tw3Var.f;
        vw3 vw3Var = new vw3(context, tw3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            vw3Var.a((uw3) arrayList.get(i4));
            vw3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((uw3) arrayList.get(i4)).e = i3;
            i3 += vw3Var.getMeasuredHeight();
        }
        tw3Var.n = i3;
    }
}
