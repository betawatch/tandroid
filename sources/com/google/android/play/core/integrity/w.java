package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class w implements aw {
    private final cbd a;
    private final cbd b;
    private final cbd c;
    private final cbd d;
    private final cbd e;
    private final cbd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            h7d.j("instance cannot be null");
            throw null;
        }
        v43 v43Var = new v43(context, false);
        this.a = v43Var;
        bcVar = bb.a;
        yad b = yad.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(v43Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        yad b2 = yad.b(new bp(v43Var, b, auVar, oVar2));
        this.d = b2;
        yad b3 = yad.b(new bu(b2));
        this.e = b3;
        this.f = yad.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
