package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzfx extends i0c implements q15 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ nu2 zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfx(zzgb zzgbVar, long j, nu2 nu2Var, x13 x13Var) {
        super(2, x13Var);
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = nu2Var;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, x13Var);
        zzfxVar.zzf = obj;
        return zzfxVar;
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfx) create((zzgr) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0087, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r9).zza(r0.zza(), r8) != r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (r9 == r5) goto L32;
     */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgr zzgrVar;
        zzfp zzfpVar;
        zzgr zzgrVar2;
        zzgr zzgrVar3;
        zzfp zzfpVar2;
        zzds zzdsVar;
        int i = this.zzb;
        t23 t23Var = t23.a;
        try {
            if (i == 0) {
                jmf.b(obj);
                zzgrVar = (zzgr) this.zzf;
                zzfpVar = this.zzc.zza;
                long j = this.zzd;
                this.zzf = zzgrVar;
                this.zza = zzgrVar;
                this.zzb = 1;
                obj = zzfpVar.zzp(j, this);
                if (obj != t23Var) {
                    zzgrVar2 = zzgrVar;
                }
                return t23Var;
            }
            if (i == 1) {
                zzgrVar = (zzgr) this.zza;
                zzgrVar2 = (zzgr) this.zzf;
                jmf.b(obj);
            } else if (i == 2) {
                zzgrVar3 = (zzgr) this.zzf;
                jmf.b(obj);
                zzxn zzxnVar = (zzxn) obj;
                zzgb zzgbVar = this.zzc;
                zzgbVar.zze = zzxnVar;
                zzfpVar2 = zzgbVar.zza;
                long j2 = this.zzd;
                this.zzf = zzgrVar3;
                this.zzb = 3;
                obj = zzfpVar2.zzn(zzxnVar, j2, this);
            } else {
                if (i != 3) {
                    jmf.b(obj);
                    zzgb zzgbVar2 = this.zzc;
                    zzdsVar = zzdv.zzb;
                    zzgbVar2.zzf = zzdsVar;
                    return Boolean.valueOf(((ou2) this.zze).B(nuc.a));
                }
                zzgrVar3 = (zzgr) this.zzf;
                jmf.b(obj);
                this.zzf = null;
                this.zzb = 4;
            }
            this.zzf = zzgrVar2;
            this.zza = null;
            this.zzb = 2;
            obj = ((zzhf) obj).zza(zzgrVar.zza(), this);
            if (obj != t23Var) {
                zzgrVar3 = zzgrVar2;
                zzxn zzxnVar2 = (zzxn) obj;
                zzgb zzgbVar3 = this.zzc;
                zzgbVar3.zze = zzxnVar2;
                zzfpVar2 = zzgbVar3.zza;
                long j22 = this.zzd;
                this.zzf = zzgrVar3;
                this.zzb = 3;
                obj = zzfpVar2.zzn(zzxnVar2, j22, this);
            }
            return t23Var;
        } catch (zzcg e) {
            this.zzc.zzd = e;
            throw e;
        }
    }
}
