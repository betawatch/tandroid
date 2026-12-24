package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzfs extends i0c implements q15 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, x13 x13Var) {
        super(2, x13Var);
        this.zzb = zzgbVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        return new zzfs(this.zzb, x13Var);
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((s23) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        nu2 nu2Var;
        int i = this.zza;
        jmf.b(obj);
        if (i == 0) {
            nu2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((ou2) nu2Var).h(this);
            t23 t23Var = t23.a;
            if (h == t23Var) {
                return t23Var;
            }
        }
        return nuc.a;
    }
}
