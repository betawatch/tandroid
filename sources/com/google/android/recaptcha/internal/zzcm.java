package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final rz2 zza;
    private final rz2 zzb;
    private final rz2 zzc;
    private final rz2 zzd;

    public zzcm() {
        xpb xpbVar = new xpb();
        kf3 kf3Var = rs3.a;
        this.zza = new uy2(ghh.c(xpbVar, sq6.a));
        uy2 a = pih.a(new w84(Executors.newSingleThreadExecutor()));
        uwg.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = pih.a(ie3.c);
        uy2 a2 = pih.a(new w84(Executors.newSingleThreadExecutor()));
        uwg.b(a2, new zzck(null));
        this.zzd = a2;
        uwg.b(pih.a(new w84(Executors.newSingleThreadExecutor())), new zzcj(null));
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
