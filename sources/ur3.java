// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ur3 extends kh0 {
    public zr3 d;

    @Override // kh0
    public final yd9 a() {
        zr3 zr3Var = new zr3(nic.t0, this.a);
        this.d = zr3Var;
        zr3Var.r = this;
        return zr3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        zr3 zr3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = zr3Var.f;
        bs3 bs3Var = new bs3(context, zr3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            bs3Var.a((as3) arrayList.get(i4));
            bs3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((as3) arrayList.get(i4)).e = i3;
            i3 += bs3Var.getMeasuredHeight();
        }
        zr3Var.n = i3;
    }
}
