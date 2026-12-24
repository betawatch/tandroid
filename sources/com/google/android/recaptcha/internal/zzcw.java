package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
final class zzcw extends lsb implements ow4 {
    int zza;
    final /* synthetic */ aw4 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, aw4 aw4Var, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzb = aw4Var;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, nz2Var);
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((i03) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        icf.b(obj);
        if (i != 0) {
            return obj;
        }
        aw4 aw4Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, aw4Var, this);
        j03 j03Var = j03.a;
        return zza == j03Var ? j03Var : zza;
    }
}
