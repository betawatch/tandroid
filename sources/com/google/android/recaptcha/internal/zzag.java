package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzag extends sdb implements bt4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, iw2Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        d8i.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = uqh.b(zzafVar, this);
        dx2 dx2Var = dx2.a;
        return b == dx2Var ? dx2Var : b;
    }
}
