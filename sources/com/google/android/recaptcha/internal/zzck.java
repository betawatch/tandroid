package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
final class zzck extends lsb implements ow4 {
    public zzck(nz2 nz2Var) {
        super(2, nz2Var);
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        return new zzck(nz2Var);
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzck) create((i03) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        icf.b(obj);
        Thread.currentThread().setPriority(8);
        return emc.a;
    }
}
