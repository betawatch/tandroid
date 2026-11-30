package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzft extends oib implements rs4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, ix2 ix2Var) {
        super(1, ix2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // qf0
    public final ix2 create(ix2 ix2Var) {
        return new zzft(this.zzb, this.zzc, ix2Var);
    }

    @Override // rs4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((ix2) obj)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        k0f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = e3f.a(j, zzfsVar, this);
            ey2 ey2Var = ey2.a;
            if (a == ey2Var) {
                return ey2Var;
            }
        }
        return xbc.a;
    }
}
