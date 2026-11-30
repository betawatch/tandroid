package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzck extends oib implements ft4 {
    public zzck(ix2 ix2Var) {
        super(2, ix2Var);
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        return new zzck(ix2Var);
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzck) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        k0f.b(obj);
        Thread.currentThread().setPriority(8);
        return xbc.a;
    }
}
