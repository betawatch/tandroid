package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
final class zzcj extends spb implements ew4 {
    public zzcj(qz2 qz2Var) {
        super(2, qz2Var);
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzcj(qz2Var);
    }

    @Override // ew4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcj) create((l03) obj, (qz2) obj2)).invokeSuspend(fjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        q8f.b(obj);
        Thread.currentThread().setPriority(8);
        return fjc.a;
    }
}
