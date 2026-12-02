package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
final class zzbn extends blb implements gu4 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbn(zzbo zzboVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzd = zzboVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, dy2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // gu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        hn7 hn7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        lec lecVar = lec.a;
        zy2 zy2Var = zy2.a;
        try {
            if (i == 0) {
                m3f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                hn7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = hn7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                jn7 jn7Var = (jn7) hn7Var;
                Object d = jn7Var.d(this);
                obj2 = jn7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        m3f.b(obj);
                        return lecVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    m3f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == zy2Var ? lecVar : zy2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (hn7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                m3f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!uu5.a(zzbpVar, zzbp.zza)) {
                return lecVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((jn7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = h4e.a();
            k0e.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != zy2Var) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
                if (((zzhg) obj).zza(zzhkVar2, this) == zy2Var) {
                }
            }
        } finally {
            ((jn7) obj2).f(null);
        }
    }
}
