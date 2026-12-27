package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzll extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzll(zzxn zzxnVar, zzly zzlyVar, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, o13Var);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (o13) obj2)).invokeSuspend(fce.a);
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
        Object pu9Var;
        int i = this.zza;
        k23 k23Var = k23.a;
        if (i == 0) {
            c4h.b(obj);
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
            return k23Var;
        }
        if (i == 1) {
            c4h.b(obj);
            pu9Var = new pu9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null));
            return new qu9(pu9Var);
        }
        if (i != 2) {
            c4h.b(obj);
            pu9Var = fce.a;
            return new qu9(pu9Var);
        }
        zzhkVar = (zzhk) this.zzd;
        c4h.b(obj);
        this.zzd = null;
        this.zza = 3;
    }
}
