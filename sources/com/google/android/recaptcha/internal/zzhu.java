package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzhu extends bzb implements o15 {
    final /* synthetic */ zzib zza;
    final /* synthetic */ String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhu(zzib zzibVar, String str, v13 v13Var) {
        super(2, v13Var);
        this.zza = zzibVar;
        this.zzb = str;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new zzhu(this.zza, this.zzb, v13Var);
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhu) create((zzgr) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        blf.b(obj);
        return zzib.zzb(this.zza).zzb(this.zzb);
    }
}
