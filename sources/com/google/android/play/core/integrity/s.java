package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class s {
    private final xcd a;
    private final xcd b;
    private final xcd c;
    private final xcd d;
    private final xcd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            i8d.i("instance cannot be null");
            throw null;
        }
        y43 y43Var = new y43(context, (byte) 1);
        this.a = y43Var;
        adVar = ac.a;
        tcd b = tcd.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(y43Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        tcd b2 = tcd.b(new al(y43Var, b, auVar, mVar2));
        this.d = b2;
        this.e = tcd.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
