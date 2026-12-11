package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final yz2 zza;
    private final yz2 zzb;
    private final yz2 zzc;
    private final yz2 zzd;

    public zzcm() {
        unb unbVar = new unb();
        ye3 ye3Var = kr3.a;
        this.zza = new bz2(pme.c(unbVar, vo6.a));
        bz2 a = nne.a(new x74(Executors.newSingleThreadExecutor()));
        q3e.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = nne.a(yd3.c);
        bz2 a2 = nne.a(new x74(Executors.newSingleThreadExecutor()));
        q3e.b(a2, new zzck(null));
        this.zzd = a2;
        q3e.b(nne.a(new x74(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final yz2 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final yz2 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final yz2 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final yz2 zzd() {
        return this.zzb;
    }
}
