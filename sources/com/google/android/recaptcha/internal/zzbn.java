package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzbn extends oib implements ft4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.zzd = zzboVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, ix2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        fl7 fl7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        xbc xbcVar = xbc.a;
        ey2 ey2Var = ey2.a;
        try {
            if (i == 0) {
                k0f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                fl7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = fl7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                hl7 hl7Var = (hl7) fl7Var;
                Object d = hl7Var.d(this);
                obj2 = hl7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        k0f.b(obj);
                        return xbcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    k0f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == ey2Var ? xbcVar : ey2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (fl7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                k0f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!us5.a(zzbpVar, zzbp.zza)) {
                return xbcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((hl7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = uzd.a();
            cxd.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != ey2Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == ey2Var) {
                }
            }
        } finally {
            ((hl7) obj2).f(null);
        }
    }
}
