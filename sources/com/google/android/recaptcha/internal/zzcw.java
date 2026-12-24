package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzcw extends i0c implements q15 {
    int zza;
    final /* synthetic */ c15 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, c15 c15Var, x13 x13Var) {
        super(2, x13Var);
        this.zzb = c15Var;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, x13Var);
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((s23) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        jmf.b(obj);
        if (i != 0) {
            return obj;
        }
        c15 c15Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, c15Var, this);
        t23 t23Var = t23.a;
        return zza == t23Var ? t23Var : zza;
    }
}
