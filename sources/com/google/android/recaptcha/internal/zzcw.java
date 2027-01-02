package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzcw extends sdb implements bt4 {
    int zza;
    final /* synthetic */ ns4 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, ns4 ns4Var, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzb = ns4Var;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, iw2Var);
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((cx2) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        d8i.b(obj);
        if (i != 0) {
            return obj;
        }
        ns4 ns4Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, ns4Var, this);
        dx2 dx2Var = dx2.a;
        return zza == dx2Var ? dx2Var : zza;
    }
}
