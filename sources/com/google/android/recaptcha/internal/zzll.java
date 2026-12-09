package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzll extends lob implements tv4 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzll(zzxn zzxnVar, zzly zzlyVar, gz2 gz2Var) {
        super(2, gz2Var);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, gz2Var);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // tv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (gz2) obj2)).invokeSuspend(whc.a);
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
        Object cm9Var;
        int i = this.zza;
        c03 c03Var = c03.a;
        if (i == 0) {
            f7f.b(obj);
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
            return c03Var;
        }
        if (i == 1) {
            f7f.b(obj);
            cm9Var = new cm9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null));
            return new dm9(cm9Var);
        }
        if (i != 2) {
            f7f.b(obj);
            cm9Var = whc.a;
            return new dm9(cm9Var);
        }
        zzhkVar = (zzhk) this.zzd;
        f7f.b(obj);
        this.zzd = null;
        this.zza = 3;
    }
}
