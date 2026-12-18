package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzag extends gyb implements l05 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, v03 v03Var) {
        super(2, v03Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, v03Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wjf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = h1f.b(zzafVar, this);
        r13 r13Var = r13.a;
        return b == r13Var ? r13Var : b;
    }
}
