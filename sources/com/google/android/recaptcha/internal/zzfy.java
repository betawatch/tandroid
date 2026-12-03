package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzfy extends ulb implements nu4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ lr2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, lr2 lr2Var, xy2 xy2Var) {
        super(1, xy2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = lr2Var;
    }

    @Override // og0
    public final xy2 create(xy2 xy2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, xy2Var);
    }

    @Override // nu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((xy2) obj)).invokeSuspend(gfc.a);
    }

    @Override // og0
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
        tz2 tz2Var = tz2.a;
        return zze == tz2Var ? tz2Var : zze;
    }
}
