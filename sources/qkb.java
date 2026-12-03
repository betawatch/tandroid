// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class qkb extends hj5 {
    public final vn r;

    public qkb(Context context, stb stbVar) {
        super(context, stbVar);
        vn vnVar = new vn(context, true, true, true);
        this.r = vnVar;
        vnVar.b(0.45f, 240L, k63.h);
        vnVar.setGravity(qf6.a0 ? 3 : 5);
        vnVar.setTextSize(pl.M(15.0f));
        vnVar.setTypeface(pl.o());
        uub.U(vnVar, wtb.L6, stbVar);
        addView(vnVar, sye.d(-2, 24.0f, (qf6.a0 ? 3 : 5) | 80, 24.0f, 0.0f, 24.0f, 0.0f));
        uub.h(wtb.h5, stbVar, this);
    }
}
