package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final dy2 zza;
    private final dy2 zzb;
    private final dy2 zzc;
    private final dy2 zzd;

    public zzcm() {
        bib bibVar = new bib();
        zc3 zc3Var = lp3.a;
        this.zza = new gx2(x1e.c(bibVar, ek6.a));
        gx2 a = uge.a(new y54(Executors.newSingleThreadExecutor()));
        cxd.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = uge.a(zb3.c);
        gx2 a2 = uge.a(new y54(Executors.newSingleThreadExecutor()));
        cxd.b(a2, new zzck(null));
        this.zzd = a2;
        cxd.b(uge.a(new y54(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final dy2 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final dy2 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final dy2 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final dy2 zzd() {
        return this.zzb;
    }
}
