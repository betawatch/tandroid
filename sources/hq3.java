// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class hq3 extends ei0 {
    public mq3 d;

    @Override // ei0
    public final d89 a() {
        mq3 mq3Var = new mq3(yhf.w0, this.a);
        this.d = mq3Var;
        mq3Var.r = this;
        return mq3Var;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        mq3 mq3Var = this.d;
        Context context = getContext();
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        ArrayList arrayList = mq3Var.f;
        oq3 oq3Var = new oq3(context, mq3Var.c);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            oq3Var.a((nq3) arrayList.get(i4));
            oq3Var.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(measuredHeight, TLObject.FLAG_31));
            ((nq3) arrayList.get(i4)).e = i3;
            i3 += oq3Var.getMeasuredHeight();
        }
        mq3Var.n = i3;
    }
}
