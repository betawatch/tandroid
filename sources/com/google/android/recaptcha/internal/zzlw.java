package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzlw extends hob implements rv4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ zzgr zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlw(zzly zzlyVar, zzgr zzgrVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzc = zzlyVar;
        this.zzd = zzgrVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new zzlw(this.zzc, this.zzd, dz2Var);
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlw) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (m9f.a(20000, r12, r11) != r3) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006d, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
    
        if (r12.zzw(r11) != r3) goto L14;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = this.zzb;
        zz2 zz2Var = zz2.a;
        try {
            if (i == 0) {
                w6f.b(obj);
                zzly zzlyVar = this.zzc;
                this.zzb = 1;
            } else {
                if (i != 1) {
                    if (i == 2) {
                        w6f.b(obj);
                        return mhc.a;
                    }
                    zzcg zzcgVar = (zzcg) this.zza;
                    w6f.b(obj);
                    throw zzcgVar;
                }
                w6f.b(obj);
            }
            zzlv zzlvVar = new zzlv(this.zzc, this.zzd, null);
            this.zzb = 2;
        } catch (Exception e) {
            e.getMessage();
            zzcg zza = zzh.zza(e, new zzcg(zzce.zzb, zzcd.zzV, e.getMessage(), null, 8, null));
            zzdj zzn = this.zzc.zzn();
            zzmc zzmcVar = zzmc.zza;
            this.zza = zza;
            this.zzb = 3;
            if (zzn.zzc(zzmcVar, this) != zz2Var) {
                throw zza;
            }
        }
    }
}
