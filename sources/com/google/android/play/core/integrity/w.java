package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class w implements aw {
    private final y5g a;
    private final y5g b;
    private final y5g c;
    private final y5g d;
    private final y5g e;
    private final y5g f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            i3g.j("instance cannot be null");
            throw null;
        }
        sl0 sl0Var = new sl0(context, false);
        this.a = sl0Var;
        bcVar = bb.a;
        u5g b = u5g.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(sl0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        u5g b2 = u5g.b(new bp(sl0Var, b, auVar, oVar2));
        this.d = b2;
        u5g b3 = u5g.b(new bu(b2));
        this.e = b3;
        this.f = u5g.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
