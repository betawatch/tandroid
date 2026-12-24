package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
final class w implements aw {
    private final yid a;
    private final yid b;
    private final yid c;
    private final yid d;
    private final yid e;
    private final yid f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            hed.e("instance cannot be null");
            throw null;
        }
        x43 x43Var = new x43(context, (char) 0);
        this.a = x43Var;
        bcVar = bb.a;
        uid b = uid.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(x43Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        uid b2 = uid.b(new bp(x43Var, b, auVar, oVar2));
        this.d = b2;
        uid b3 = uid.b(new bu(b2));
        this.e = b3;
        this.f = uid.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
