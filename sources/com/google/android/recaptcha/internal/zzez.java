package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzez extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzfp zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzez(zzfp zzfpVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzfpVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzez zzezVar = new zzez(this.zzb, v13Var);
        zzezVar.zzc = obj;
        return zzezVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzez) create((zzhk) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = (zzhk) this.zzc;
        zzfp zzfpVar = this.zzb;
        i23 c = zzfp.zzf(zzfpVar).zza().c();
        zzey zzeyVar = new zzey(zzfpVar, zzhkVar, null);
        this.zza = 1;
        Object c2 = the.c(c, zzeyVar, this);
        r23 r23Var = r23.a;
        return c2 == r23Var ? r23Var : c2;
    }
}
