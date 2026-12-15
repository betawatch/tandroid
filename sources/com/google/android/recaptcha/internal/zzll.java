package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
final class zzll extends spb implements ew4 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzll(zzxn zzxnVar, zzly zzlyVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, qz2Var);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // ew4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (qz2) obj2)).invokeSuspend(fjc.a);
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
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        Object xm9Var;
        int i = this.zza;
        m03 m03Var = m03.a;
        if (i == 0) {
            q8f.b(obj);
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
            return m03Var;
        }
        if (i == 1) {
            q8f.b(obj);
            xm9Var = new xm9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null));
            return new zm9(xm9Var);
        }
        if (i != 2) {
            q8f.b(obj);
            xm9Var = fjc.a;
            return new zm9(xm9Var);
        }
        zzhkVar = (zzhk) this.zzd;
        q8f.b(obj);
        this.zzd = null;
        this.zza = 3;
    }
}
