package com.google.android.recaptcha.internal;

import java.util.concurrent.Executors;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zzcm implements zzcr {
    private final cx2 zza;
    private final cx2 zzb;
    private final cx2 zzc;
    private final cx2 zzd;

    public zzcm() {
        edb edbVar = new edb();
        oc3 oc3Var = sp3.a;
        this.zza = new gw2(lqh.c(edbVar, xk6.a));
        gw2 a = uqh.a(new d54(Executors.newSingleThreadExecutor()));
        v4h.b(a, new zzcl(null));
        this.zzb = a;
        this.zzc = uqh.a(nb3.c);
        gw2 a2 = uqh.a(new d54(Executors.newSingleThreadExecutor()));
        v4h.b(a2, new zzck(null));
        this.zzd = a2;
        v4h.b(uqh.a(new d54(Executors.newSingleThreadExecutor())), new zzcj(null));
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final cx2 zza() {
        return this.zzc;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final cx2 zzb() {
        return this.zza;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final cx2 zzc() {
        return this.zzd;
    }

    @Override // com.google.android.recaptcha.internal.zzcr
    public final cx2 zzd() {
        return this.zzb;
    }
}
