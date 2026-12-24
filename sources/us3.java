// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class us3 extends vh0 {
    public zs3 d;

    @Override // vh0
    public final gi9 a() {
        zs3 zs3Var = new zs3(znc.t0, this.a);
        this.d = zs3Var;
        zs3Var.r = this;
        return zs3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        zs3 zs3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = zs3Var.f;
        bt3 bt3Var = new bt3(context, zs3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            bt3Var.a((at3) arrayList.get(i4));
            bt3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((at3) arrayList.get(i4)).e = i3;
            i3 += bt3Var.getMeasuredHeight();
        }
        zs3Var.n = i3;
    }
}
