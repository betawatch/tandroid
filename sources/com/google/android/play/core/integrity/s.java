package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
final class s {
    private final kfd a;
    private final kfd b;
    private final kfd c;
    private final kfd d;
    private final kfd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            xad.f("instance cannot be null");
            throw null;
        }
        gl0 gl0Var = new gl0(context, (byte) 2);
        this.a = gl0Var;
        adVar = ac.a;
        gfd b = gfd.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(gl0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        gfd b2 = gfd.b(new al(gl0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = gfd.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
