package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzfy extends sdb implements ns4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ fp2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, fp2 fp2Var, iw2 iw2Var) {
        super(1, iw2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = fp2Var;
    }

    @Override // hh0
    public final iw2 create(iw2 iw2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, iw2Var);
    }

    @Override // ns4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((iw2) obj)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        d8i.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        dx2 dx2Var = dx2.a;
        return zze == dx2Var ? dx2Var : zze;
    }
}
