package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzfs extends pnb implements ov4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.zzb = zzgbVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        return new zzfs(this.zzb, bz2Var);
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((wz2) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        pr2 pr2Var;
        int i = this.zza;
        i6f.b(obj);
        if (i == 0) {
            pr2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((qr2) pr2Var).h(this);
            xz2 xz2Var = xz2.a;
            if (h == xz2Var) {
                return xz2Var;
            }
        }
        return chc.a;
    }
}
