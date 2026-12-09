// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pi4 extends zk5 {
    public final mj r;

    public pi4(Context context, iwb iwbVar) {
        super(context);
        mj mjVar = new mj(context, true, true, true, (byte) 1);
        this.r = mjVar;
        mjVar.setGravity(kh6.a0 ? 3 : 5);
        lxb.U(mjVar, nwb.L6, iwbVar);
        mjVar.setTextSize(bm.O(15.0f));
        addView(mjVar, k1f.d(-1, 18.0f, (kh6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        w7f.b(mjVar, 0.04f, 1.2f);
    }
}
