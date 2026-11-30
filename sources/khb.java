// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class khb extends kg5 {
    public final hn r;

    public khb(Context context, kqb kqbVar) {
        super(context, kqbVar);
        hn hnVar = new hn(context, true, true, true);
        this.r = hnVar;
        hnVar.b(0.45f, 240L, t43.h);
        hnVar.setGravity(sc6.a0 ? 3 : 5);
        hnVar.setTextSize(gl.M(15.0f));
        hnVar.setTypeface(gl.o());
        nrb.U(hnVar, pqb.L6, kqbVar);
        addView(hnVar, que.d(-2, 24.0f, (sc6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        nrb.h(pqb.h5, kqbVar, this);
    }
}
