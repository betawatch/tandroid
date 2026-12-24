package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
final class zzaq extends lsb implements ow4 {
    public zzaq(nz2 nz2Var) {
        super(2, nz2Var);
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        return new zzaq(nz2Var);
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaq) create((zzhk) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        icf.b(obj);
        return emc.a;
    }
}
