// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ag4 extends kg5 {
    public final ri r;

    public ag4(Context context, kqb kqbVar) {
        super(context);
        ri riVar = new ri(context, true, true, true, (byte) 1);
        this.r = riVar;
        riVar.setGravity(sc6.a0 ? 3 : 5);
        nrb.U(riVar, pqb.L6, kqbVar);
        riVar.setTextSize(gl.O(15.0f));
        addView(riVar, que.d(-1, 18.0f, (sc6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        g1f.b(riVar, 0.04f, 1.2f);
    }
}
