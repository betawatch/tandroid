package com.google.android.play.core.integrity;

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
final class s {
    private final mfd a;
    private final mfd b;
    private final mfd c;
    private final mfd d;
    private final mfd e;

    public s(Context context, r rVar) {
        ad adVar;
        m mVar;
        m mVar2;
        if (context == null) {
            zad.f("instance cannot be null");
            throw null;
        }
        gl0 gl0Var = new gl0(context, (byte) 2);
        this.a = gl0Var;
        adVar = ac.a;
        ifd b = ifd.b(adVar);
        this.b = b;
        mVar = l.a;
        au auVar = new au(gl0Var, mVar);
        this.c = auVar;
        mVar2 = l.a;
        ifd b2 = ifd.b(new al(gl0Var, b, auVar, mVar2));
        this.d = b2;
        this.e = ifd.b(new ab(b2));
    }

    public final IntegrityManager a() {
        return (IntegrityManager) this.e.a();
    }
}
