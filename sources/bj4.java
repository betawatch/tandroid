// default package

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class bj4 extends jm5 {
    public final mj r;

    public bj4(Context context, k0c k0cVar) {
        super(context);
        mj mjVar = new mj(context, true, true, true, (byte) 1);
        this.r = mjVar;
        mjVar.setGravity(wi6.a0 ? 3 : 5);
        r1c.U(mjVar, p0c.F6, k0cVar);
        mjVar.setTextSize(bm.O(15.0f));
        addView(mjVar, n6f.d(-1, 18.0f, (wi6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        bdf.b(mjVar, 0.04f, 1.2f);
    }
}
