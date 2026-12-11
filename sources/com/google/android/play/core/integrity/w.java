package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class w implements aw {
    private final jdd a;
    private final jdd b;
    private final jdd c;
    private final jdd d;
    private final jdd e;
    private final jdd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            t8d.i("instance cannot be null");
            throw null;
        }
        ok0 ok0Var = new ok0(context, 0);
        this.a = ok0Var;
        bcVar = bb.a;
        fdd b = fdd.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(ok0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        fdd b2 = fdd.b(new bp(ok0Var, b, auVar, oVar2));
        this.d = b2;
        fdd b3 = fdd.b(new bu(b2));
        this.e = b3;
        this.f = fdd.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
