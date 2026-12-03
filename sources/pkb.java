// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class pkb extends fj5 {
    public final un r;

    public pkb(Context context, rtb rtbVar) {
        super(context, rtbVar);
        un unVar = new un(context, true, true, true);
        this.r = unVar;
        unVar.b(0.45f, 240L, j63.h);
        unVar.setGravity(of6.a0 ? 3 : 5);
        unVar.setTextSize(ol.M(15.0f));
        unVar.setTypeface(ol.o());
        uub.U(unVar, wtb.L6, rtbVar);
        addView(unVar, sye.d(-2, 24.0f, (of6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        uub.h(wtb.h5, rtbVar, this);
    }
}
