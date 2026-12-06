// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class li4 extends vj5 {
    public final gj r;

    public li4(Context context, nvb nvbVar) {
        super(context);
        gj gjVar = new gj(context, true, true, true, (byte) 1);
        this.r = gjVar;
        gjVar.setGravity(fg6.a0 ? 3 : 5);
        qwb.U(gjVar, svb.L6, nvbVar);
        gjVar.setTextSize(ul.O(15.0f));
        addView(gjVar, n0f.d(-1, 18.0f, (fg6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        b7f.b(gjVar, 0.04f, 1.2f);
    }
}
