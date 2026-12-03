package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final rz2 zza;
    private final rz2 zzb;
    private final rz2 zzc;
    private final rz2 zzd;

    public zzcm() {
        glb glbVar = new glb();
        pe3 pe3Var = cr3.a;
        this.zza = new uy2(jke.c(glbVar, ym6.a));
        uy2 a = hle.a(new q74(Executors.newSingleThreadExecutor()));
        j1e.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = hle.a(pd3.c);
        uy2 a2 = hle.a(new q74(Executors.newSingleThreadExecutor()));
        j1e.b(a2, new zzck(null));
        this.zzd = a2;
        j1e.b(hle.a(new q74(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final rz2 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final rz2 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final rz2 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final rz2 zzd() {
        return this.zzb;
    }
}
