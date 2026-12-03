package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzaq extends ulb implements bv4 {
    public zzaq(xy2 xy2Var) {
        super(2, xy2Var);
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzaq(xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaq) create((zzhk) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        return gfc.a;
    }
}
