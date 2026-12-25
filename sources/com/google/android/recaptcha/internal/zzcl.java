package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzcl extends bzb implements o15 {
    public zzcl(v13 v13Var) {
        super(2, v13Var);
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new zzcl(v13Var);
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcl) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        blf.b(obj);
        Thread.currentThread().setPriority(8);
        return etc.a;
    }
}
