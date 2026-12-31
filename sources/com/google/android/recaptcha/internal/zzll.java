package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzll extends ajb implements vu4 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzll(zzxn zzxnVar, zzly zzlyVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, hx2Var);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (hx2) obj2)).invokeSuspend(fgf.a);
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
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        Object oi9Var;
        int i = this.zza;
        dy2 dy2Var = dy2.a;
        if (i == 0) {
            x7i.b(obj);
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
            return dy2Var;
        }
        if (i == 1) {
            x7i.b(obj);
            oi9Var = new oi9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null));
            return new pi9(oi9Var);
        }
        if (i != 2) {
            x7i.b(obj);
            oi9Var = fgf.a;
            return new pi9(oi9Var);
        }
        zzhkVar = (zzhk) this.zzd;
        x7i.b(obj);
        this.zzd = null;
        this.zza = 3;
    }
}
