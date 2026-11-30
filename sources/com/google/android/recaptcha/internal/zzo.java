package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzo extends vjb implements kt4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzo(zzq zzqVar, long j, zzxn zzxnVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.zzb = zzqVar;
        this.zzc = j;
        this.zzd = zzxnVar;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        zzo zzoVar = new zzo(this.zzb, this.zzc, this.zzd, kx2Var);
        zzoVar.zze = obj;
        return zzoVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzo) create((zzgr) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e2f.b(obj);
        if (i == 0) {
            zzn zznVar = new zzn(this.zzb, (zzgr) this.zze, this.zzc, this.zzd, null);
            this.zza = 1;
            Object b = yie.b(zznVar, this);
            gy2 gy2Var = gy2.a;
            if (b == gy2Var) {
                return gy2Var;
            }
        }
        return edc.a;
    }
}
