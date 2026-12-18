package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzax extends gyb implements l05 {
    int zza;
    final /* synthetic */ zzba zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzax(zzba zzbaVar, v03 v03Var) {
        super(2, v03Var);
        this.zzb = zzbaVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        zzax zzaxVar = new zzax(this.zzb, v03Var);
        zzaxVar.zzc = obj;
        return zzaxVar;
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzax) create((zzhk) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wjf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaw zzawVar = new zzaw((zzhk) this.zzc, this.zzb, null);
        this.zza = 1;
        Object b = h1f.b(zzawVar, this);
        r13 r13Var = r13.a;
        return b == r13Var ? r13Var : b;
    }
}
