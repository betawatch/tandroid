package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final l03 zza;
    private final l03 zzb;
    private final l03 zzc;
    private final l03 zzd;

    public zzcm() {
        qpb qpbVar = new qpb();
        mf3 mf3Var = bs3.a;
        this.zza = new oz2(zoe.c(qpbVar, tp6.a));
        oz2 a = xpe.a(new o84(Executors.newSingleThreadExecutor()));
        u5e.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = xpe.a(me3.c);
        oz2 a2 = xpe.a(new o84(Executors.newSingleThreadExecutor()));
        u5e.b(a2, new zzck(null));
        this.zzd = a2;
        u5e.b(xpe.a(new o84(Executors.newSingleThreadExecutor())), new zzcj(null));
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
