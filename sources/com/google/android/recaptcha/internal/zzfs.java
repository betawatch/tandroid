package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzfs extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzgbVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new zzfs(this.zzb, v13Var);
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        lu2 lu2Var;
        int i = this.zza;
        blf.b(obj);
        if (i == 0) {
            lu2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((mu2) lu2Var).h(this);
            r23 r23Var = r23.a;
            if (h == r23Var) {
                return r23Var;
            }
        }
        return etc.a;
    }
}
