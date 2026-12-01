package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class zzcj extends alb implements hu4 {
    public zzcj(dy2 dy2Var) {
        super(2, dy2Var);
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new zzcj(dy2Var);
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcj) create((yy2) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        l3f.b(obj);
        Thread.currentThread().setPriority(8);
        return jec.a;
    }
}
