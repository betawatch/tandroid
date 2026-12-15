// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class rs3 extends vh0 {
    public ws3 d;

    @Override // vh0
    public final lg9 a() {
        ws3 ws3Var = new ws3(ilc.t0, this.a);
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
