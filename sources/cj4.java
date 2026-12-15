// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class cj4 extends vl5 {
    public final mj r;

    public cj4(Context context, yxb yxbVar) {
        super(context);
        mj mjVar = new mj(context, true, true, true, (byte) 1);
        this.r = mjVar;
        mjVar.setGravity(hi6.a0 ? 3 : 5);
        ezb.U(mjVar, cyb.F6, yxbVar);
        mjVar.setTextSize(bm.O(15.0f));
        addView(mjVar, h3f.d(-1, 18.0f, (hi6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        r9f.b(mjVar, 0.04f, 1.2f);
    }
}
