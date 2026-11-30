package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzfy extends vjb implements ws4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ eq2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, eq2 eq2Var, kx2 kx2Var) {
        super(1, kx2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = eq2Var;
    }

    @Override // qf0
    public final kx2 create(kx2 kx2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, kx2Var);
    }

    @Override // ws4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((kx2) obj)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e2f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        gy2 gy2Var = gy2.a;
        return zze == gy2Var ? gy2Var : zze;
    }
}
