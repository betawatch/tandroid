package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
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

    public static final Object zzb(Application application, String str, long j, uy2 uy2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, uy2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(atg.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, uy2 uy2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, uy2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(atg.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
