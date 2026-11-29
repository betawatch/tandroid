package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class s {
    private final u7d a;
    private final u7d b;
    private final u7d c;
    private final u7d d;
    private final u7d e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            w3d.j("instance cannot be null");
            throw null;
        }
        b73 b73Var = new b73(context);
        this.a = b73Var;
        adVar = ac.a;
        q7d b = q7d.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(b73Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        q7d b2 = q7d.b(new al(b73Var, b, auVar, mVar2));
        this.d = b2;
        this.e = q7d.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
