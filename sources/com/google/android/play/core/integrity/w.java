package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class w implements aw {
    private final kdg a;
    private final kdg b;
    private final kdg c;
    private final kdg d;
    private final kdg e;
    private final kdg f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            tag.j("instance cannot be null");
            throw null;
        }
        b23 b23Var = new b23(context, false);
        this.a = b23Var;
        bcVar = bb.a;
        gdg b = gdg.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(b23Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        gdg b2 = gdg.b(new bp(b23Var, b, auVar, oVar2));
        this.d = b2;
        gdg b3 = gdg.b(new bu(b2));
        this.e = b3;
        this.f = gdg.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
