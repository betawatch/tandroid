package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzaq extends lqb implements lx4 {
    public zzaq(wy2 wy2Var) {
        super(2, wy2Var);
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzaq(wy2Var);
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaq) create((zzhk) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        wzh.b(obj);
        return a8f.a;
    }
}
