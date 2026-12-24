package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
final class zzll extends lsb implements ow4 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzll(zzxn zzxnVar, zzly zzlyVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, nz2Var);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (nz2) obj2)).invokeSuspend(emc.a);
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
        Object ap9Var;
        int i = this.zza;
        j03 j03Var = j03.a;
        if (i == 0) {
            icf.b(obj);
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
            return j03Var;
        }
        if (i == 1) {
            icf.b(obj);
            ap9Var = new ap9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null));
            return new bp9(ap9Var);
        }
        if (i != 2) {
            icf.b(obj);
            ap9Var = emc.a;
            return new bp9(ap9Var);
        }
        zzhkVar = (zzhk) this.zzd;
        icf.b(obj);
        this.zzd = null;
        this.zza = 3;
    }
}
