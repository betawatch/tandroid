package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class zzbn extends alb implements hu4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzd = zzboVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, dy2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        hn7 hn7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        jec jecVar = jec.a;
        zy2 zy2Var = zy2.a;
        try {
            if (i == 0) {
                l3f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                hn7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = hn7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                jn7 jn7Var = (jn7) hn7Var;
                Object d = jn7Var.d(this);
                obj2 = jn7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        l3f.b(obj);
                        return jecVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    l3f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == zy2Var ? jecVar : zy2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (hn7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                l3f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!vu5.a(zzbpVar, zzbp.zza)) {
                return jecVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((jn7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = g4e.a();
            j0e.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != zy2Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == zy2Var) {
                }
            }
        } finally {
            ((jn7) obj2).f(null);
        }
    }
}
