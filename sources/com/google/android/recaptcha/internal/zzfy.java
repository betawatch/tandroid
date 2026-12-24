package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzfy extends i0c implements c15 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ nu2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, nu2 nu2Var, x13 x13Var) {
        super(1, x13Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = nu2Var;
    }

    @Override // ki0
    public final x13 create(x13 x13Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, x13Var);
    }

    @Override // c15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((x13) obj)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        jmf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        t23 t23Var = t23.a;
        return zze == t23Var ? t23Var : zze;
    }
}
