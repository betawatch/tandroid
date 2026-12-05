package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzbn extends hnb implements jv4 {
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

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzbn zzbnVar = new zzbn(this.zzd, wy2Var);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0049, code lost:
    
        if (r6 != r5) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x00a3 A[RETURN] */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        io7 io7Var;
        Object obj2;
        zzbp zzbpVar;
        zzhk zzhkVar2;
        int i = this.zzc;
        vgc vgcVar = vgc.a;
        sz2 sz2Var = sz2.a;
        try {
            if (i == 0) {
                e6f.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                io7Var = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = io7Var;
                this.zzb = zzboVar;
                this.zzc = 1;
                ko7 ko7Var = (ko7) io7Var;
                Object d = ko7Var.d(this);
                obj2 = ko7Var;
            } else {
                if (i != 1) {
                    if (i != 2) {
                        e6f.b(obj);
                        return vgcVar;
                    }
                    zzhkVar2 = (zzhk) this.zze;
                    e6f.b(obj);
                    this.zze = null;
                    this.zzc = 3;
                    return ((zzhg) obj).zza(zzhkVar2, this) == sz2Var ? vgcVar : sz2Var;
                }
                zzboVar = (zzbo) this.zzb;
                Object obj3 = (io7) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                e6f.b(obj);
                zzhkVar = zzhkVar3;
                obj2 = obj3;
            }
            zzbpVar = zzboVar.zzc;
            if (!yv5.a(zzbpVar, zzbp.zza)) {
                return vgcVar;
            }
            zzboVar.zzc = zzbp.zzb;
            ((ko7) obj2).f(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = v6e.a();
            z2e.b(zzbo.zzb(zzboVar2).zzc(), new zzbm(zzhkVar, zzboVar2, null));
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
            ((ko7) obj2).f(null);
        }
    }
}
