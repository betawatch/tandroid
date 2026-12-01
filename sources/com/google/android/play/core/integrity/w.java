package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
final class w implements aw {
    private final ead a;
    private final ead b;
    private final ead c;
    private final ead d;
    private final ead e;
    private final ead f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            u5d.j("instance cannot be null");
            throw null;
        }
        pj0 pj0Var = new pj0(context, false);
        this.a = pj0Var;
        bcVar = bb.a;
        aad b = aad.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(pj0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        aad b2 = aad.b(new bp(pj0Var, b, auVar, oVar2));
        this.d = b2;
        aad b3 = aad.b(new bu(b2));
        this.e = b3;
        this.f = aad.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
