// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hg4 extends fh5 {
    public final sj r;

    public hg4(Context context, wqb wqbVar) {
        super(context);
        sj sjVar = new sj(context, true, true, true, (byte) 1);
        this.r = sjVar;
        sjVar.setGravity(nd6.a0 ? 3 : 5);
        asb.U(sjVar, brb.L6, wqbVar);
        sjVar.setTextSize(hm.N(15.0f));
        addView(sjVar, dve.d(-1, 18.0f, (nd6.a0 ? 3 : 5) | 48, 22.0f, 17.0f, 22.0f, 0.0f));
        s1f.b(sjVar, 0.04f, 1.2f);
    }
}
