package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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

    public static final Object zzb(Application application, String str, long j, xy2 xy2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, xy2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(j1e.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, xy2 xy2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, xy2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(j1e.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
