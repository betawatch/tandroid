package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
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

    public static final Object zzb(Application application, String str, long j, dy2 dy2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, dy2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(j0e.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, dy2 dy2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, dy2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(j0e.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
