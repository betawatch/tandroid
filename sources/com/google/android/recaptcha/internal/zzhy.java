package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzhy extends oib implements ft4 {
    final /* synthetic */ zzib zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhy(zzib zzibVar, String str, String str2, ix2 ix2Var) {
        super(2, ix2Var);
        this.zza = zzibVar;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        return new zzhy(this.zza, this.zzb, this.zzc, ix2Var);
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhy) create((zzgr) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        k0f.b(obj);
        try {
            zzib.zza(this.zza).zzc(this.zzb, this.zzc);
            return xbc.a;
        } catch (Exception e) {
            throw new zzcg(zzce.zzk, zzcd.zzT, e.getMessage(), null, 8, null);
        }
    }
}
