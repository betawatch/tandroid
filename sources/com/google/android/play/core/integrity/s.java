package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
final class s {
    private final ead a;
    private final ead b;
    private final ead c;
    private final ead d;
    private final ead e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            u5d.j("instance cannot be null");
            throw null;
        }
        pj0 pj0Var = new pj0(context, false);
        this.a = pj0Var;
        adVar = ac.a;
        aad b = aad.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(pj0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        aad b2 = aad.b(new al(pj0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = aad.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
