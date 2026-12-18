package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzfx extends gyb implements l05 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ kt2 zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfx(zzgb zzgbVar, long j, kt2 kt2Var, v03 v03Var) {
        super(2, v03Var);
        this.zzc = zzgbVar;
        this.zzd = j;
        this.zze = kt2Var;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, v03Var);
        zzfxVar.zzf = obj;
        return zzfxVar;
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfx) create((zzgr) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0087, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r9).zza(r0.zza(), r8) != r5) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (r9 == r5) goto L32;
     */
    @Override // jh0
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
        r13 r13Var = r13.a;
        try {
            if (i == 0) {
                wjf.b(obj);
                zzgrVar = (zzgr) this.zzf;
                zzfpVar = this.zzc.zza;
                long j = this.zzd;
                this.zzf = zzgrVar;
                this.zza = zzgrVar;
                this.zzb = 1;
                obj = zzfpVar.zzp(j, this);
                if (obj != r13Var) {
                    zzgrVar2 = zzgrVar;
                }
                return r13Var;
            }
            if (i == 1) {
                zzgrVar = (zzgr) this.zza;
                zzgrVar2 = (zzgr) this.zzf;
                wjf.b(obj);
            } else if (i == 2) {
                zzgrVar3 = (zzgr) this.zzf;
                wjf.b(obj);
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
                    wjf.b(obj);
                    zzgb zzgbVar2 = this.zzc;
                    zzdsVar = zzdv.zzb;
                    zzgbVar2.zzf = zzdsVar;
                    return Boolean.valueOf(((lt2) this.zze).B(fsc.a));
                }
                zzgrVar3 = (zzgr) this.zzf;
                wjf.b(obj);
                this.zzf = null;
                this.zzb = 4;
            }
            this.zzf = zzgrVar2;
            this.zza = null;
            this.zzb = 2;
            obj = ((zzhf) obj).zza(zzgrVar.zza(), this);
            if (obj != r13Var) {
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
            return r13Var;
        } catch (zzcg e) {
            this.zzc.zzd = e;
            throw e;
        }
    }
}
