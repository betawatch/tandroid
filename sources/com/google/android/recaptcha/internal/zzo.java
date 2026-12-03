package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
final class zzo extends tlb implements zu4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzo(zzq zzqVar, long j, zzxn zzxnVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzqVar;
        this.zzc = j;
        this.zzd = zzxnVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzo zzoVar = new zzo(this.zzb, this.zzc, this.zzd, wy2Var);
        zzoVar.zze = obj;
        return zzoVar;
    }

    @Override // zu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzo) create((zzgr) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        j4f.b(obj);
        if (i == 0) {
            zzn zznVar = new zzn(this.zzb, (zzgr) this.zze, this.zzc, this.zzd, null);
            this.zza = 1;
            Object b = hle.b(zznVar, this);
            sz2 sz2Var = sz2.a;
            if (b == sz2Var) {
                return sz2Var;
            }
        }
        return ffc.a;
    }
}
