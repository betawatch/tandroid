package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzhy extends ajb implements vu4 {
    final /* synthetic */ zzib zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhy(zzib zzibVar, String str, String str2, hx2 hx2Var) {
        super(2, hx2Var);
        this.zza = zzibVar;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new zzhy(this.zza, this.zzb, this.zzc, hx2Var);
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhy) create((zzgr) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        x7i.b(obj);
        try {
            zzib.zza(this.zza).zzc(this.zzb, this.zzc);
            return fgf.a;
        } catch (Exception e) {
            throw new zzcg(zzce.zzk, zzcd.zzT, e.getMessage(), null, 8, null);
        }
    }
}
