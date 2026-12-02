package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
final class zzbn extends ulb implements av4 {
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

    @Override // av4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (wy2) obj2)).invokeSuspend(gfc.a);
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
        xn7 xn7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        gfc gfcVar = gfc.a;
        sz2 sz2Var = sz2.a;
        try {
            if (i == 0) {
                k4f.b(obj);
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
                        k4f.b(obj);
                        return gfcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    k4f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == sz2Var ? gfcVar : sz2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (xn7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                k4f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!pv5.a(zzbpVar, zzbp.zza)) {
                return gfcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((zn7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = g5e.a();
            k1e.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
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
            ((zn7) obj2).f(null);
        }
    }
}
