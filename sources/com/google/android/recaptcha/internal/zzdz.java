package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

    public static final Object zzb(Application application, String str, long j, wy2 wy2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, wy2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(k1e.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, wy2 wy2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, wy2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(k1e.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
