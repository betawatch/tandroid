package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class w implements aw {
    private final odg a;
    private final odg b;
    private final odg c;
    private final odg d;
    private final odg e;
    private final odg f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            scg.i("instance cannot be null");
            throw null;
        }
        ml0 ml0Var = new ml0(context, false);
        this.a = ml0Var;
        bcVar = bb.a;
        kdg b = kdg.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(ml0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        kdg b2 = kdg.b(new bp(ml0Var, b, auVar, oVar2));
        this.d = b2;
        kdg b3 = kdg.b(new bu(b2));
        this.e = b3;
        this.f = kdg.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
