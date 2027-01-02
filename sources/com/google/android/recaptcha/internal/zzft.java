package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzft extends sdb implements ns4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, iw2 iw2Var) {
        super(1, iw2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // hh0
    public final iw2 create(iw2 iw2Var) {
        return new zzft(this.zzb, this.zzc, iw2Var);
    }

    @Override // ns4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((iw2) obj)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        d8i.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = cei.a(j, zzfsVar, this);
            dx2 dx2Var = dx2.a;
            if (a == dx2Var) {
                return dx2Var;
            }
        }
        return egf.a;
    }
}
