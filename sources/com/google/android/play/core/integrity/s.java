package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class s {
    private final osd a;
    private final osd b;
    private final osd c;
    private final osd d;
    private final osd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            uod.j("instance cannot be null");
            throw null;
        }
        br4 br4Var = new br4(context);
        this.a = br4Var;
        adVar = ac.a;
        ksd b = ksd.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(br4Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        ksd b2 = ksd.b(new al(br4Var, b, auVar, mVar2));
        this.d = b2;
        this.e = ksd.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
