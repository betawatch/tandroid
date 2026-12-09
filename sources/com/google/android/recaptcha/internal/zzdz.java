package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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

    public static final Object zzb(Application application, String str, long j, gz2 gz2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, gz2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(x3e.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, gz2 gz2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, gz2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(x3e.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
