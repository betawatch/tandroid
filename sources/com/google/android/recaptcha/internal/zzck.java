package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzck extends b0c implements k15 {
    public zzck(p13 p13Var) {
        super(2, p13Var);
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        return new zzck(p13Var);
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzck) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        q5h.b(obj);
        Thread.currentThread().setPriority(8);
        return rde.a;
    }
}
