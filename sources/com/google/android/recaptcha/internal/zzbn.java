package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzbn extends gyb implements l05 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, v03 v03Var) {
        super(2, v03Var);
        this.zzd = zzboVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        zzbn zzbnVar = new zzbn(this.zzd, v03Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        jw7 jw7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        fsc fscVar = fsc.a;
        r13 r13Var = r13.a;
        try {
            if (i == 0) {
                wjf.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                jw7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = jw7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                lw7 lw7Var = (lw7) jw7Var;
                Object d = lw7Var.d(this);
                obj2 = lw7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        wjf.b(obj);
                        return fscVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    wjf.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == r13Var ? fscVar : r13Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (jw7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                wjf.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!j36.a(zzbpVar, zzbp.zza)) {
                return fscVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((lw7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = cze.a();
            lge.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != r13Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == r13Var) {
                }
            }
        } finally {
            ((lw7) obj2).f(null);
        }
    }
}
