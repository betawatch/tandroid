package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzcw extends lob implements tv4 {
    int zza;
    final /* synthetic */ fv4 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, fv4 fv4Var, gz2 gz2Var) {
        super(2, gz2Var);
        this.zzb = fv4Var;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, gz2Var);
    }

    @Override // tv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((b03) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        f7f.b(obj);
        if (i != 0) {
            return obj;
        }
        fv4 fv4Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, fv4Var, this);
        c03 c03Var = c03.a;
        return zza == c03Var ? c03Var : zza;
    }
}
