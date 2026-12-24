package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
final class zzfz extends lsb implements ow4 {
    int zza;
    final /* synthetic */ zzgb zzb;
    final /* synthetic */ ds2 zzc;
    final /* synthetic */ zzhk zzd;
    final /* synthetic */ long zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfz(zzgb zzgbVar, ds2 ds2Var, zzhk zzhkVar, long j, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzb = zzgbVar;
        this.zzc = ds2Var;
        this.zzd = zzhkVar;
        this.zze = j;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        return new zzfz(this.zzb, this.zzc, this.zzd, this.zze, nz2Var);
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfz) create((i03) obj, (nz2) obj2)).invokeSuspend(emc.a);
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
                jcf.b(obj);
                zzfzVar = this;
            } catch (zzcg e2) {
                zzcgVar = e2;
                zzfzVar = this;
                zzgb zzgbVar = zzfzVar.zzb;
                zzdrVar = zzdv.zzd;
                zzgbVar.zzf = zzdrVar;
                ((es2) zzfzVar.zzc).P(zzcgVar);
                return emc.a;
            }
        } else {
            jcf.b(obj);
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
                ((es2) zzfzVar.zzc).P(zzcgVar);
                return emc.a;
            }
            try {
                obj = zzcxVar.zzb(zzfwVar, 100L, 1000L, 2.0d, zzfyVar, zzfzVar);
                j03 j03Var = j03.a;
                if (obj == j03Var) {
                    return j03Var;
                }
            } catch (zzcg e4) {
                e = e4;
                zzcgVar = e;
                zzgb zzgbVar32 = zzfzVar.zzb;
                zzdrVar = zzdv.zzd;
                zzgbVar32.zzf = zzdrVar;
                ((es2) zzfzVar.zzc).P(zzcgVar);
                return emc.a;
            }
        }
        ((Boolean) obj).getClass();
        return emc.a;
    }
}
