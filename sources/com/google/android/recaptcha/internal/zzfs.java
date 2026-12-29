package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzfs extends lqb implements lx4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzgbVar;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzfs(this.zzb, wy2Var);
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        rr2 rr2Var;
        int i = this.zza;
        wzh.b(obj);
        if (i == 0) {
            rr2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((sr2) rr2Var).h(this);
            sz2 sz2Var = sz2.a;
            if (h == sz2Var) {
                return sz2Var;
            }
        }
        return a8f.a;
    }
}
