package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final s23 zza;
    private final s23 zzb;
    private final s23 zzc;
    private final s23 zzd;

    public zzcm() {
        uzb uzbVar = new uzb();
        mi3 mi3Var = xv3.a;
        this.zza = new v13(t2f.c(uzbVar, mw6.a));
        v13 a = v3f.a(new rc4(Executors.newSingleThreadExecutor()));
        bje.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = v3f.a(kh3.c);
        v13 a2 = v3f.a(new rc4(Executors.newSingleThreadExecutor()));
        bje.b(a2, new zzck(null));
        this.zzd = a2;
        bje.b(v3f.a(new rc4(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final s23 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final s23 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final s23 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final s23 zzd() {
        return this.zzb;
    }
}
