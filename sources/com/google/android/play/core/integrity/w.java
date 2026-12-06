package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class w implements aw {
    private final xcd a;
    private final xcd b;
    private final xcd c;
    private final xcd d;
    private final xcd e;
    private final xcd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            i8d.i("instance cannot be null");
            throw null;
        }
        y43 y43Var = new y43(context, (byte) 1);
        this.a = y43Var;
        bcVar = bb.a;
        tcd b = tcd.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(y43Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        tcd b2 = tcd.b(new bp(y43Var, b, auVar, oVar2));
        this.d = b2;
        tcd b3 = tcd.b(new bu(b2));
        this.e = b3;
        this.f = tcd.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
