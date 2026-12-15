package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
final class zzbn extends zpb implements gw4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzd = zzboVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, qz2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // gw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (qz2) obj2)).invokeSuspend(mjc.a);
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
        hq7 hq7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        mjc mjcVar = mjc.a;
        m03 m03Var = m03.a;
        try {
            if (i == 0) {
                a9f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                hq7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = hq7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                jq7 jq7Var = (jq7) hq7Var;
                Object d = jq7Var.d(this);
                obj2 = jq7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        a9f.b(obj);
                        return mjcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    a9f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == m03Var ? mjcVar : m03Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (hq7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                a9f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!dy5.a(zzbpVar, zzbp.zza)) {
                return mjcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((jq7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = u9e.a();
            s5e.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != m03Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == m03Var) {
                }
            }
        } finally {
            ((jq7) obj2).f(null);
        }
    }
}
