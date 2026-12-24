package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
final class zzgd extends lsb implements ow4 {
    Object zza;
    double zzb;
    int zzc;
    final /* synthetic */ zzge zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgd(zzge zzgeVar, long j, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzd = zzgeVar;
        this.zze = j;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        zzgd zzgdVar = new zzgd(this.zzd, this.zze, nz2Var);
        zzgdVar.zzf = obj;
        return zzgdVar;
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgd) create((zzhk) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00bb, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r14).zza(r0, r13) != r6) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00ae, code lost:
    
        if (r14 == r6) goto L35;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzdr zzdrVar;
        zzhk zzhkVar;
        zzdv zzdvVar;
        zzds zzdsVar;
        zzdv zzdvVar2;
        zzdr zzdrVar2;
        zzdt zzdtVar;
        zzfp zzfpVar;
        double d;
        zzhk zzhkVar2;
        zzhk zzhkVar3;
        double d2;
        zzfp zzfpVar2;
        zzds zzdsVar2;
        int i = this.zzc;
        emc emcVar = emc.a;
        j03 j03Var = j03.a;
        try {
            if (i == 0) {
                jcf.b(obj);
                zzhkVar = (zzhk) this.zzf;
                zzge zzgeVar = this.zzd;
                zzdvVar = zzgeVar.zzb;
                zzdsVar = zzdv.zzb;
                if (!ry5.a(zzdvVar, zzdsVar)) {
                    zzdvVar2 = zzgeVar.zzb;
                    zzdrVar2 = zzdv.zzd;
                    if (!ry5.a(zzdvVar2, zzdrVar2)) {
                        zzdtVar = zzdv.zzc;
                        zzgeVar.zzb = zzdtVar;
                        double d3 = this.zze;
                        zzfpVar = zzgeVar.zza;
                        double d4 = 0.6d * d3;
                        this.zzf = zzhkVar;
                        this.zza = zzhkVar;
                        d = d3 * 0.4d;
                        this.zzb = d;
                        this.zzc = 1;
                        obj = zzfpVar.zzp((long) d4, this);
                        if (obj != j03Var) {
                            zzhkVar2 = zzhkVar;
                        }
                        return j03Var;
                    }
                }
                return emcVar;
            }
            if (i == 1) {
                d = this.zzb;
                zzhkVar = (zzhk) this.zza;
                zzhkVar2 = (zzhk) this.zzf;
                jcf.b(obj);
            } else if (i == 2) {
                d2 = this.zzb;
                zzhkVar3 = (zzhk) this.zzf;
                jcf.b(obj);
                zzxn zzxnVar = (zzxn) obj;
                zzge zzgeVar2 = this.zzd;
                zzgeVar2.zzc = zzxnVar;
                zzfpVar2 = zzgeVar2.zza;
                this.zzf = zzhkVar3;
                this.zzc = 3;
                obj = zzfpVar2.zzn(zzxnVar, (long) d2, this);
            } else {
                if (i != 3) {
                    jcf.b(obj);
                    zzge zzgeVar3 = this.zzd;
                    zzdsVar2 = zzdv.zzb;
                    zzgeVar3.zzb = zzdsVar2;
                    return emcVar;
                }
                zzhkVar3 = (zzhk) this.zzf;
                jcf.b(obj);
                this.zzf = null;
                this.zzc = 4;
            }
            this.zzf = zzhkVar2;
            this.zza = null;
            this.zzb = d;
            this.zzc = 2;
            obj = ((zzhf) obj).zza(zzhkVar, this);
            if (obj != j03Var) {
                zzhkVar3 = zzhkVar2;
                d2 = d;
                zzxn zzxnVar2 = (zzxn) obj;
                zzge zzgeVar22 = this.zzd;
                zzgeVar22.zzc = zzxnVar2;
                zzfpVar2 = zzgeVar22.zza;
                this.zzf = zzhkVar3;
                this.zzc = 3;
                obj = zzfpVar2.zzn(zzxnVar2, (long) d2, this);
            }
            return j03Var;
        } catch (zzcg e) {
            zzge zzgeVar4 = this.zzd;
            zzdrVar = zzdv.zzd;
            zzgeVar4.zzb = zzdrVar;
            throw e;
        }
    }
}
