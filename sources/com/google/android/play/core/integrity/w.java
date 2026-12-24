package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class w implements aw {
    private final osd a;
    private final osd b;
    private final osd c;
    private final osd d;
    private final osd e;
    private final osd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            uod.j("instance cannot be null");
            throw null;
        }
        br4 br4Var = new br4(context);
        this.a = br4Var;
        bcVar = bb.a;
        ksd b = ksd.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(br4Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        ksd b2 = ksd.b(new bp(br4Var, b, auVar, oVar2));
        this.d = b2;
        ksd b3 = ksd.b(new bu(b2));
        this.e = b3;
        this.f = ksd.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
