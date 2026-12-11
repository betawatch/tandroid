package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzll extends hob implements rv4 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzll(zzxn zzxnVar, zzly zzlyVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, dz2Var);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (dz2) obj2)).invokeSuspend(mhc.a);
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
        Object ul9Var;
        int i = this.zza;
        zz2 zz2Var = zz2.a;
        if (i == 0) {
            w6f.b(obj);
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
            return zz2Var;
        }
        if (i == 1) {
            w6f.b(obj);
            ul9Var = new ul9(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null));
            return new vl9(ul9Var);
        }
        if (i != 2) {
            w6f.b(obj);
            ul9Var = mhc.a;
            return new vl9(ul9Var);
        }
        zzhkVar = (zzhk) this.zzd;
        w6f.b(obj);
        this.zzd = null;
        this.zza = 3;
    }
}
