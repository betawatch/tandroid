// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ni4 extends yk5 {
    public final lj r;

    public ni4(Context context, ewb ewbVar) {
        super(context);
        lj ljVar = new lj(context, true, true, true, (byte) 1);
        this.r = ljVar;
        ljVar.setGravity(jh6.a0 ? 3 : 5);
        hxb.U(ljVar, jwb.L6, ewbVar);
        ljVar.setTextSize(am.O(15.0f));
        addView(ljVar, b1f.d(-1, 18.0f, (jh6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        n7f.b(ljVar, 0.04f, 1.2f);
    }
}
