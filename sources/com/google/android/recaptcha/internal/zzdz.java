package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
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

    public static final Object zzb(Application application, String str, long j, kx2 kx2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, kx2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(czd.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, kx2 kx2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, kx2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(czd.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
