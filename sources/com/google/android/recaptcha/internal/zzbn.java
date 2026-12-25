package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzbn extends bzb implements o15 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, v13 v13Var) {
        super(2, v13Var);
        this.zzd = zzboVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzbn zzbnVar = new zzbn(this.zzd, v13Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        gx7 gx7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        etc etcVar = etc.a;
        r23 r23Var = r23.a;
        try {
            if (i == 0) {
                blf.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                gx7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = gx7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                ix7 ix7Var = (ix7) gx7Var;
                Object d = ix7Var.d(this);
                obj2 = ix7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        blf.b(obj);
                        return etcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    blf.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == r23Var ? etcVar : r23Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (gx7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                blf.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!n46.a(zzbpVar, zzbp.zza)) {
                return etcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((ix7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = m0f.a();
            the.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != r23Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == r23Var) {
                }
            }
        } finally {
            ((ix7) obj2).f(null);
        }
    }
}
