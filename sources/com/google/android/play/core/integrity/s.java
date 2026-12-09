package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class s {
    private final qdd a;
    private final qdd b;
    private final qdd c;
    private final qdd d;
    private final qdd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            c9d.i("instance cannot be null");
            throw null;
        }
        nk0 nk0Var = new nk0(context, 0);
        this.a = nk0Var;
        adVar = ac.a;
        mdd b = mdd.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(nk0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        mdd b2 = mdd.b(new al(nk0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = mdd.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
