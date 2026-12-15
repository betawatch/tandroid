package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
final class zzfs extends zpb implements gw4 {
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

    @Override // gw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((l03) obj, (qz2) obj2)).invokeSuspend(mjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        fs2 fs2Var;
        int i = this.zza;
        a9f.b(obj);
        if (i == 0) {
            fs2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((gs2) fs2Var).h(this);
            m03 m03Var = m03.a;
            if (h == m03Var) {
                return m03Var;
            }
        }
        return mjc.a;
    }
}
