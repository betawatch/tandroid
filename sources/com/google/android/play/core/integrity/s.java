package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class s {
    private final frd a;
    private final frd b;
    private final frd c;
    private final frd d;
    private final frd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            pod.j("instance cannot be null");
            throw null;
        }
        zq4 zq4Var = new zq4(context);
        this.a = zq4Var;
        adVar = ac.a;
        brd b = brd.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(zq4Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        brd b2 = brd.b(new al(zq4Var, b, auVar, mVar2));
        this.d = b2;
        this.e = brd.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
