package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzfy extends gyb implements xz4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ kt2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, kt2 kt2Var, v03 v03Var) {
        super(1, v03Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = kt2Var;
    }

    @Override // jh0
    public final v03 create(v03 v03Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, v03Var);
    }

    @Override // xz4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((v03) obj)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wjf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        r13 r13Var = r13.a;
        return zze == r13Var ? r13Var : zze;
    }
}
