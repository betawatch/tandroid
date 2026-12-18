package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzft extends gyb implements xz4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, v03 v03Var) {
        super(1, v03Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // jh0
    public final v03 create(v03 v03Var) {
        return new zzft(this.zzb, this.zzc, v03Var);
    }

    @Override // xz4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((v03) obj)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wjf.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = jnf.a(j, zzfsVar, this);
            r13 r13Var = r13.a;
            if (a == r13Var) {
                return r13Var;
            }
        }
        return fsc.a;
    }
}
