package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
final class zzez extends ulb implements av4 {
    int zza;
    final /* synthetic */ zzfp zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzez(zzfp zzfpVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzfpVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzez zzezVar = new zzez(this.zzb, wy2Var);
        zzezVar.zzc = obj;
        return zzezVar;
    }

    @Override // av4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzez) create((zzhk) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        k4f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = (zzhk) this.zzc;
        zzfp zzfpVar = this.zzb;
        jz2 c = zzfp.zzf(zzfpVar).zza().c();
        zzey zzeyVar = new zzey(zzfpVar, zzhkVar, null);
        this.zza = 1;
        Object c2 = k1e.c(c, zzeyVar, this);
        sz2 sz2Var = sz2.a;
        return c2 == sz2Var ? sz2Var : c2;
    }
}
