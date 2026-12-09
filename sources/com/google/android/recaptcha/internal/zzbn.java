package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzbn extends lob implements tv4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, gz2 gz2Var) {
        super(2, gz2Var);
        this.zzd = zzboVar;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, gz2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // tv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (gz2) obj2)).invokeSuspend(whc.a);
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
        vp7 vp7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        whc whcVar = whc.a;
        c03 c03Var = c03.a;
        try {
            if (i == 0) {
                f7f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                vp7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = vp7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                xp7 xp7Var = (xp7) vp7Var;
                Object d = xp7Var.d(this);
                obj2 = xp7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        f7f.b(obj);
                        return whcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    f7f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == c03Var ? whcVar : c03Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (vp7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                f7f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!hx5.a(zzbpVar, zzbp.zza)) {
                return whcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((xp7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = t7e.a();
            x3e.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != c03Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == c03Var) {
                }
            }
        } finally {
            ((xp7) obj2).f(null);
        }
    }
}
