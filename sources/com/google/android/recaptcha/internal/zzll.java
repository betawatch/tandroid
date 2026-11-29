package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzll extends yib implements kt4 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzll(zzxn zzxnVar, zzly zzlyVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, fy2Var);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0053, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r12).zza(r0, r11) != r3) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0045, code lost:
    
        if (r12 != r3) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0066, code lost:
    
        if (r12.zzc(r0, r11) != r3) goto L22;
     */
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        Object ah9Var;
        int i = this.zza;
        bz2 bz2Var = bz2.a;
        if (i == 0) {
            w0f.b(obj);
            zzhkVar = (zzhk) this.zzd;
            zzxn zzxnVar = this.zzb;
            if (zzxnVar.zzV() && zzxnVar.zzT() && zzxnVar.zzS()) {
                zzly zzlyVar = this.zzc;
                zzlyVar.zze = zzxnVar;
                this.zzd = zzhkVar;
                this.zza = 2;
                obj = zzly.zzu(zzlyVar, this);
            } else {
                zzdj zzn = this.zzc.zzn();
                zzmc zzmcVar = zzmc.zzd;
                this.zza = 1;
            }
            return bz2Var;
        }
        if (i == 1) {
            w0f.b(obj);
            ah9Var = new ah9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null));
            return new bh9(ah9Var);
        }
        if (i != 2) {
            w0f.b(obj);
            ah9Var = icc.a;
            return new bh9(ah9Var);
        }
        zzhkVar = (zzhk) this.zzd;
        w0f.b(obj);
        this.zzd = null;
        this.zza = 3;
    }
}
