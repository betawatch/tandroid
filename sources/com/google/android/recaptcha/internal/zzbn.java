package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
final class zzbn extends tlb implements zu4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzd = zzboVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, wy2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // zu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        wn7 wn7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        ffc ffcVar = ffc.a;
        sz2 sz2Var = sz2.a;
        try {
            if (i == 0) {
                j4f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                wn7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = wn7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                yn7 yn7Var = (yn7) wn7Var;
                Object d = yn7Var.d(this);
                obj2 = yn7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        j4f.b(obj);
                        return ffcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    j4f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == sz2Var ? ffcVar : sz2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (wn7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                j4f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!ov5.a(zzbpVar, zzbp.zza)) {
                return ffcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((yn7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = f5e.a();
            j1e.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != sz2Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == sz2Var) {
                }
            }
        } finally {
            ((yn7) obj2).f(null);
        }
    }
}
