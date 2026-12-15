package com.google.android.recaptcha.internal;

import java.util.Timer;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
final class zzgv extends spb implements ew4 {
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

    @Override // ew4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgv) create((l03) obj, (qz2) obj2)).invokeSuspend(fjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        zzgo zzgoVar;
        Timer timer;
        q8f.b(obj);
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
        return fjc.a;
    }
}
