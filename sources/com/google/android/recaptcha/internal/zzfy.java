package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
final class zzfy extends blb implements st4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ xq2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, xq2 xq2Var, dy2 dy2Var) {
        super(1, dy2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = xq2Var;
    }

    @Override // ag0
    public final dy2 create(dy2 dy2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, dy2Var);
    }

    @Override // st4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((dy2) obj)).invokeSuspend(lec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        m3f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        zy2 zy2Var = zy2.a;
        return zze == zy2Var ? zy2Var : zze;
    }
}
