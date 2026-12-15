package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class s {
    private final ofd a;
    private final ofd b;
    private final ofd c;
    private final ofd d;
    private final ofd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            bbd.f("instance cannot be null");
            throw null;
        }
        gl0 gl0Var = new gl0(context, (byte) 2);
        this.a = gl0Var;
        adVar = ac.a;
        kfd b = kfd.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(gl0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        kfd b2 = kfd.b(new al(gl0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = kfd.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
