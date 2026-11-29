package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class w implements aw {
    private final u7d a;
    private final u7d b;
    private final u7d c;
    private final u7d d;
    private final u7d e;
    private final u7d f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            w3d.j("instance cannot be null");
            throw null;
        }
        b73 b73Var = new b73(context);
        this.a = b73Var;
        bcVar = bb.a;
        q7d b = q7d.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(b73Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        q7d b2 = q7d.b(new bp(b73Var, b, auVar, oVar2));
        this.d = b2;
        q7d b3 = q7d.b(new bu(b2));
        this.e = b3;
        this.f = q7d.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
