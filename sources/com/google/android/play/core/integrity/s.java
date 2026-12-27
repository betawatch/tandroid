package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class s {
    private final ubf a;
    private final ubf b;
    private final ubf c;
    private final ubf d;
    private final ubf e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            yaf.i("instance cannot be null");
            throw null;
        }
        sq4 sq4Var = new sq4(context);
        this.a = sq4Var;
        adVar = ac.a;
        qbf b = qbf.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(sq4Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        qbf b2 = qbf.b(new al(sq4Var, b, auVar, mVar2));
        this.d = b2;
        this.e = qbf.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
