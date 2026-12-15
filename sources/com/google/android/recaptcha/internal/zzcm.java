package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final l03 zza;
    private final l03 zzb;
    private final l03 zzc;
    private final l03 zzd;

    public zzcm() {
        mpb mpbVar = new mpb();
        mf3 mf3Var = as3.a;
        this.zza = new oz2(xoe.c(mpbVar, sp6.a));
        oz2 a = vpe.a(new n84(Executors.newSingleThreadExecutor()));
        s5e.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = vpe.a(me3.c);
        oz2 a2 = vpe.a(new n84(Executors.newSingleThreadExecutor()));
        s5e.b(a2, new zzck(null));
        this.zzd = a2;
        s5e.b(vpe.a(new n84(Executors.newSingleThreadExecutor())), new zzcj(null));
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
