package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final wz2 zza;
    private final wz2 zzb;
    private final wz2 zzc;
    private final wz2 zzd;

    public zzcm() {
        cnb cnbVar = new cnb();
        ve3 ve3Var = ir3.a;
        this.zza = new zy2(eme.c(cnbVar, qn6.a));
        zy2 a = cne.a(new u74(Executors.newSingleThreadExecutor()));
        e3e.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = cne.a(vd3.c);
        zy2 a2 = cne.a(new u74(Executors.newSingleThreadExecutor()));
        e3e.b(a2, new zzck(null));
        this.zzd = a2;
        e3e.b(cne.a(new u74(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final wz2 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final wz2 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final wz2 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final wz2 zzd() {
        return this.zzb;
    }
}
