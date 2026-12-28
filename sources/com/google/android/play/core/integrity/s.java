package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class s {
    private final e2g a;
    private final e2g b;
    private final e2g c;
    private final e2g d;
    private final e2g e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            i1g.h("instance cannot be null");
            throw null;
        }
        sl0 sl0Var = new sl0(context, false);
        this.a = sl0Var;
        adVar = ac.a;
        a2g b = a2g.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(sl0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        a2g b2 = a2g.b(new al(sl0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = a2g.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
