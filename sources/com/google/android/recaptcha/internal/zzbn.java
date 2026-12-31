package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzbn extends ajb implements vu4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzd = zzboVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, hx2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        mn7 mn7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        fgf fgfVar = fgf.a;
        dy2 dy2Var = dy2.a;
        try {
            if (i == 0) {
                x7i.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                mn7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = mn7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                on7 on7Var = (on7) mn7Var;
                Object d = on7Var.d(this);
                obj2 = on7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        x7i.b(obj);
                        return fgfVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    x7i.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == dy2Var ? fgfVar : dy2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (mn7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                x7i.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!lv5.a(zzbpVar, zzbp.zza)) {
                return fgfVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((on7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = eph.a();
            w4h.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != dy2Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == dy2Var) {
                }
            }
        } finally {
            ((on7) obj2).f(null);
        }
    }
}
