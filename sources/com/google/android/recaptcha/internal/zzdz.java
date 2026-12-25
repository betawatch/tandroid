package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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

    public static final Object zzb(Application application, String str, long j, v13 v13Var) {
        return zzeh.zzd(zza(application), str, j, null, null, v13Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(the.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, v13 v13Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, v13Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(the.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
