package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class zzlu extends alb implements hu4 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlu(zzly zzlyVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzb = zzlyVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        zzlu zzluVar = new zzlu(this.zzb, dy2Var);
        zzluVar.zzc = obj;
        return zzluVar;
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlu) create((zzhk) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
    
        if (r9.zzc(r0, r8) != r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0058, code lost:
    
        r8 = r8.zzb;
        r8.zza = g4e.a();
        r9 = r8.zzD();
        j0e.b(r9.zza(), new com.google.android.recaptcha.internal.zzlt(r5, r8, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0071, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0011, code lost:
    
        if (r0 != 1) goto L15;
     */
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        int i = this.zza;
        jec jecVar = jec.a;
        zy2 zy2Var = zy2.a;
        if (i == 0) {
            l3f.b(obj);
            zzhk zzhkVar2 = (zzhk) this.zzc;
            zzdj zzn = this.zzb.zzn();
            zzmc[] zzmcVarArr = {zzmc.zzd, zzmc.zzc, zzmc.zzb};
            this.zzc = zzhkVar2;
            this.zza = 1;
            Object zzb = zzn.zzb(zzmcVarArr, this);
            if (zzb != zy2Var) {
                zzhkVar = zzhkVar2;
                obj = zzb;
            }
            return zy2Var;
        }
        zzhkVar = (zzhk) this.zzc;
        l3f.b(obj);
        if (((Boolean) obj).booleanValue()) {
            return jecVar;
        }
        zzdj zzn2 = this.zzb.zzn();
        zzmc zzmcVar = zzmc.zzb;
        this.zzc = zzhkVar;
        this.zza = 2;
    }
}
