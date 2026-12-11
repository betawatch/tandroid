package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzez extends hob implements rv4 {
    int zza;
    final /* synthetic */ zzfp zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzez(zzfp zzfpVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzb = zzfpVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        zzez zzezVar = new zzez(this.zzb, dz2Var);
        zzezVar.zzc = obj;
        return zzezVar;
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzez) create((zzhk) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w6f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = (zzhk) this.zzc;
        zzfp zzfpVar = this.zzb;
        qz2 c = zzfp.zzf(zzfpVar).zza().c();
        zzey zzeyVar = new zzey(zzfpVar, zzhkVar, null);
        this.zza = 1;
        Object c2 = q3e.c(c, zzeyVar, this);
        zz2 zz2Var = zz2.a;
        return c2 == zz2Var ? zz2Var : c2;
    }
}
