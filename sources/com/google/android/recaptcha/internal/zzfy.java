package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzfy extends bzb implements a15 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ lu2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, lu2 lu2Var, v13 v13Var) {
        super(1, v13Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = lu2Var;
    }

    @Override // ki0
    public final v13 create(v13 v13Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, v13Var);
    }

    @Override // a15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((v13) obj)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        r23 r23Var = r23.a;
        return zze == r23Var ? r23Var : zze;
    }
}
