package com.google.android.recaptcha.internal;

import java.util.Timer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
final class zzgv extends dqb implements hw4 {
    final /* synthetic */ zzgz zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgv(zzgz zzgzVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zza = zzgzVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzgv(this.zza, qz2Var);
    }

    @Override // hw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgv) create((l03) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        zzgo zzgoVar;
        Timer timer;
        c9f.b(obj);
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
        return ojc.a;
    }
}
