package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzft extends yib implements ws4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, fy2 fy2Var) {
        super(1, fy2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // qg0
    public final fy2 create(fy2 fy2Var) {
        return new zzft(this.zzb, this.zzc, fy2Var);
    }

    @Override // ws4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((fy2) obj)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w0f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = q3f.a(j, zzfsVar, this);
            bz2 bz2Var = bz2.a;
            if (a == bz2Var) {
                return bz2Var;
            }
        }
        return icc.a;
    }
}
