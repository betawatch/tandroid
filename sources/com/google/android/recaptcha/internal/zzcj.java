package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class zzcj extends fqb implements jw4 {
    public zzcj(qz2 qz2Var) {
        super(2, qz2Var);
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzcj(qz2Var);
    }

    @Override // jw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcj) create((l03) obj, (qz2) obj2)).invokeSuspend(qjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        e9f.b(obj);
        Thread.currentThread().setPriority(8);
        return qjc.a;
    }
}
