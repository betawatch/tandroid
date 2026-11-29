package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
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

    public static final Object zzb(Application application, String str, long j, fy2 fy2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, fy2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(vxd.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, fy2 fy2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, fy2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(vxd.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
