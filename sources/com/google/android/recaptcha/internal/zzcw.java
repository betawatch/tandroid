package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzcw extends oib implements ft4 {
    int zza;
    final /* synthetic */ rs4 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, rs4 rs4Var, ix2 ix2Var) {
        super(2, ix2Var);
        this.zzb = rs4Var;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, ix2Var);
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        k0f.b(obj);
        if (i != 0) {
            return obj;
        }
        rs4 rs4Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, rs4Var, this);
        ey2 ey2Var = ey2.a;
        return zza == ey2Var ? ey2Var : zza;
    }
}
