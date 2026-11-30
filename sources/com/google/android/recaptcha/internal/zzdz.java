package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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

    public static final Object zzb(Application application, String str, long j, ix2 ix2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, ix2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(cxd.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, ix2 ix2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, ix2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(cxd.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
