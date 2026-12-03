package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
final class s {
    private final dbd a;
    private final dbd b;
    private final dbd c;
    private final dbd d;
    private final dbd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            h7d.j("instance cannot be null");
            throw null;
        }
        u43 u43Var = new u43(context, false);
        this.a = u43Var;
        adVar = ac.a;
        zad b = zad.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(u43Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        zad b2 = zad.b(new al(u43Var, b, auVar, mVar2));
        this.d = b2;
        this.e = zad.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
