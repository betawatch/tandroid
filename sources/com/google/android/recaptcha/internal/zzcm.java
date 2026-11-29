package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final az2 zza;
    private final az2 zzb;
    private final az2 zzc;
    private final az2 zzd;

    public zzcm() {
        lib libVar = new lib();
        yd3 yd3Var = iq3.a;
        this.zza = new dy2(r7e.c(libVar, zk6.a));
        dy2 a = nhe.a(new t64(Executors.newSingleThreadExecutor()));
        vxd.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = nhe.a(yc3.c);
        dy2 a2 = nhe.a(new t64(Executors.newSingleThreadExecutor()));
        vxd.b(a2, new zzck(null));
        this.zzd = a2;
        vxd.b(nhe.a(new t64(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final az2 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final az2 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final az2 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final az2 zzd() {
        return this.zzb;
    }
}
