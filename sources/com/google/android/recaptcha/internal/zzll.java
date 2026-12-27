package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzll extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzll(zzxn zzxnVar, zzly zzlyVar, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, p13Var);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (p13) obj2)).invokeSuspend(rde.a);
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
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        Object ov9Var;
        int i = this.zza;
        l23 l23Var = l23.a;
        if (i == 0) {
            q5h.b(obj);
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
            return l23Var;
        }
        if (i == 1) {
            q5h.b(obj);
            ov9Var = new ov9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null));
            return new pv9(ov9Var);
        }
        if (i != 2) {
            q5h.b(obj);
            ov9Var = rde.a;
            return new pv9(ov9Var);
        }
        zzhkVar = (zzhk) this.zzd;
        q5h.b(obj);
        this.zzd = null;
        this.zza = 3;
    }
}
