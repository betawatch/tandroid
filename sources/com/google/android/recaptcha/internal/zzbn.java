package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
final class zzbn extends lsb implements ow4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzd = zzboVar;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, nz2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (nz2) obj2)).invokeSuspend(emc.a);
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
        mr7 mr7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        emc emcVar = emc.a;
        j03 j03Var = j03.a;
        try {
            if (i == 0) {
                icf.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                mr7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = mr7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                or7 or7Var = (or7) mr7Var;
                Object d = or7Var.d(this);
                obj2 = or7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        icf.b(obj);
                        return emcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    icf.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == j03Var ? emcVar : j03Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (mr7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                icf.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!ry5.a(zzbpVar, zzbp.zza)) {
                return emcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((or7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = uce.a();
            y8e.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != j03Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == j03Var) {
                }
            }
        } finally {
            ((or7) obj2).f(null);
        }
    }
}
