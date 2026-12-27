// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class iw3 extends ej0 {
    public nw3 d;

    @Override // ej0
    public final to9 a() {
        nw3 nw3Var = new nw3(mfe.w0, this.a);
        this.d = nw3Var;
        nw3Var.r = this;
        return nw3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        nw3 nw3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = nw3Var.f;
        pw3 pw3Var = new pw3(context, nw3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            pw3Var.a((ow3) arrayList.get(i4));
            pw3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((ow3) arrayList.get(i4)).e = i3;
            i3 += pw3Var.getMeasuredHeight();
        }
        nw3Var.n = i3;
    }
}
