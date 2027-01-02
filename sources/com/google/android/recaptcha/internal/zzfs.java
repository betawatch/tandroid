package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzfs extends sdb implements bt4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzb = zzgbVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        return new zzfs(this.zzb, iw2Var);
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((cx2) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        fp2 fp2Var;
        int i = this.zza;
        d8i.b(obj);
        if (i == 0) {
            fp2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((gp2) fp2Var).h(this);
            dx2 dx2Var = dx2.a;
            if (h == dx2Var) {
                return dx2Var;
            }
        }
        return egf.a;
    }
}
