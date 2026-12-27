package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzfz extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzgb zzb;
    final /* synthetic */ eu2 zzc;
    final /* synthetic */ zzhk zzd;
    final /* synthetic */ long zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfz(zzgb zzgbVar, eu2 eu2Var, zzhk zzhkVar, long j, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzgbVar;
        this.zzc = eu2Var;
        this.zzd = zzhkVar;
        this.zze = j;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new zzfz(this.zzb, this.zzc, this.zzd, this.zze, o13Var);
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfz) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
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
                c4h.b(obj);
                zzfzVar = this;
            } catch (zzcg e2) {
                zzcgVar = e2;
                zzfzVar = this;
                zzgb zzgbVar = zzfzVar.zzb;
                zzdrVar = zzdv.zzd;
                zzgbVar.zzf = zzdrVar;
                ((fu2) zzfzVar.zzc).P(zzcgVar);
                return fce.a;
            }
        } else {
            c4h.b(obj);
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
                ((fu2) zzfzVar.zzc).P(zzcgVar);
                return fce.a;
            }
            try {
                obj = zzcxVar.zzb(zzfwVar, 100L, 1000L, 2.0d, zzfyVar, zzfzVar);
                k23 k23Var = k23.a;
                if (obj == k23Var) {
                    return k23Var;
                }
            } catch (zzcg e4) {
                e = e4;
                zzcgVar = e;
                zzgb zzgbVar32 = zzfzVar.zzb;
                zzdrVar = zzdv.zzd;
                zzgbVar32.zzf = zzdrVar;
                ((fu2) zzfzVar.zzc).P(zzcgVar);
                return fce.a;
            }
        }
        ((Boolean) obj).getClass();
        return fce.a;
    }
}
