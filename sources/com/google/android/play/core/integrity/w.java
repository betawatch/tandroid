package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class w implements aw {
    private final dad a;
    private final dad b;
    private final dad c;
    private final dad d;
    private final dad e;
    private final dad f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            s5d.j("instance cannot be null");
            throw null;
        }
        pj0 pj0Var = new pj0(context, false);
        this.a = pj0Var;
        bcVar = bb.a;
        z9d b = z9d.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(pj0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        z9d b2 = z9d.b(new bp(pj0Var, b, auVar, oVar2));
        this.d = b2;
        z9d b3 = z9d.b(new bu(b2));
        this.e = b3;
        this.f = z9d.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
