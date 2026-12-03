package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
