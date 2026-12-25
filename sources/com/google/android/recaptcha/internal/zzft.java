package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzft extends bzb implements a15 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, v13 v13Var) {
        super(1, v13Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // ki0
    public final v13 create(v13 v13Var) {
        return new zzft(this.zzb, this.zzc, v13Var);
    }

    @Override // a15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((v13) obj)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = qof.a(j, zzfsVar, this);
            r23 r23Var = r23.a;
            if (a == r23Var) {
                return r23Var;
            }
        }
        return etc.a;
    }
}
