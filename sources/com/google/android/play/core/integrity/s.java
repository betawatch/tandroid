package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class s {
    private final a9d a;
    private final a9d b;
    private final a9d c;
    private final a9d d;
    private final a9d e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            p4d.j("instance cannot be null");
            throw null;
        }
        f63 f63Var = new f63(context);
        this.a = f63Var;
        adVar = ac.a;
        w8d b = w8d.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(f63Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        w8d b2 = w8d.b(new al(f63Var, b, auVar, mVar2));
        this.d = b2;
        this.e = w8d.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
