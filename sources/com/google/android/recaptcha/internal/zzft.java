package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
final class zzft extends zpb implements sv4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, qz2 qz2Var) {
        super(1, qz2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // yg0
    public final qz2 create(qz2 qz2Var) {
        return new zzft(this.zzb, this.zzc, qz2Var);
    }

    @Override // sv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((qz2) obj)).invokeSuspend(mjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        a9f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = qbf.a(j, zzfsVar, this);
            m03 m03Var = m03.a;
            if (a == m03Var) {
                return m03Var;
            }
        }
        return mjc.a;
    }
}
