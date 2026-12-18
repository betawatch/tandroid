package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzbf extends gyb implements l05 {
    int zza;
    final /* synthetic */ zzbo zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbf(zzbo zzboVar, v03 v03Var) {
        super(2, v03Var);
        this.zzb = zzboVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        return new zzbf(this.zzb, v03Var);
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbf) create((zzgr) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wjf.b(obj);
        if (i == 0) {
            zzbe zzbeVar = new zzbe(this.zzb, null);
            this.zza = 1;
            Object b = h1f.b(zzbeVar, this);
            r13 r13Var = r13.a;
            if (b == r13Var) {
                return r13Var;
            }
        }
        return fsc.a;
    }
}
