package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzcj extends pnb implements ov4 {
    public zzcj(bz2 bz2Var) {
        super(2, bz2Var);
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        return new zzcj(bz2Var);
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcj) create((wz2) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        i6f.b(obj);
        Thread.currentThread().setPriority(8);
        return chc.a;
    }
}
