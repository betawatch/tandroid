package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzcj extends sdb implements bt4 {
    public zzcj(iw2 iw2Var) {
        super(2, iw2Var);
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        return new zzcj(iw2Var);
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcj) create((cx2) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        d8i.b(obj);
        Thread.currentThread().setPriority(8);
        return egf.a;
    }
}
