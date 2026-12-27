package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzbn extends uyb implements j15 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, o13 o13Var) {
        super(2, o13Var);
        this.zzd = zzboVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        zzbn zzbnVar = new zzbn(this.zzd, o13Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        cx7 cx7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        fce fceVar = fce.a;
        k23 k23Var = k23.a;
        try {
            if (i == 0) {
                c4h.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                cx7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = cx7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                ex7 ex7Var = (ex7) cx7Var;
                Object d = ex7Var.d(this);
                obj2 = ex7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        c4h.b(obj);
                        return fceVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    c4h.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == k23Var ? fceVar : k23Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (cx7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                c4h.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!g46.a(zzbpVar, zzbp.zza)) {
                return fceVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((ex7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = sjg.a();
            z0g.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != k23Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == k23Var) {
                }
            }
        } finally {
            ((ex7) obj2).f(null);
        }
    }
}
