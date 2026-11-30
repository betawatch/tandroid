package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzfs extends vjb implements kt4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.zzb = zzgbVar;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        return new zzfs(this.zzb, kx2Var);
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((fy2) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        eq2 eq2Var;
        int i = this.zza;
        e2f.b(obj);
        if (i == 0) {
            eq2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((fq2) eq2Var).h(this);
            gy2 gy2Var = gy2.a;
            if (h == gy2Var) {
                return gy2Var;
            }
        }
        return edc.a;
    }
}
