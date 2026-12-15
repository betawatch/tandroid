package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
final class w implements aw {
    private final bfd a;
    private final bfd b;
    private final bfd c;
    private final bfd d;
    private final bfd e;
    private final bfd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            oad.f("instance cannot be null");
            throw null;
        }
        gl0 gl0Var = new gl0(context, (byte) 2);
        this.a = gl0Var;
        bcVar = bb.a;
        xed b = xed.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(gl0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        xed b2 = xed.b(new bp(gl0Var, b, auVar, oVar2));
        this.d = b2;
        xed b3 = xed.b(new bu(b2));
        this.e = b3;
        this.f = xed.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
