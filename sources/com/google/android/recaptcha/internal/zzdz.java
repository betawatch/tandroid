package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zzdz {
    private static zzeh zza;

    public static final zzeh zza(Application application) {
        zzeh zzehVar = zza;
        if (zzehVar == null) {
            zzehVar = new zzeh(application);
        }
        if (zza == null) {
            zza = zzehVar;
        }
        return zzehVar;
    }

    public static final Object zzb(Application application, String str, long j, hx2 hx2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, hx2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(w4h.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, hx2 hx2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, hx2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(w4h.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
