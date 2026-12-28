package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzfy extends dob implements ww4 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ qr2 zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfy(zzhk zzhkVar, zzgb zzgbVar, long j, qr2 qr2Var, uy2 uy2Var) {
        super(1, uy2Var);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = qr2Var;
    }

    @Override // oh0
    public final uy2 create(uy2 uy2Var) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, uy2Var);
    }

    @Override // ww4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((uy2) obj)).invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        gwh.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object zze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        qz2 qz2Var = qz2.a;
        return zze == qz2Var ? qz2Var : zze;
    }
}
