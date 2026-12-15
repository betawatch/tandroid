// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class dj4 extends wl5 {
    public final mj r;

    public dj4(Context context, ayb aybVar) {
        super(context);
        mj mjVar = new mj(context, true, true, true, (byte) 1);
        this.r = mjVar;
        mjVar.setGravity(ii6.a0 ? 3 : 5);
        gzb.U(mjVar, eyb.F6, aybVar);
        mjVar.setTextSize(bm.O(15.0f));
        addView(mjVar, j3f.d(-1, 18.0f, (ii6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        t9f.b(mjVar, 0.04f, 1.2f);
    }
}
