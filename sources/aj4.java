// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class aj4 extends tl5 {
    public final mj r;

    public aj4(Context context, rxb rxbVar) {
        super(context);
        mj mjVar = new mj(context, true, true, true, (byte) 1);
        this.r = mjVar;
        mjVar.setGravity(fi6.a0 ? 3 : 5);
        xyb.U(mjVar, vxb.F6, rxbVar);
        mjVar.setTextSize(bm.O(15.0f));
        addView(mjVar, x2f.d(-1, 18.0f, (fi6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        h9f.b(mjVar, 0.04f, 1.2f);
    }
}
