package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final q23 zza;
    private final q23 zzb;
    private final q23 zzc;
    private final q23 zzd;

    public zzcm() {
        nyb nybVar = new nyb();
        ki3 ki3Var = vv3.a;
        this.zza = new t13(q1f.c(nybVar, jw6.a));
        t13 a = q2f.a(new pc4(Executors.newSingleThreadExecutor()));
        the.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = q2f.a(ih3.c);
        t13 a2 = q2f.a(new pc4(Executors.newSingleThreadExecutor()));
        the.b(a2, new zzck(null));
        this.zzd = a2;
        the.b(q2f.a(new pc4(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final q23 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final q23 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final q23 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final q23 zzd() {
        return this.zzb;
    }
}
