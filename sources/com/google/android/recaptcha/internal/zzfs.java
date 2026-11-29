package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzfs extends yib implements kt4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzb = zzgbVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        return new zzfs(this.zzb, fy2Var);
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((az2) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        ar2 ar2Var;
        int i = this.zza;
        w0f.b(obj);
        if (i == 0) {
            ar2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((br2) ar2Var).h(this);
            bz2 bz2Var = bz2.a;
            if (h == bz2Var) {
                return bz2Var;
            }
        }
        return icc.a;
    }
}
