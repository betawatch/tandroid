package com.google.android.recaptcha.internal;

import java.util.Timer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzgv extends uyb implements j15 {
    final /* synthetic */ zzgz zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgv(zzgz zzgzVar, o13 o13Var) {
        super(2, o13Var);
        this.zza = zzgzVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new zzgv(this.zza, o13Var);
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgv) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        zzgo zzgoVar;
        Timer timer;
        c4h.b(obj);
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
        return fce.a;
    }
}
