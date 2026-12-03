package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
final class zzcj extends tlb implements zu4 {
    public zzcj(wy2 wy2Var) {
        super(2, wy2Var);
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzcj(wy2Var);
    }

    @Override // zu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcj) create((rz2) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        Thread.currentThread().setPriority(8);
        return ffc.a;
    }
}
