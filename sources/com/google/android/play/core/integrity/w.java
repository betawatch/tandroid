package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
final class w implements aw {
    private final kfd a;
    private final kfd b;
    private final kfd c;
    private final kfd d;
    private final kfd e;
    private final kfd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            xad.f("instance cannot be null");
            throw null;
        }
        gl0 gl0Var = new gl0(context, (byte) 2);
        this.a = gl0Var;
        bcVar = bb.a;
        gfd b = gfd.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(gl0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        gfd b2 = gfd.b(new bp(gl0Var, b, auVar, oVar2));
        this.d = b2;
        gfd b3 = gfd.b(new bu(b2));
        this.e = b3;
        this.f = gfd.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
