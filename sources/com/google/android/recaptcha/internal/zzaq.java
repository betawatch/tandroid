package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzaq extends vjb implements kt4 {
    public zzaq(kx2 kx2Var) {
        super(2, kx2Var);
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        return new zzaq(kx2Var);
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaq) create((zzhk) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        e2f.b(obj);
        return edc.a;
    }
}
