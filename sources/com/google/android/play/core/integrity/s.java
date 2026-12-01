package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class s {
    private final dad a;
    private final dad b;
    private final dad c;
    private final dad d;
    private final dad e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            s5d.j("instance cannot be null");
            throw null;
        }
        pj0 pj0Var = new pj0(context, false);
        this.a = pj0Var;
        adVar = ac.a;
        z9d b = z9d.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(pj0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        z9d b2 = z9d.b(new al(pj0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = z9d.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
