package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class w implements aw {
    private final qdd a;
    private final qdd b;
    private final qdd c;
    private final qdd d;
    private final qdd e;
    private final qdd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            c9d.i("instance cannot be null");
            throw null;
        }
        nk0 nk0Var = new nk0(context, 0);
        this.a = nk0Var;
        bcVar = bb.a;
        mdd b = mdd.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(nk0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        mdd b2 = mdd.b(new bp(nk0Var, b, auVar, oVar2));
        this.d = b2;
        mdd b3 = mdd.b(new bu(b2));
        this.e = b3;
        this.f = mdd.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
