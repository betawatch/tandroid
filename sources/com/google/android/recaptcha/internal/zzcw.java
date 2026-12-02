package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
final class zzcw extends blb implements gu4 {
    int zza;
    final /* synthetic */ st4 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, st4 st4Var, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzb = st4Var;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, dy2Var);
    }

    @Override // gu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((yy2) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        m3f.b(obj);
        if (i != 0) {
            return obj;
        }
        st4 st4Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, st4Var, this);
        zy2 zy2Var = zy2.a;
        return zza == zy2Var ? zy2Var : zza;
    }
}
