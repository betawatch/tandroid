package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
final class zzfs extends tlb implements zu4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzgbVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzfs(this.zzb, wy2Var);
    }

    @Override // zu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((rz2) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        kr2 kr2Var;
        int i = this.zza;
        j4f.b(obj);
        if (i == 0) {
            kr2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((lr2) kr2Var).h(this);
            sz2 sz2Var = sz2.a;
            if (h == sz2Var) {
                return sz2Var;
            }
        }
        return ffc.a;
    }
}
