package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class w implements aw {
    private final ofd a;
    private final ofd b;
    private final ofd c;
    private final ofd d;
    private final ofd e;
    private final ofd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            bbd.f("instance cannot be null");
            throw null;
        }
        gl0 gl0Var = new gl0(context, (byte) 2);
        this.a = gl0Var;
        bcVar = bb.a;
        kfd b = kfd.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(gl0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        kfd b2 = kfd.b(new bp(gl0Var, b, auVar, oVar2));
        this.d = b2;
        kfd b3 = kfd.b(new bu(b2));
        this.e = b3;
        this.f = kfd.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
