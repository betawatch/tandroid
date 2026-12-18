package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final q13 zza;
    private final q13 zzb;
    private final q13 zzc;
    private final q13 zzd;

    public zzcm() {
        rxb rxbVar = new rxb();
        ih3 ih3Var = qu3.a;
        this.zza = new t03(f0f.c(rxbVar, cv6.a));
        t03 a = h1f.a(new lb4(Executors.newSingleThreadExecutor()));
        lge.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = h1f.a(gg3.c);
        t03 a2 = h1f.a(new lb4(Executors.newSingleThreadExecutor()));
        lge.b(a2, new zzck(null));
        this.zzd = a2;
        lge.b(h1f.a(new lb4(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final q13 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final q13 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final q13 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final q13 zzd() {
        return this.zzb;
    }
}
