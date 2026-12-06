package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzft extends pnb implements av4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, bz2 bz2Var) {
        super(1, bz2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // tg0
    public final bz2 create(bz2 bz2Var) {
        return new zzft(this.zzb, this.zzc, bz2Var);
    }

    @Override // av4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((bz2) obj)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        i6f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = y8f.a(j, zzfsVar, this);
            xz2 xz2Var = xz2.a;
            if (a == xz2Var) {
                return xz2Var;
            }
        }
        return chc.a;
    }
}
