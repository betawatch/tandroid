// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class uhb extends fh5 {
    public final jo r;

    public uhb(Context context, wqb wqbVar) {
        super(context, wqbVar);
        jo joVar = new jo(context, true, true, true);
        this.r = joVar;
        joVar.b(0.45f, 240L, r53.h);
        joVar.setGravity(nd6.a0 ? 3 : 5);
        joVar.setTextSize(hm.L(15.0f));
        joVar.setTypeface(hm.o());
        asb.U(joVar, brb.L6, wqbVar);
        addView(joVar, dve.d(-2, 24.0f, (nd6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        asb.h(brb.h5, wqbVar, this);
    }
}
