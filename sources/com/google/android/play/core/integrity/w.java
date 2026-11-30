package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class w implements aw {
    private final i7d a;
    private final i7d b;
    private final i7d c;
    private final i7d d;
    private final i7d e;
    private final i7d f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            m6d.h("instance cannot be null");
            throw null;
        }
        ej0 ej0Var = new ej0(context, (byte) 2);
        this.a = ej0Var;
        bcVar = bb.a;
        e7d b = e7d.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(ej0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        e7d b2 = e7d.b(new bp(ej0Var, b, auVar, oVar2));
        this.d = b2;
        e7d b3 = e7d.b(new bu(b2));
        this.e = b3;
        this.f = e7d.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
