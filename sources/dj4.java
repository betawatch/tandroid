// default package

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class dj4 extends yl5 {
    public final mj r;

    public dj4(Context context, cyb cybVar) {
        super(context);
        mj mjVar = new mj(context, true, true, true, (byte) 1);
        this.r = mjVar;
        mjVar.setGravity(ki6.a0 ? 3 : 5);
        izb.U(mjVar, gyb.F6, cybVar);
        mjVar.setTextSize(bm.O(15.0f));
        addView(mjVar, l3f.d(-1, 18.0f, (ki6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        v9f.b(mjVar, 0.04f, 1.2f);
    }
}
