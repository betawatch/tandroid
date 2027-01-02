package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzbn extends sdb implements bt4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzd = zzboVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, iw2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        xk7 xk7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        egf egfVar = egf.a;
        dx2 dx2Var = dx2.a;
        try {
            if (i == 0) {
                d8i.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                xk7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = xk7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                zk7 zk7Var = (zk7) xk7Var;
                Object d = zk7Var.d(this);
                obj2 = zk7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        d8i.b(obj);
                        return egfVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    d8i.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == dx2Var ? egfVar : dx2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (xk7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                d8i.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!mt5.a(zzbpVar, zzbp.zza)) {
                return egfVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((zk7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = yoh.a();
            v4h.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != dx2Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == dx2Var) {
                }
            }
        } finally {
            ((zk7) obj2).f(null);
        }
    }
}
