package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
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

    public static final Object zzb(Application application, String str, long j, nz2 nz2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, nz2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(y8e.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, nz2 nz2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, nz2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(y8e.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
