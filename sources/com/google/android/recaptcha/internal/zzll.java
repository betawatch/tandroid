package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzll extends gyb implements l05 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzll(zzxn zzxnVar, zzly zzlyVar, v03 v03Var) {
        super(2, v03Var);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, v03Var);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (v03) obj2)).invokeSuspend(fsc.a);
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
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        Object cu9Var;
        int i = this.zza;
        r13 r13Var = r13.a;
        if (i == 0) {
            wjf.b(obj);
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
            return r13Var;
        }
        if (i == 1) {
            wjf.b(obj);
            cu9Var = new cu9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null));
            return new du9(cu9Var);
        }
        if (i != 2) {
            wjf.b(obj);
            cu9Var = fsc.a;
            return new du9(cu9Var);
        }
        zzhkVar = (zzhk) this.zzd;
        wjf.b(obj);
        this.zzd = null;
        this.zza = 3;
    }
}
