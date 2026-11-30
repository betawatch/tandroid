package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzhu extends oib implements ft4 {
    final /* synthetic */ zzib zza;
    final /* synthetic */ String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhu(zzib zzibVar, String str, ix2 ix2Var) {
        super(2, ix2Var);
        this.zza = zzibVar;
        this.zzb = str;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        return new zzhu(this.zza, this.zzb, ix2Var);
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhu) create((zzgr) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        k0f.b(obj);
        return zzib.zzb(this.zza).zzb(this.zzb);
    }
}
