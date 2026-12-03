package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzcl extends ulb implements bv4 {
    public zzcl(xy2 xy2Var) {
        super(2, xy2Var);
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzcl(xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcl) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        Thread.currentThread().setPriority(8);
        return gfc.a;
    }
}
