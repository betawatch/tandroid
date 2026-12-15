package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
final class s {
    private final bfd a;
    private final bfd b;
    private final bfd c;
    private final bfd d;
    private final bfd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            oad.f("instance cannot be null");
            throw null;
        }
        gl0 gl0Var = new gl0(context, (byte) 2);
        this.a = gl0Var;
        adVar = ac.a;
        xed b = xed.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(gl0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        xed b2 = xed.b(new al(gl0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = xed.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
