package com.google.android.recaptcha.internal;

import java.util.Timer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzgv extends pnb implements ov4 {
    final /* synthetic */ zzgz zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgv(zzgz zzgzVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.zza = zzgzVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        return new zzgv(this.zza, bz2Var);
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgv) create((wz2) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        zzgo zzgoVar;
        Timer timer;
        i6f.b(obj);
        zzgz zzgzVar = this.zza;
        synchronized (zzgs.class) {
            zzgoVar = zzgzVar.zzc;
            if (zzgoVar != null && zzgoVar.zzb() == 0) {
                timer = zzgz.zza;
                if (timer != null) {
                    timer.cancel();
                }
                zzgz.zza = null;
            }
            zzgzVar.zzf();
        }
        return chc.a;
    }
}
