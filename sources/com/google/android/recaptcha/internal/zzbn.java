package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzbn extends pnb implements ov4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.zzd = zzboVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, bz2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        oo7 oo7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        chc chcVar = chc.a;
        xz2 xz2Var = xz2.a;
        try {
            if (i == 0) {
                i6f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                oo7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = oo7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                qo7 qo7Var = (qo7) oo7Var;
                Object d = qo7Var.d(this);
                obj2 = qo7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        i6f.b(obj);
                        return chcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    i6f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == xz2Var ? chcVar : xz2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (oo7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                i6f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!dw5.a(zzbpVar, zzbp.zza)) {
                return chcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((qo7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = a7e.a();
            e3e.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != xz2Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == xz2Var) {
                }
            }
        } finally {
            ((qo7) obj2).f(null);
        }
    }
}
