// default package

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
