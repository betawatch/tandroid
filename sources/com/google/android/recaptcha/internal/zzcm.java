package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final yy2 zza;
    private final yy2 zzb;
    private final yy2 zzc;
    private final yy2 zzd;

    public zzcm() {
        okb okbVar = new okb();
        wd3 wd3Var = hq3.a;
        this.zza = new by2(lje.c(okbVar, fm6.a));
        by2 a = jke.a(new v64(Executors.newSingleThreadExecutor()));
        k0e.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = jke.a(wc3.c);
        by2 a2 = jke.a(new v64(Executors.newSingleThreadExecutor()));
        k0e.b(a2, new zzck(null));
        this.zzd = a2;
        k0e.b(jke.a(new v64(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final yy2 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final yy2 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final yy2 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final yy2 zzd() {
        return this.zzb;
    }
}
