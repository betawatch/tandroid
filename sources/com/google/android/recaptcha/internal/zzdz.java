package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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

    public static final Object zzb(Application application, String str, long j, o13 o13Var) {
        return zzeh.zzd(zza(application), str, j, null, null, o13Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(z0g.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, o13 o13Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, o13Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(z0g.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
