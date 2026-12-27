package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final k23 zza;
    private final k23 zzb;
    private final k23 zzc;
    private final k23 zzd;

    public zzcm() {
        nzb nzbVar = new nzb();
        di3 di3Var = rv3.a;
        this.zza = new n13(fmg.c(nzbVar, fw6.a));
        n13 a = fng.a(new kc4(Executors.newSingleThreadExecutor()));
        i2g.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = fng.a(ch3.c);
        n13 a2 = fng.a(new kc4(Executors.newSingleThreadExecutor()));
        i2g.b(a2, new zzck(null));
        this.zzd = a2;
        i2g.b(fng.a(new kc4(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final k23 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final k23 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final k23 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final k23 zzd() {
        return this.zzb;
    }
}
