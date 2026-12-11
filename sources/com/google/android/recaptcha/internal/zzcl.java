package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzcl extends hob implements rv4 {
    public zzcl(dz2 dz2Var) {
        super(2, dz2Var);
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new zzcl(dz2Var);
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcl) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        w6f.b(obj);
        Thread.currentThread().setPriority(8);
        return mhc.a;
    }
}
