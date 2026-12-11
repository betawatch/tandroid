package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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

    public static final Object zzb(Application application, String str, long j, dz2 dz2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, dz2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(q3e.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, dz2 dz2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, dz2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(q3e.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
