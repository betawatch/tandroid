package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzfy extends lob implements fv4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ ur2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, ur2 ur2Var, gz2 gz2Var) {
        super(1, gz2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = ur2Var;
    }

    @Override // yg0
    public final gz2 create(gz2 gz2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, gz2Var);
    }

    @Override // fv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((gz2) obj)).invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        f7f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        c03 c03Var = c03.a;
        return zze == c03Var ? c03Var : zze;
    }
}
