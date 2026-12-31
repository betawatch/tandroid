package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzfy extends ajb implements hu4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ bq2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, bq2 bq2Var, hx2 hx2Var) {
        super(1, hx2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = bq2Var;
    }

    @Override // ih0
    public final hx2 create(hx2 hx2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, hx2Var);
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((hx2) obj)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        x7i.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        dy2 dy2Var = dy2.a;
        return zze == dy2Var ? dy2Var : zze;
    }
}
