package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
final class zzfy extends lsb implements aw4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ ds2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, ds2 ds2Var, nz2 nz2Var) {
        super(1, nz2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = ds2Var;
    }

    @Override // yg0
    public final nz2 create(nz2 nz2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, nz2Var);
    }

    @Override // aw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((nz2) obj)).invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        icf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        j03 j03Var = j03.a;
        return zze == j03Var ? j03Var : zze;
    }
}
