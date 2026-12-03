package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
final class zzlw extends tlb implements zu4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ zzgr zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlw(zzly zzlyVar, zzgr zzgrVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzc = zzlyVar;
        this.zzd = zzgrVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzlw(this.zzc, this.zzd, wy2Var);
    }

    @Override // zu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlw) create((rz2) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x003b, code lost:
    
        if (b7f.a(20000, r12, r11) != r3) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006d, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0027, code lost:
    
        if (r12.zzw(r11) != r3) goto L14;
     */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = this.zzb;
        sz2 sz2Var = sz2.a;
        try {
            if (i == 0) {
                j4f.b(obj);
                zzly zzlyVar = this.zzc;
                this.zzb = 1;
            } else {
                if (i != 1) {
                    if (i == 2) {
                        j4f.b(obj);
                        return ffc.a;
                    }
                    zzcg zzcgVar = (zzcg) this.zza;
                    j4f.b(obj);
                    throw zzcgVar;
                }
                j4f.b(obj);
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
            if (zzn.zzc(zzmcVar, this) != sz2Var) {
                throw zza;
            }
        }
    }
}
