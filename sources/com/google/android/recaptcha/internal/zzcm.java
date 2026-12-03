package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final sz2 zza;
    private final sz2 zzb;
    private final sz2 zzc;
    private final sz2 zzd;

    public zzcm() {
        hlb hlbVar = new hlb();
        qe3 qe3Var = dr3.a;
        this.zza = new vy2(jke.c(hlbVar, an6.a));
        vy2 a = hle.a(new r74(Executors.newSingleThreadExecutor()));
        j1e.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = hle.a(qd3.c);
        vy2 a2 = hle.a(new r74(Executors.newSingleThreadExecutor()));
        j1e.b(a2, new zzck(null));
        this.zzd = a2;
        j1e.b(hle.a(new r74(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final sz2 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final sz2 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final sz2 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final sz2 zzd() {
        return this.zzb;
    }
}
