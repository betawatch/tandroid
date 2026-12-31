package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzcj extends ajb implements vu4 {
    public zzcj(hx2 hx2Var) {
        super(2, hx2Var);
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new zzcj(hx2Var);
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcj) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        x7i.b(obj);
        Thread.currentThread().setPriority(8);
        return fgf.a;
    }
}
