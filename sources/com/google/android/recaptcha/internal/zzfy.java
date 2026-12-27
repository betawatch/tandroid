package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzfy extends uyb implements v05 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ eu2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, eu2 eu2Var, o13 o13Var) {
        super(1, o13Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = eu2Var;
    }

    @Override // hi0
    public final o13 create(o13 o13Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, o13Var);
    }

    @Override // v05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((o13) obj)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c4h.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        k23 k23Var = k23.a;
        return zze == k23Var ? k23Var : zze;
    }
}
