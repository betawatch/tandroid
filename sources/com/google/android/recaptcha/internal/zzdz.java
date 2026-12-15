package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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

    public static final Object zzb(Application application, String str, long j, qz2 qz2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, qz2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(u5e.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, qz2 qz2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, qz2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(u5e.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
