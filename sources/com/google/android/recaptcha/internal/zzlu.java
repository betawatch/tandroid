package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzlu extends ajb implements vu4 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlu(zzly zzlyVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzb = zzlyVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        zzlu zzluVar = new zzlu(this.zzb, hx2Var);
        zzluVar.zzc = obj;
        return zzluVar;
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlu) create((zzhk) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
    
        if (r9.zzc(r0, r8) != r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0058, code lost:
    
        r8 = r8.zzb;
        r8.zza = eph.a();
        r9 = r8.zzD();
        w4h.b(r9.zza(), new com.google.android.recaptcha.internal.zzlt(r5, r8, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0071, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0011, code lost:
    
        if (r0 != 1) goto L15;
     */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        int i = this.zza;
        fgf fgfVar = fgf.a;
        dy2 dy2Var = dy2.a;
        if (i == 0) {
            x7i.b(obj);
            zzhk zzhkVar2 = (zzhk) this.zzc;
            zzdj zzn = this.zzb.zzn();
            zzmc[] zzmcVarArr = {zzmc.zzd, zzmc.zzc, zzmc.zzb};
            this.zzc = zzhkVar2;
            this.zza = 1;
            Object zzb = zzn.zzb(zzmcVarArr, this);
            if (zzb != dy2Var) {
                zzhkVar = zzhkVar2;
                obj = zzb;
            }
            return dy2Var;
        }
        zzhkVar = (zzhk) this.zzc;
        x7i.b(obj);
        if (((Boolean) obj).booleanValue()) {
            return fgfVar;
        }
        zzdj zzn2 = this.zzb.zzn();
        zzmc zzmcVar = zzmc.zzb;
        this.zzc = zzhkVar;
        this.zza = 2;
    }
}
