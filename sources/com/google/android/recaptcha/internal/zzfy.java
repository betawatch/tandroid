package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzfy extends lqb implements xw4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ rr2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, rr2 rr2Var, wy2 wy2Var) {
        super(1, wy2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = rr2Var;
    }

    @Override // oh0
    public final wy2 create(wy2 wy2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, wy2Var);
    }

    @Override // xw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((wy2) obj)).invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wzh.b(obj);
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
