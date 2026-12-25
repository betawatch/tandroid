package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzcw extends bzb implements o15 {
    int zza;
    final /* synthetic */ a15 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, a15 a15Var, v13 v13Var) {
        super(2, v13Var);
        this.zzb = a15Var;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, v13Var);
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i != 0) {
            return obj;
        }
        a15 a15Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, a15Var, this);
        r23 r23Var = r23.a;
        return zza == r23Var ? r23Var : zza;
    }
}
