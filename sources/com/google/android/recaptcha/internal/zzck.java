package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
final class zzck extends dqb implements hw4 {
    public zzck(qz2 qz2Var) {
        super(2, qz2Var);
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzck(qz2Var);
    }

    @Override // hw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzck) create((l03) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        c9f.b(obj);
        Thread.currentThread().setPriority(8);
        return ojc.a;
    }
}
