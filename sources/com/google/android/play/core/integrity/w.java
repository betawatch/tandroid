package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class w implements aw {
    private final a9d a;
    private final a9d b;
    private final a9d c;
    private final a9d d;
    private final a9d e;
    private final a9d f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            p4d.j("instance cannot be null");
            throw null;
        }
        f63 f63Var = new f63(context);
        this.a = f63Var;
        bcVar = bb.a;
        w8d b = w8d.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(f63Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        w8d b2 = w8d.b(new bp(f63Var, b, auVar, oVar2));
        this.d = b2;
        w8d b3 = w8d.b(new bu(b2));
        this.e = b3;
        this.f = w8d.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
