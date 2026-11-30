package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzfy extends oib implements rs4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ dq2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, dq2 dq2Var, ix2 ix2Var) {
        super(1, ix2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = dq2Var;
    }

    @Override // qf0
    public final ix2 create(ix2 ix2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, ix2Var);
    }

    @Override // rs4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((ix2) obj)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        k0f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        ey2 ey2Var = ey2.a;
        return zze == ey2Var ? ey2Var : zze;
    }
}
