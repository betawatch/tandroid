package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzfy extends yib implements ws4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ ar2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, ar2 ar2Var, fy2 fy2Var) {
        super(1, fy2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = ar2Var;
    }

    @Override // qg0
    public final fy2 create(fy2 fy2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, fy2Var);
    }

    @Override // ws4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((fy2) obj)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w0f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        bz2 bz2Var = bz2.a;
        return zze == bz2Var ? bz2Var : zze;
    }
}
