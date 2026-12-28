package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class w implements aw {
    private final e2g a;
    private final e2g b;
    private final e2g c;
    private final e2g d;
    private final e2g e;
    private final e2g f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            i1g.h("instance cannot be null");
            throw null;
        }
        sl0 sl0Var = new sl0(context, false);
        this.a = sl0Var;
        bcVar = bb.a;
        a2g b = a2g.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(sl0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        a2g b2 = a2g.b(new bp(sl0Var, b, auVar, oVar2));
        this.d = b2;
        a2g b3 = a2g.b(new bu(b2));
        this.e = b3;
        this.f = a2g.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
