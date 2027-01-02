package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzez extends sdb implements bt4 {
    int zza;
    final /* synthetic */ zzfp zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzez(zzfp zzfpVar, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzb = zzfpVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        zzez zzezVar = new zzez(this.zzb, iw2Var);
        zzezVar.zzc = obj;
        return zzezVar;
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzez) create((zzhk) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        d8i.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = (zzhk) this.zzc;
        zzfp zzfpVar = this.zzb;
        uw2 c = zzfp.zzf(zzfpVar).zza().c();
        zzey zzeyVar = new zzey(zzfpVar, zzhkVar, null);
        this.zza = 1;
        Object c2 = v4h.c(c, zzeyVar, this);
        dx2 dx2Var = dx2.a;
        return c2 == dx2Var ? dx2Var : c2;
    }
}
