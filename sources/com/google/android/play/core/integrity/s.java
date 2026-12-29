package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class s {
    private final y5g a;
    private final y5g b;
    private final y5g c;
    private final y5g d;
    private final y5g e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            i3g.j("instance cannot be null");
            throw null;
        }
        sl0 sl0Var = new sl0(context, false);
        this.a = sl0Var;
        adVar = ac.a;
        u5g b = u5g.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(sl0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        u5g b2 = u5g.b(new al(sl0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = u5g.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
