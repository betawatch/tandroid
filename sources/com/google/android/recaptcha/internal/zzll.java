package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzll extends ulb implements bv4 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzll(zzxn zzxnVar, zzly zzlyVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, xy2Var);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (xy2) obj2)).invokeSuspend(gfc.a);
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
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        Object rj9Var;
        int i = this.zza;
        tz2 tz2Var = tz2.a;
        if (i == 0) {
            j4f.b(obj);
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
            return tz2Var;
        }
        if (i == 1) {
            j4f.b(obj);
            rj9Var = new rj9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null));
            return new sj9(rj9Var);
        }
        if (i != 2) {
            j4f.b(obj);
            rj9Var = gfc.a;
            return new sj9(rj9Var);
        }
        zzhkVar = (zzhk) this.zzd;
        j4f.b(obj);
        this.zzd = null;
        this.zza = 3;
    }
}
