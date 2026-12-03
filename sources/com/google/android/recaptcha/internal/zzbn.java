package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzbn extends ulb implements bv4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzd = zzboVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, xy2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        xn7 xn7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        gfc gfcVar = gfc.a;
        tz2 tz2Var = tz2.a;
        try {
            if (i == 0) {
                j4f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                xn7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = xn7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                zn7 zn7Var = (zn7) xn7Var;
                Object d = zn7Var.d(this);
                obj2 = zn7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        j4f.b(obj);
                        return gfcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    j4f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == tz2Var ? gfcVar : tz2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (xn7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                j4f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!qv5.a(zzbpVar, zzbp.zza)) {
                return gfcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((zn7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = f5e.a();
            j1e.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != tz2Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == tz2Var) {
                }
            }
        } finally {
            ((zn7) obj2).f(null);
        }
    }
}
