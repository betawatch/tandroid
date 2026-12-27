package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final j23 zza;
    private final j23 zzb;
    private final j23 zzc;
    private final j23 zzd;

    public zzcm() {
        gyb gybVar = new gyb();
        ci3 ci3Var = qv3.a;
        this.zza = new m13(wkg.c(gybVar, dw6.a));
        m13 a = amg.a(new jc4(Executors.newSingleThreadExecutor()));
        z0g.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = amg.a(bh3.c);
        m13 a2 = amg.a(new jc4(Executors.newSingleThreadExecutor()));
        z0g.b(a2, new zzck(null));
        this.zzd = a2;
        z0g.b(amg.a(new jc4(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final j23 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final j23 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final j23 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final j23 zzd() {
        return this.zzb;
    }
}
