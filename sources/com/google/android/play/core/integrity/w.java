package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
final class w implements aw {
    private final mfd a;
    private final mfd b;
    private final mfd c;
    private final mfd d;
    private final mfd e;
    private final mfd f;

    public w(Context context, v vVar) {
        bc bcVar;
        o oVar;
        o oVar2;
        if (context == null) {
            zad.f("instance cannot be null");
            throw null;
        }
        gl0 gl0Var = new gl0(context, (byte) 2);
        this.a = gl0Var;
        bcVar = bb.a;
        ifd b = ifd.b(bcVar);
        this.b = b;
        oVar = n.a;
        au auVar = new au(gl0Var, oVar);
        this.c = auVar;
        oVar2 = n.a;
        ifd b2 = ifd.b(new bp(gl0Var, b, auVar, oVar2));
        this.d = b2;
        ifd b3 = ifd.b(new bu(b2));
        this.e = b3;
        this.f = ifd.b(new ba(b2, b3));
    }

    @Override // com.google.android.play.core.integrity.aw
    public final StandardIntegrityManager a() {
        return (StandardIntegrityManager) this.f.a();
    }
}
