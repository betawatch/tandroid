// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class tr3 extends kh0 {
    public yr3 d;

    @Override // kh0
    public final sc9 a() {
        yr3 yr3Var = new yr3(ygc.t0, this.a);
        this.d = yr3Var;
        yr3Var.r = this;
        return yr3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        yr3 yr3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = yr3Var.f;
        as3 as3Var = new as3(context, yr3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            as3Var.a((zr3) arrayList.get(i4));
            as3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((zr3) arrayList.get(i4)).e = i3;
            i3 += as3Var.getMeasuredHeight();
        }
        yr3Var.n = i3;
    }
}
