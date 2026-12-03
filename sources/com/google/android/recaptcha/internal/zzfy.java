package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
final class zzfy extends ulb implements mu4 {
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

    @Override // mu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((wy2) obj)).invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        k4f.b(obj);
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
