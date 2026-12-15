package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
final class zzfs extends spb implements ew4 {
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

    @Override // ew4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((l03) obj, (qz2) obj2)).invokeSuspend(fjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        fs2 fs2Var;
        int i = this.zza;
        q8f.b(obj);
        if (i == 0) {
            fs2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((gs2) fs2Var).h(this);
            m03 m03Var = m03.a;
            if (h == m03Var) {
                return m03Var;
            }
        }
        return fjc.a;
    }
}
