package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzfy extends pnb implements av4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ pr2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, pr2 pr2Var, bz2 bz2Var) {
        super(1, bz2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = pr2Var;
    }

    @Override // tg0
    public final bz2 create(bz2 bz2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, bz2Var);
    }

    @Override // av4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((bz2) obj)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        i6f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        xz2 xz2Var = xz2.a;
        return zze == xz2Var ? xz2Var : zze;
    }
}
