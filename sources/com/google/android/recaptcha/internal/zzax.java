package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzax extends oib implements ft4 {
    int zza;
    final /* synthetic */ zzba zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzax(zzba zzbaVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.zzb = zzbaVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        zzax zzaxVar = new zzax(this.zzb, ix2Var);
        zzaxVar.zzc = obj;
        return zzaxVar;
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzax) create((zzhk) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        k0f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaw zzawVar = new zzaw((zzhk) this.zzc, this.zzb, null);
        this.zza = 1;
        Object b = uge.b(zzawVar, this);
        ey2 ey2Var = ey2.a;
        return b == ey2Var ? ey2Var : b;
    }
}
