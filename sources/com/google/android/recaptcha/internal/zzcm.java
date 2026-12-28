package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final pz2 zza;
    private final pz2 zzb;
    private final pz2 zzc;
    private final pz2 zzd;

    public zzcm() {
        pnb pnbVar = new pnb();
        jf3 jf3Var = qs3.a;
        this.zza = new sy2(wdh.c(pnbVar, xp6.a));
        sy2 a = bfh.a(new v84(Executors.newSingleThreadExecutor()));
        atg.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = bfh.a(he3.c);
        sy2 a2 = bfh.a(new v84(Executors.newSingleThreadExecutor()));
        atg.b(a2, new zzck(null));
        this.zzd = a2;
        atg.b(bfh.a(new v84(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final pz2 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final pz2 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final pz2 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final pz2 zzd() {
        return this.zzb;
    }
}
