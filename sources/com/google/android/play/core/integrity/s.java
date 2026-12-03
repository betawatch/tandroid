package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
final class s {
    private final cbd a;
    private final cbd b;
    private final cbd c;
    private final cbd d;
    private final cbd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            g7d.j("instance cannot be null");
            throw null;
        }
        u43 u43Var = new u43(context, false);
        this.a = u43Var;
        adVar = ac.a;
        yad b = yad.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(u43Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        yad b2 = yad.b(new al(u43Var, b, auVar, mVar2));
        this.d = b2;
        this.e = yad.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
