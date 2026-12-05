package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class w implements aw {
    private final rcd a;
    private final rcd b;
    private final rcd c;
    private final rcd d;
    private final rcd e;
    private final rcd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            b8d.i("instance cannot be null");
            throw null;
        }
        uk0 uk0Var = new uk0(context, false);
        this.a = uk0Var;
        bcVar = bb.a;
        ncd b = ncd.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(uk0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        ncd b2 = ncd.b(new bp(uk0Var, b, auVar, oVar2));
        this.d = b2;
        ncd b3 = ncd.b(new bu(b2));
        this.e = b3;
        this.f = ncd.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
