package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzbn extends lqb implements lx4 {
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

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, wy2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        rr7 rr7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        a8f a8fVar = a8f.a;
        sz2 sz2Var = sz2.a;
        try {
            if (i == 0) {
                wzh.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                rr7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = rr7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                tr7 tr7Var = (tr7) rr7Var;
                Object d = tr7Var.d(this);
                obj2 = tr7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        wzh.b(obj);
                        return a8fVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    wzh.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == sz2Var ? a8fVar : sz2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (rr7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                wzh.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!vy5.a(zzbpVar, zzbp.zza)) {
                return a8fVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((tr7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = agh.a();
            uwg.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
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
            ((tr7) obj2).f(null);
        }
    }
}
