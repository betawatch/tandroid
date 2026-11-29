package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzbn extends yib implements kt4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzd = zzboVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, fy2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        am7 am7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        icc iccVar = icc.a;
        bz2 bz2Var = bz2.a;
        try {
            if (i == 0) {
                w0f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                am7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = am7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                cm7 cm7Var = (cm7) am7Var;
                Object d = cm7Var.d(this);
                obj2 = cm7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        w0f.b(obj);
                        return iccVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    w0f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == bz2Var ? iccVar : bz2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (am7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                w0f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!pt5.a(zzbpVar, zzbp.zza)) {
                return iccVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((cm7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = z0e.a();
            vxd.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != bz2Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == bz2Var) {
                }
            }
        } finally {
            ((cm7) obj2).f(null);
        }
    }
}
