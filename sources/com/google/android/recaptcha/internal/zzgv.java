package com.google.android.recaptcha.internal;

import java.util.Timer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzgv extends lqb implements lx4 {
    final /* synthetic */ zzgz zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgv(zzgz zzgzVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zza = zzgzVar;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzgv(this.zza, wy2Var);
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgv) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        zzgo zzgoVar;
        Timer timer;
        wzh.b(obj);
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
        return a8f.a;
    }
}
