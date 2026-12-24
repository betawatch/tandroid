package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
final class zzez extends lsb implements ow4 {
    int zza;
    final /* synthetic */ zzfp zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzez(zzfp zzfpVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzb = zzfpVar;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        zzez zzezVar = new zzez(this.zzb, nz2Var);
        zzezVar.zzc = obj;
        return zzezVar;
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzez) create((zzhk) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        jcf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzhk zzhkVar = (zzhk) this.zzc;
        zzfp zzfpVar = this.zzb;
        a03 c = zzfp.zzf(zzfpVar).zza().c();
        zzey zzeyVar = new zzey(zzfpVar, zzhkVar, null);
        this.zza = 1;
        Object c2 = y8e.c(c, zzeyVar, this);
        j03 j03Var = j03.a;
        return c2 == j03Var ? j03Var : c2;
    }
}
