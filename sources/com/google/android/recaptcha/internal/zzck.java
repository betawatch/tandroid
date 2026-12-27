package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzck extends uyb implements j15 {
    public zzck(o13 o13Var) {
        super(2, o13Var);
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new zzck(o13Var);
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzck) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        c4h.b(obj);
        Thread.currentThread().setPriority(8);
        return fce.a;
    }
}
