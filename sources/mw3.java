// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class mw3 extends hj0 {
    public rw3 d;

    @Override // hj0
    public final zn9 a() {
        rw3 rw3Var = new rw3(yuc.w0, this.a);
        this.d = rw3Var;
        rw3Var.r = this;
        return rw3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        rw3 rw3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = rw3Var.f;
        tw3 tw3Var = new tw3(context, rw3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            tw3Var.a((sw3) arrayList.get(i4));
            tw3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((sw3) arrayList.get(i4)).e = i3;
            i3 += tw3Var.getMeasuredHeight();
        }
        rw3Var.n = i3;
    }
}
