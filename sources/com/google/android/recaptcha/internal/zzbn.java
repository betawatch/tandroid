package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
final class zzbn extends spb implements ew4 {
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

    @Override // ew4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (qz2) obj2)).invokeSuspend(fjc.a);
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
        eq7 eq7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        fjc fjcVar = fjc.a;
        m03 m03Var = m03.a;
        try {
            if (i == 0) {
                q8f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                eq7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = eq7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                gq7 gq7Var = (gq7) eq7Var;
                Object d = gq7Var.d(this);
                obj2 = gq7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        q8f.b(obj);
                        return fjcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    q8f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == m03Var ? fjcVar : m03Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (eq7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                q8f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!by5.a(zzbpVar, zzbp.zza)) {
                return fjcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((gq7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = k9e.a();
            i5e.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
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
            ((gq7) obj2).f(null);
        }
    }
}
