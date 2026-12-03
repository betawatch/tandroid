package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
            h7d.j("instance cannot be null");
            throw null;
        }
        v43 v43Var = new v43(context, false);
        this.a = v43Var;
        adVar = ac.a;
        yad b = yad.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(v43Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        yad b2 = yad.b(new al(v43Var, b, auVar, mVar2));
        this.d = b2;
        this.e = yad.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
