package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzbf extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzbo zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbf(zzbo zzboVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzboVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new zzbf(this.zzb, v13Var);
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbf) create((zzgr) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i == 0) {
            zzbe zzbeVar = new zzbe(this.zzb, null);
            this.zza = 1;
            Object b = q2f.b(zzbeVar, this);
            r23 r23Var = r23.a;
            if (b == r23Var) {
                return r23Var;
            }
        }
        return etc.a;
    }
}
