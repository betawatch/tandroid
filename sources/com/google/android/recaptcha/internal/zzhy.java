package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class zzhy extends fqb implements jw4 {
    final /* synthetic */ zzib zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhy(zzib zzibVar, String str, String str2, qz2 qz2Var) {
        super(2, qz2Var);
        this.zza = zzibVar;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzhy(this.zza, this.zzb, this.zzc, qz2Var);
    }

    @Override // jw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhy) create((zzgr) obj, (qz2) obj2)).invokeSuspend(qjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        e9f.b(obj);
        try {
            zzib.zza(this.zza).zzc(this.zzb, this.zzc);
            return qjc.a;
        } catch (Exception e) {
            throw new zzcg(zzce.zzk, zzcd.zzT, e.getMessage(), null, 8, null);
        }
    }
}
