package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzfs extends oib implements ft4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.zzb = zzgbVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        return new zzfs(this.zzb, ix2Var);
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        dq2 dq2Var;
        int i = this.zza;
        k0f.b(obj);
        if (i == 0) {
            dq2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((eq2) dq2Var).h(this);
            ey2 ey2Var = ey2.a;
            if (h == ey2Var) {
                return ey2Var;
            }
        }
        return xbc.a;
    }
}
