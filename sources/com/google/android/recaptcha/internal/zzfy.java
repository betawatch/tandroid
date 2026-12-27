package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzfy extends b0c implements w05 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ fu2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, fu2 fu2Var, p13 p13Var) {
        super(1, p13Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = fu2Var;
    }

    @Override // hi0
    public final p13 create(p13 p13Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, p13Var);
    }

    @Override // w05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((p13) obj)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q5h.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        l23 l23Var = l23.a;
        return zze == l23Var ? l23Var : zze;
    }
}
