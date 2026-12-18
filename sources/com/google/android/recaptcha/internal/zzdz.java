package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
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

    public static final Object zzb(Application application, String str, long j, v03 v03Var) {
        return zzeh.zzd(zza(application), str, j, null, null, v03Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(lge.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, v03 v03Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, v03Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(lge.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
