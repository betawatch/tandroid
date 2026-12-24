package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzbn extends i0c implements q15 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, x13 x13Var) {
        super(2, x13Var);
        this.zzd = zzboVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        zzbn zzbnVar = new zzbn(this.zzd, x13Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (x13) obj2)).invokeSuspend(nuc.a);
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
        ux7 ux7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        nuc nucVar = nuc.a;
        t23 t23Var = t23.a;
        try {
            if (i == 0) {
                jmf.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                ux7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = ux7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                wx7 wx7Var = (wx7) ux7Var;
                Object d = wx7Var.d(this);
                obj2 = wx7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        jmf.b(obj);
                        return nucVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    jmf.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == t23Var ? nucVar : t23Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (ux7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                jmf.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!q46.a(zzbpVar, zzbp.zza)) {
                return nucVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((wx7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = q1f.a();
            bje.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != t23Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == t23Var) {
                }
            }
        } finally {
            ((wx7) obj2).f(null);
        }
    }
}
