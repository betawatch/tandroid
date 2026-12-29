package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzlu extends lqb implements lx4 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlu(zzly zzlyVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzlyVar;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzlu zzluVar = new zzlu(this.zzb, wy2Var);
        zzluVar.zzc = obj;
        return zzluVar;
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlu) create((zzhk) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
    
        if (r9.zzc(r0, r8) != r4) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0058, code lost:
    
        r8 = r8.zzb;
        r8.zza = agh.a();
        r9 = r8.zzD();
        uwg.b(r9.zza(), new com.google.android.recaptcha.internal.zzlt(r5, r8, null));
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0071, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0011, code lost:
    
        if (r0 != 1) goto L15;
     */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        int i = this.zza;
        a8f a8fVar = a8f.a;
        sz2 sz2Var = sz2.a;
        if (i == 0) {
            wzh.b(obj);
            zzhk zzhkVar2 = (zzhk) this.zzc;
            zzdj zzn = this.zzb.zzn();
            zzmc[] zzmcVarArr = {zzmc.zzd, zzmc.zzc, zzmc.zzb};
            this.zzc = zzhkVar2;
            this.zza = 1;
            Object zzb = zzn.zzb(zzmcVarArr, this);
            if (zzb != sz2Var) {
                zzhkVar = zzhkVar2;
                obj = zzb;
            }
            return sz2Var;
        }
        zzhkVar = (zzhk) this.zzc;
        wzh.b(obj);
        if (((Boolean) obj).booleanValue()) {
            return a8fVar;
        }
        zzdj zzn2 = this.zzb.zzn();
        zzmc zzmcVar = zzmc.zzb;
        this.zzc = zzhkVar;
        this.zza = 2;
    }
}
