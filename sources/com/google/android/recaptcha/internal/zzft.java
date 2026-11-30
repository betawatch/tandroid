package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzft extends vjb implements ws4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, kx2 kx2Var) {
        super(1, kx2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // qf0
    public final kx2 create(kx2 kx2Var) {
        return new zzft(this.zzb, this.zzc, kx2Var);
    }

    @Override // ws4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((kx2) obj)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e2f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = x4f.a(j, zzfsVar, this);
            gy2 gy2Var = gy2.a;
            if (a == gy2Var) {
                return gy2Var;
            }
        }
        return edc.a;
    }
}
