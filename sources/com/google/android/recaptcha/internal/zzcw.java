package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzcw extends ulb implements bv4 {
    int zza;
    final /* synthetic */ nu4 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, nu4 nu4Var, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = nu4Var;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        j4f.b(obj);
        if (i != 0) {
            return obj;
        }
        nu4 nu4Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, nu4Var, this);
        tz2 tz2Var = tz2.a;
        return zza == tz2Var ? tz2Var : zza;
    }
}
