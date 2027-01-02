package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class s {
    private final kdg a;
    private final kdg b;
    private final kdg c;
    private final kdg d;
    private final kdg e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            tag.j("instance cannot be null");
            throw null;
        }
        b23 b23Var = new b23(context, false);
        this.a = b23Var;
        adVar = ac.a;
        gdg b = gdg.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(b23Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        gdg b2 = gdg.b(new al(b23Var, b, auVar, mVar2));
        this.d = b2;
        this.e = gdg.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
