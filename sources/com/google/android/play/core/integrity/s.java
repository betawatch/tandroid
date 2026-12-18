package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class s {
    private final aqd a;
    private final aqd b;
    private final aqd c;
    private final aqd d;
    private final aqd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            ild.c("instance cannot be null");
            throw null;
        }
        rl0 rl0Var = new rl0(context, (byte) 2);
        this.a = rl0Var;
        adVar = ac.a;
        wpd b = wpd.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(rl0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        wpd b2 = wpd.b(new al(rl0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = wpd.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
