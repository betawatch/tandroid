package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzo extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzo(zzq zzqVar, long j, zzxn zzxnVar, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzqVar;
        this.zzc = j;
        this.zzd = zzxnVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        zzo zzoVar = new zzo(this.zzb, this.zzc, this.zzd, o13Var);
        zzoVar.zze = obj;
        return zzoVar;
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzo) create((zzgr) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c4h.b(obj);
        if (i == 0) {
            zzn zznVar = new zzn(this.zzb, (zzgr) this.zze, this.zzc, this.zzd, null);
            this.zza = 1;
            Object b = amg.b(zznVar, this);
            k23 k23Var = k23.a;
            if (b == k23Var) {
                return k23Var;
            }
        }
        return fce.a;
    }
}
