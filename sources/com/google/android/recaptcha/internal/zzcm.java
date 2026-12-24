package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final i03 zza;
    private final i03 zzb;
    private final i03 zzc;
    private final i03 zzd;

    public zzcm() {
        yrb yrbVar = new yrb();
        if3 if3Var = es3.a;
        this.zza = new lz2(yre.c(yrbVar, kq6.a));
        lz2 a = use.a(new l84(Executors.newSingleThreadExecutor()));
        y8e.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = use.a(he3.c);
        lz2 a2 = use.a(new l84(Executors.newSingleThreadExecutor()));
        y8e.b(a2, new zzck(null));
        this.zzd = a2;
        y8e.b(use.a(new l84(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final i03 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final i03 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final i03 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final i03 zzd() {
        return this.zzb;
    }
}
