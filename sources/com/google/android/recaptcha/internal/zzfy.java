package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class zzfy extends fqb implements vv4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ fs2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, fs2 fs2Var, qz2 qz2Var) {
        super(1, qz2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = fs2Var;
    }

    @Override // yg0
    public final qz2 create(qz2 qz2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, qz2Var);
    }

    @Override // vv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((qz2) obj)).invokeSuspend(qjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e9f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        m03 m03Var = m03.a;
        return zze == m03Var ? m03Var : zze;
    }
}
