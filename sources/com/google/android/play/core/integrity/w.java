package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class w implements aw {
    private final frd a;
    private final frd b;
    private final frd c;
    private final frd d;
    private final frd e;
    private final frd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            pod.j("instance cannot be null");
            throw null;
        }
        zq4 zq4Var = new zq4(context);
        this.a = zq4Var;
        bcVar = bb.a;
        brd b = brd.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(zq4Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        brd b2 = brd.b(new bp(zq4Var, b, auVar, oVar2));
        this.d = b2;
        brd b3 = brd.b(new bu(b2));
        this.e = b3;
        this.f = brd.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
