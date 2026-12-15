package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
final class zzfz extends zpb implements gw4 {
    int zza;
    final /* synthetic */ zzgb zzb;
    final /* synthetic */ fs2 zzc;
    final /* synthetic */ zzhk zzd;
    final /* synthetic */ long zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfz(zzgb zzgbVar, fs2 fs2Var, zzhk zzhkVar, long j, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzgbVar;
        this.zzc = fs2Var;
        this.zzd = zzhkVar;
        this.zze = j;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzfz(this.zzb, this.zzc, this.zzd, this.zze, qz2Var);
    }

    @Override // gw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfz) create((l03) obj, (qz2) obj2)).invokeSuspend(mjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        zzcg zzcgVar;
        zzfz zzfzVar;
        zzdr zzdrVar;
        zzcg e;
        zzcx zzcxVar;
        zzfw zzfwVar;
        zzfy zzfyVar;
        if (this.zza != 0) {
            try {
                a9f.b(obj);
                zzfzVar = this;
            } catch (zzcg e2) {
                zzcgVar = e2;
                zzfzVar = this;
                zzgb zzgbVar = zzfzVar.zzb;
                zzdrVar = zzdv.zzd;
                zzgbVar.zzf = zzdrVar;
                ((gs2) zzfzVar.zzc).P(zzcgVar);
                return mjc.a;
            }
        } else {
            a9f.b(obj);
            try {
                zzcxVar = zzcx.zza;
                zzgb zzgbVar2 = this.zzb;
                zzfwVar = new zzfw(zzgbVar2);
                zzfyVar = new zzfy(this.zzd, zzgbVar2, this.zze, this.zzc, null);
                this.zza = 1;
                zzfzVar = this;
            } catch (zzcg e3) {
                e = e3;
                zzfzVar = this;
                zzcgVar = e;
                zzgb zzgbVar3 = zzfzVar.zzb;
                zzdrVar = zzdv.zzd;
                zzgbVar3.zzf = zzdrVar;
                ((gs2) zzfzVar.zzc).P(zzcgVar);
                return mjc.a;
            }
            try {
                obj = zzcxVar.zzb(zzfwVar, 100L, 1000L, 2.0d, zzfyVar, zzfzVar);
                m03 m03Var = m03.a;
                if (obj == m03Var) {
                    return m03Var;
                }
            } catch (zzcg e4) {
                e = e4;
                zzcgVar = e;
                zzgb zzgbVar32 = zzfzVar.zzb;
                zzdrVar = zzdv.zzd;
                zzgbVar32.zzf = zzdrVar;
                ((gs2) zzfzVar.zzc).P(zzcgVar);
                return mjc.a;
            }
        }
        ((Boolean) obj).getClass();
        return mjc.a;
    }
}
