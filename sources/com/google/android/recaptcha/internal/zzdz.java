package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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

    public static final Object zzb(Application application, String str, long j, x13 x13Var) {
        return zzeh.zzd(zza(application), str, j, null, null, x13Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(bje.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, x13 x13Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, x13Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(bje.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
