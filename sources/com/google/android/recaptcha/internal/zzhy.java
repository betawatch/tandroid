package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzhy extends ulb implements bv4 {
    final /* synthetic */ zzib zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhy(zzib zzibVar, String str, String str2, xy2 xy2Var) {
        super(2, xy2Var);
        this.zza = zzibVar;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzhy(this.zza, this.zzb, this.zzc, xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhy) create((zzgr) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        try {
            zzib.zza(this.zza).zzc(this.zzb, this.zzc);
            return gfc.a;
        } catch (Exception e) {
            throw new zzcg(zzce.zzk, zzcd.zzT, e.getMessage(), null, 8, null);
        }
    }
}
