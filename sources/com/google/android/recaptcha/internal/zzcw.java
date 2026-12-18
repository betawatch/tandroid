package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzcw extends gyb implements l05 {
    int zza;
    final /* synthetic */ xz4 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, xz4 xz4Var, v03 v03Var) {
        super(2, v03Var);
        this.zzb = xz4Var;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, v03Var);
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((q13) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wjf.b(obj);
        if (i != 0) {
            return obj;
        }
        xz4 xz4Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, xz4Var, this);
        r13 r13Var = r13.a;
        return zza == r13Var ? r13Var : zza;
    }
}
