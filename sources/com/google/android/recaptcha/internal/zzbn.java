package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzbn extends b0c implements k15 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, p13 p13Var) {
        super(2, p13Var);
        this.zzd = zzboVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzbn zzbnVar = new zzbn(this.zzd, p13Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (p13) obj2)).invokeSuspend(rde.a);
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
        qx7 qx7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        rde rdeVar = rde.a;
        l23 l23Var = l23.a;
        try {
            if (i == 0) {
                q5h.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                qx7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = qx7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                sx7 sx7Var = (sx7) qx7Var;
                Object d = sx7Var.d(this);
                obj2 = sx7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        q5h.b(obj);
                        return rdeVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    q5h.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == l23Var ? rdeVar : l23Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (qx7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                q5h.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!i46.a(zzbpVar, zzbp.zza)) {
                return rdeVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((sx7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = blg.a();
            i2g.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != l23Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == l23Var) {
                }
            }
        } finally {
            ((sx7) obj2).f(null);
        }
    }
}
