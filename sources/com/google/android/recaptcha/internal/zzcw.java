package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzcw extends ajb implements vu4 {
    int zza;
    final /* synthetic */ hu4 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, hu4 hu4Var, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzb = hu4Var;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, hx2Var);
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        x7i.b(obj);
        if (i != 0) {
            return obj;
        }
        hu4 hu4Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, hu4Var, this);
        dy2 dy2Var = dy2.a;
        return zza == dy2Var ? dy2Var : zza;
    }
}
