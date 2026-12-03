package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
final class zzck extends ulb implements av4 {
    public zzck(wy2 wy2Var) {
        super(2, wy2Var);
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzck(wy2Var);
    }

    @Override // av4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzck) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        k4f.b(obj);
        Thread.currentThread().setPriority(8);
        return gfc.a;
    }
}
