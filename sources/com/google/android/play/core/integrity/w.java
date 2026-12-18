package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class w implements aw {
    private final aqd a;
    private final aqd b;
    private final aqd c;
    private final aqd d;
    private final aqd e;
    private final aqd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            ild.c("instance cannot be null");
            throw null;
        }
        rl0 rl0Var = new rl0(context, (byte) 2);
        this.a = rl0Var;
        bcVar = bb.a;
        wpd b = wpd.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(rl0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        wpd b2 = wpd.b(new bp(rl0Var, b, auVar, oVar2));
        this.d = b2;
        wpd b3 = wpd.b(new bu(b2));
        this.e = b3;
        this.f = wpd.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
