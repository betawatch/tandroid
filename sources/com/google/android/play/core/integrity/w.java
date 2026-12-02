package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
final class w implements aw {
    private final dbd a;
    private final dbd b;
    private final dbd c;
    private final dbd d;
    private final dbd e;
    private final dbd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            h7d.j("instance cannot be null");
            throw null;
        }
        u43 u43Var = new u43(context, false);
        this.a = u43Var;
        bcVar = bb.a;
        zad b = zad.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(u43Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        zad b2 = zad.b(new bp(u43Var, b, auVar, oVar2));
        this.d = b2;
        zad b3 = zad.b(new bu(b2));
        this.e = b3;
        this.f = zad.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
