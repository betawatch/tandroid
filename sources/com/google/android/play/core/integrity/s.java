package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
final class s {
    private final yid a;
    private final yid b;
    private final yid c;
    private final yid d;
    private final yid e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            hed.f("instance cannot be null");
            throw null;
        }
        x43 x43Var = new x43(context, (char) 0);
        this.a = x43Var;
        adVar = ac.a;
        uid b = uid.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(x43Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        uid b2 = uid.b(new al(x43Var, b, auVar, mVar2));
        this.d = b2;
        this.e = uid.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
