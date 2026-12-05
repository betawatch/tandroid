package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final rz2 zza;
    private final rz2 zzb;
    private final rz2 zzc;
    private final rz2 zzd;

    public zzcm() {
        umb umbVar = new umb();
        pe3 pe3Var = dr3.a;
        this.zza = new uy2(yle.c(umbVar, kn6.a));
        uy2 a = wme.a(new q74(Executors.newSingleThreadExecutor()));
        z2e.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = wme.a(pd3.c);
        uy2 a2 = wme.a(new q74(Executors.newSingleThreadExecutor()));
        z2e.b(a2, new zzck(null));
        this.zzd = a2;
        z2e.b(wme.a(new q74(Executors.newSingleThreadExecutor())), new zzcj(null));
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
