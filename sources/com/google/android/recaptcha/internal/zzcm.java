package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final cy2 zza;
    private final cy2 zzb;
    private final cy2 zzc;
    private final cy2 zzd;

    public zzcm() {
        mib mibVar = new mib();
        sd3 sd3Var = br3.a;
        this.zza = new fx2(rqh.c(mibVar, bn6.a));
        fx2 a = arh.a(new v64(Executors.newSingleThreadExecutor()));
        w4h.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = arh.a(rc3.c);
        fx2 a2 = arh.a(new v64(Executors.newSingleThreadExecutor()));
        w4h.b(a2, new zzck(null));
        this.zzd = a2;
        w4h.b(arh.a(new v64(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final cy2 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final cy2 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final cy2 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final cy2 zzd() {
        return this.zzb;
    }
}
