package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class s {
    private final odg a;
    private final odg b;
    private final odg c;
    private final odg d;
    private final odg e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            scg.i("instance cannot be null");
            throw null;
        }
        ml0 ml0Var = new ml0(context, false);
        this.a = ml0Var;
        adVar = ac.a;
        kdg b = kdg.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(ml0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        kdg b2 = kdg.b(new al(ml0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = kdg.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
