package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzbn extends vjb implements kt4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.zzd = zzboVar;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, kx2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        hm7 hm7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        edc edcVar = edc.a;
        gy2 gy2Var = gy2.a;
        try {
            if (i == 0) {
                e2f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                hm7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = hm7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                jm7 jm7Var = (jm7) hm7Var;
                Object d = jm7Var.d(this);
                obj2 = jm7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        e2f.b(obj);
                        return edcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    e2f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == gy2Var ? edcVar : gy2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (hm7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                e2f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!xt5.a(zzbpVar, zzbp.zza)) {
                return edcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((jm7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = x2e.a();
            czd.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != gy2Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == gy2Var) {
                }
            }
        } finally {
            ((jm7) obj2).f(null);
        }
    }
}
