package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzcw extends dob implements kx4 {
    int zza;
    final /* synthetic */ ww4 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, ww4 ww4Var, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = ww4Var;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, uy2Var);
    }

    @Override // kx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        gwh.b(obj);
        if (i != 0) {
            return obj;
        }
        ww4 ww4Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, ww4Var, this);
        qz2 qz2Var = qz2.a;
        return zza == qz2Var ? qz2Var : zza;
    }
}
