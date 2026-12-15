package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        return zzbv.zza(w5e.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, qz2 qz2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, qz2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(w5e.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
