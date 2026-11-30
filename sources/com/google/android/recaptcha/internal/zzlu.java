package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzlu extends vjb implements kt4 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlu(zzly zzlyVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.zzb = zzlyVar;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        zzlu zzluVar = new zzlu(this.zzb, kx2Var);
        zzluVar.zzc = obj;
        return zzluVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlu) create((zzhk) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
    
        if (r9.zzc(r0, r8) != r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0058, code lost:
    
        r8 = r8.zzb;
        r8.zza = x2e.a();
        r9 = r8.zzD();
        czd.b(r9.zza(), new com.google.android.recaptcha.internal.zzlt(r5, r8, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0071, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0011, code lost:
    
        if (r0 != 1) goto L15;
     */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        int i = this.zza;
        edc edcVar = edc.a;
        gy2 gy2Var = gy2.a;
        if (i == 0) {
            e2f.b(obj);
            zzhk zzhkVar2 = (zzhk) this.zzc;
            zzdj zzn = this.zzb.zzn();
            zzmc[] zzmcVarArr = {zzmc.zzd, zzmc.zzc, zzmc.zzb};
            this.zzc = zzhkVar2;
            this.zza = 1;
            Object zzb = zzn.zzb(zzmcVarArr, this);
            if (zzb != gy2Var) {
                zzhkVar = zzhkVar2;
                obj = zzb;
            }
            return gy2Var;
        }
        zzhkVar = (zzhk) this.zzc;
        e2f.b(obj);
        if (((Boolean) obj).booleanValue()) {
            return edcVar;
        }
        zzdj zzn2 = this.zzb.zzn();
        zzmc zzmcVar = zzmc.zzb;
        this.zzc = zzhkVar;
        this.zza = 2;
    }
}
