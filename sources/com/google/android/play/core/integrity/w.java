package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class w implements aw {
    private final ubf a;
    private final ubf b;
    private final ubf c;
    private final ubf d;
    private final ubf e;
    private final ubf f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            yaf.i("instance cannot be null");
            throw null;
        }
        sq4 sq4Var = new sq4(context);
        this.a = sq4Var;
        bcVar = bb.a;
        qbf b = qbf.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(sq4Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        qbf b2 = qbf.b(new bp(sq4Var, b, auVar, oVar2));
        this.d = b2;
        qbf b3 = qbf.b(new bu(b2));
        this.e = b3;
        this.f = qbf.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
