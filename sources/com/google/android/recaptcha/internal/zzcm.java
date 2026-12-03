package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final rz2 zza;
    private final rz2 zzb;
    private final rz2 zzc;
    private final rz2 zzd;

    public zzcm() {
        hlb hlbVar = new hlb();
        pe3 pe3Var = cr3.a;
        this.zza = new uy2(kke.c(hlbVar, zm6.a));
        uy2 a = ile.a(new q74(Executors.newSingleThreadExecutor()));
        k1e.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = ile.a(pd3.c);
        uy2 a2 = ile.a(new q74(Executors.newSingleThreadExecutor()));
        k1e.b(a2, new zzck(null));
        this.zzd = a2;
        k1e.b(ile.a(new q74(Executors.newSingleThreadExecutor())), new zzcj(null));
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
