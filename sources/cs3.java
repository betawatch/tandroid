// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cs3 extends uh0 {
    public hs3 d;

    @Override // uh0
    public final mf9 a() {
        hs3 hs3Var = new hs3(njc.t0, this.a);
        this.d = hs3Var;
        hs3Var.r = this;
        return hs3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        hs3 hs3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = hs3Var.f;
        js3 js3Var = new js3(context, hs3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            js3Var.a((is3) arrayList.get(i4));
            js3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((is3) arrayList.get(i4)).e = i3;
            i3 += js3Var.getMeasuredHeight();
        }
        hs3Var.n = i3;
    }
}
