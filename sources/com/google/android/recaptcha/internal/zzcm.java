package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final l03 zza;
    private final l03 zzb;
    private final l03 zzc;
    private final l03 zzd;

    public zzcm() {
        fpb fpbVar = new fpb();
        mf3 mf3Var = yr3.a;
        this.zza = new oz2(noe.c(fpbVar, qp6.a));
        oz2 a = lpe.a(new l84(Executors.newSingleThreadExecutor()));
        i5e.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = lpe.a(me3.c);
        oz2 a2 = lpe.a(new l84(Executors.newSingleThreadExecutor()));
        i5e.b(a2, new zzck(null));
        this.zzd = a2;
        i5e.b(lpe.a(new l84(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final l03 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final l03 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final l03 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final l03 zzd() {
        return this.zzb;
    }
}
