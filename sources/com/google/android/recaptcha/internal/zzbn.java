package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzbn extends hob implements rv4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzd = zzboVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, dz2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        ip7 ip7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        mhc mhcVar = mhc.a;
        zz2 zz2Var = zz2.a;
        try {
            if (i == 0) {
                w6f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                ip7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = ip7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                kp7 kp7Var = (kp7) ip7Var;
                Object d = kp7Var.d(this);
                obj2 = kp7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        w6f.b(obj);
                        return mhcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    w6f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == zz2Var ? mhcVar : zz2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (ip7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                w6f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!fx5.a(zzbpVar, zzbp.zza)) {
                return mhcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((kp7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = m7e.a();
            q3e.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != zz2Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == zz2Var) {
                }
            }
        } finally {
            ((kp7) obj2).f(null);
        }
    }
}
