package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzll extends i0c implements q15 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzll(zzxn zzxnVar, zzly zzlyVar, x13 x13Var) {
        super(2, x13Var);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, x13Var);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (x13) obj2)).invokeSuspend(nuc.a);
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
        Object tv9Var;
        int i = this.zza;
        t23 t23Var = t23.a;
        if (i == 0) {
            jmf.b(obj);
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
            return t23Var;
        }
        if (i == 1) {
            jmf.b(obj);
            tv9Var = new tv9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null));
            return new uv9(tv9Var);
        }
        if (i != 2) {
            jmf.b(obj);
            tv9Var = nuc.a;
            return new uv9(tv9Var);
        }
        zzhkVar = (zzhk) this.zzd;
        jmf.b(obj);
        this.zzd = null;
        this.zza = 3;
    }
}
