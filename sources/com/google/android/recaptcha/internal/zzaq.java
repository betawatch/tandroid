package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzaq extends i0c implements q15 {
    public zzaq(x13 x13Var) {
        super(2, x13Var);
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        return new zzaq(x13Var);
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaq) create((zzhk) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        jmf.b(obj);
        return nuc.a;
    }
}
