package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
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

    public static final Object zzb(Application application, String str, long j, p13 p13Var) {
        return zzeh.zzd(zza(application), str, j, null, null, p13Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(i2g.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, p13 p13Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, p13Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(i2g.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
