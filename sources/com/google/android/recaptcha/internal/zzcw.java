package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzcw extends b0c implements k15 {
    int zza;
    final /* synthetic */ w05 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, w05 w05Var, p13 p13Var) {
        super(2, p13Var);
        this.zzb = w05Var;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, p13Var);
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q5h.b(obj);
        if (i != 0) {
            return obj;
        }
        w05 w05Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, w05Var, this);
        l23 l23Var = l23.a;
        return zza == l23Var ? l23Var : zza;
    }
}
