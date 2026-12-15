package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
final class zzft extends spb implements qv4 {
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

    @Override // qv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((qz2) obj)).invokeSuspend(fjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q8f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = gbf.a(j, zzfsVar, this);
            m03 m03Var = m03.a;
            if (a == m03Var) {
                return m03Var;
            }
        }
        return fjc.a;
    }
}
