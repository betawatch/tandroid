package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzfy extends hob implements dv4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ tr2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, tr2 tr2Var, dz2 dz2Var) {
        super(1, dz2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = tr2Var;
    }

    @Override // yg0
    public final dz2 create(dz2 dz2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, dz2Var);
    }

    @Override // dv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((dz2) obj)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w6f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        zz2 zz2Var = zz2.a;
        return zze == zz2Var ? zz2Var : zze;
    }
}
