// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class oob extends tl5 {
    public final jo r;

    public oob(Context context, rxb rxbVar) {
        super(context, rxbVar);
        jo joVar = new jo(context, true, true, true);
        this.r = joVar;
        joVar.b(0.45f, 240L, f73.h);
        joVar.setGravity(fi6.a0 ? 3 : 5);
        joVar.setTextSize(bm.M(15.0f));
        joVar.setTypeface(bm.o());
        xyb.U(joVar, vxb.F6, rxbVar);
        addView(joVar, x2f.d(-2, 24.0f, (fi6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        xyb.h(vxb.b5, rxbVar, this);
    }
}
