// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class eq3 extends lg0 {
    public jq3 d;

    @Override // lg0
    public final xa9 a() {
        jq3 jq3Var = new jq3(wec.t0, this.a);
        this.d = jq3Var;
        jq3Var.r = this;
        return jq3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        jq3 jq3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = jq3Var.f;
        lq3 lq3Var = new lq3(context, jq3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            lq3Var.a((kq3) arrayList.get(i4));
            lq3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((kq3) arrayList.get(i4)).e = i3;
            i3 += lq3Var.getMeasuredHeight();
        }
        jq3Var.n = i3;
    }
}
