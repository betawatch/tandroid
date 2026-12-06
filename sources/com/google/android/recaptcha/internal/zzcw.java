package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzcw extends pnb implements ov4 {
    int zza;
    final /* synthetic */ av4 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, av4 av4Var, bz2 bz2Var) {
        super(2, bz2Var);
        this.zzb = av4Var;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, bz2Var);
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((wz2) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        i6f.b(obj);
        if (i != 0) {
            return obj;
        }
        av4 av4Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, av4Var, this);
        xz2 xz2Var = xz2.a;
        return zza == xz2Var ? xz2Var : zza;
    }
}
