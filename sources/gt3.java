// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class gt3 extends li0 {
    public lt3 d;

    @Override // li0
    public final of9 a() {
        lt3 lt3Var = new lt3(b6f.w0, this.a);
        this.d = lt3Var;
        lt3Var.r = this;
        return lt3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        lt3 lt3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = lt3Var.f;
        nt3 nt3Var = new nt3(context, lt3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            nt3Var.a((mt3) arrayList.get(i4));
            nt3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((mt3) arrayList.get(i4)).e = i3;
            i3 += nt3Var.getMeasuredHeight();
        }
        lt3Var.n = i3;
    }
}
