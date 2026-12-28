package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzbn extends dob implements kx4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzd = zzboVar;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, uy2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // kx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (uy2) obj2)).invokeSuspend(j4f.a);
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
        mq7 mq7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        j4f j4fVar = j4f.a;
        qz2 qz2Var = qz2.a;
        try {
            if (i == 0) {
                gwh.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                mq7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = mq7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                oq7 oq7Var = (oq7) mq7Var;
                Object d = oq7Var.d(this);
                obj2 = oq7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        gwh.b(obj);
                        return j4fVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    gwh.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == qz2Var ? j4fVar : qz2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (mq7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                gwh.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!uy5.a(zzbpVar, zzbp.zza)) {
                return j4fVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((oq7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = mch.a();
            atg.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != qz2Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == qz2Var) {
                }
            }
        } finally {
            ((oq7) obj2).f(null);
        }
    }
}
