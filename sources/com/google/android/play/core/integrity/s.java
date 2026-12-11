package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class s {
    private final jdd a;
    private final jdd b;
    private final jdd c;
    private final jdd d;
    private final jdd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            t8d.i("instance cannot be null");
            throw null;
        }
        ok0 ok0Var = new ok0(context, 0);
        this.a = ok0Var;
        adVar = ac.a;
        fdd b = fdd.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(ok0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        fdd b2 = fdd.b(new al(ok0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = fdd.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
