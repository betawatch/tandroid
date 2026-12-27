package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class s {
    private final faf a;
    private final faf b;
    private final faf c;
    private final faf d;
    private final faf e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            j9f.i("instance cannot be null");
            throw null;
        }
        rq4 rq4Var = new rq4(context);
        this.a = rq4Var;
        adVar = ac.a;
        baf b = baf.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(rq4Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        baf b2 = baf.b(new al(rq4Var, b, auVar, mVar2));
        this.d = b2;
        this.e = baf.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
