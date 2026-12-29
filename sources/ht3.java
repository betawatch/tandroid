// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ht3 extends li0 {
    public mt3 d;

    @Override // li0
    public final gh9 a() {
        mt3 mt3Var = new mt3(t9f.w0, this.a);
        this.d = mt3Var;
        mt3Var.r = this;
        return mt3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        mt3 mt3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = mt3Var.f;
        ot3 ot3Var = new ot3(context, mt3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            ot3Var.a((nt3) arrayList.get(i4));
            ot3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((nt3) arrayList.get(i4)).e = i3;
            i3 += ot3Var.getMeasuredHeight();
        }
        mt3Var.n = i3;
    }
}
