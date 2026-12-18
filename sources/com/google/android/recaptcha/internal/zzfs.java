package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzfs extends gyb implements l05 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, v03 v03Var) {
        super(2, v03Var);
        this.zzb = zzgbVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        return new zzfs(this.zzb, v03Var);
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((q13) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        kt2 kt2Var;
        int i = this.zza;
        wjf.b(obj);
        if (i == 0) {
            kt2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((lt2) kt2Var).h(this);
            r13 r13Var = r13.a;
            if (h == r13Var) {
                return r13Var;
            }
        }
        return fsc.a;
    }
}
