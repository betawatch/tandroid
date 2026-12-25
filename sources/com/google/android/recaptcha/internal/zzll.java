package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzll extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzll(zzxn zzxnVar, zzly zzlyVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, v13Var);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (v13) obj2)).invokeSuspend(etc.a);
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
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        Object tu9Var;
        int i = this.zza;
        r23 r23Var = r23.a;
        if (i == 0) {
            blf.b(obj);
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
            return r23Var;
        }
        if (i == 1) {
            blf.b(obj);
            tu9Var = new tu9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null));
            return new uu9(tu9Var);
        }
        if (i != 2) {
            blf.b(obj);
            tu9Var = etc.a;
            return new uu9(tu9Var);
        }
        zzhkVar = (zzhk) this.zzd;
        blf.b(obj);
        this.zzd = null;
        this.zza = 3;
    }
}
