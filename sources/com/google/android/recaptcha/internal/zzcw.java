package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
final class zzcw extends ulb implements av4 {
    int zza;
    final /* synthetic */ mu4 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, mu4 mu4Var, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = mu4Var;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, wy2Var);
    }

    @Override // av4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        k4f.b(obj);
        if (i != 0) {
            return obj;
        }
        mu4 mu4Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, mu4Var, this);
        sz2 sz2Var = sz2.a;
        return zza == sz2Var ? sz2Var : zza;
    }
}
