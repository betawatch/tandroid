package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
final class zzfs extends dqb implements hw4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzgbVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzfs(this.zzb, qz2Var);
    }

    @Override // hw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((l03) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        fs2 fs2Var;
        int i = this.zza;
        c9f.b(obj);
        if (i == 0) {
            fs2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((gs2) fs2Var).h(this);
            m03 m03Var = m03.a;
            if (h == m03Var) {
                return m03Var;
            }
        }
        return ojc.a;
    }
}
