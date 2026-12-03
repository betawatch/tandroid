package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzfz extends ulb implements bv4 {
    int zza;
    final /* synthetic */ zzgb zzb;
    final /* synthetic */ lr2 zzc;
    final /* synthetic */ zzhk zzd;
    final /* synthetic */ long zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfz(zzgb zzgbVar, lr2 lr2Var, zzhk zzhkVar, long j, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = zzgbVar;
        this.zzc = lr2Var;
        this.zzd = zzhkVar;
        this.zze = j;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzfz(this.zzb, this.zzc, this.zzd, this.zze, xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfz) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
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
                j4f.b(obj);
                zzfzVar = this;
            } catch (zzcg e2) {
                zzcgVar = e2;
                zzfzVar = this;
                zzgb zzgbVar = zzfzVar.zzb;
                zzdrVar = zzdv.zzd;
                zzgbVar.zzf = zzdrVar;
                ((mr2) zzfzVar.zzc).P(zzcgVar);
                return gfc.a;
            }
        } else {
            j4f.b(obj);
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
                ((mr2) zzfzVar.zzc).P(zzcgVar);
                return gfc.a;
            }
            try {
                obj = zzcxVar.zzb(zzfwVar, 100L, 1000L, 2.0d, zzfyVar, zzfzVar);
                tz2 tz2Var = tz2.a;
                if (obj == tz2Var) {
                    return tz2Var;
                }
            } catch (zzcg e4) {
                e = e4;
                zzcgVar = e;
                zzgb zzgbVar32 = zzfzVar.zzb;
                zzdrVar = zzdv.zzd;
                zzgbVar32.zzf = zzdrVar;
                ((mr2) zzfzVar.zzc).P(zzcgVar);
                return gfc.a;
            }
        }
        ((Boolean) obj).getClass();
        return gfc.a;
    }
}
