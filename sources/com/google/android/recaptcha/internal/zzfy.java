package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
final class zzfy extends tlb implements lu4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ kr2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, kr2 kr2Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = kr2Var;
    }

    @Override // ng0
    public final wy2 create(wy2 wy2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, wy2Var);
    }

    @Override // lu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((wy2) obj)).invokeSuspend(ffc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        j4f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        sz2 sz2Var = sz2.a;
        return zze == sz2Var ? sz2Var : zze;
    }
}
