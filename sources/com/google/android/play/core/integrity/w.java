package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class w implements aw {
    private final faf a;
    private final faf b;
    private final faf c;
    private final faf d;
    private final faf e;
    private final faf f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            j9f.i("instance cannot be null");
            throw null;
        }
        rq4 rq4Var = new rq4(context);
        this.a = rq4Var;
        bcVar = bb.a;
        baf b = baf.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(rq4Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        baf b2 = baf.b(new bp(rq4Var, b, auVar, oVar2));
        this.d = b2;
        baf b3 = baf.b(new bu(b2));
        this.e = b3;
        this.f = baf.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
