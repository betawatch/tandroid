package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class zzcw extends fqb implements jw4 {
    int zza;
    final /* synthetic */ vv4 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, vv4 vv4Var, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = vv4Var;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, qz2Var);
    }

    @Override // jw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((l03) obj, (qz2) obj2)).invokeSuspend(qjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e9f.b(obj);
        if (i != 0) {
            return obj;
        }
        vv4 vv4Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, vv4Var, this);
        m03 m03Var = m03.a;
        return zza == m03Var ? m03Var : zza;
    }
}
