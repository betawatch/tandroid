package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class s {
    private final i7d a;
    private final i7d b;
    private final i7d c;
    private final i7d d;
    private final i7d e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            m6d.h("instance cannot be null");
            throw null;
        }
        ej0 ej0Var = new ej0(context, (byte) 2);
        this.a = ej0Var;
        adVar = ac.a;
        e7d b = e7d.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(ej0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        e7d b2 = e7d.b(new al(ej0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = e7d.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
