package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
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

    public static final Object zzb(Application application, String str, long j, iw2 iw2Var) {
        return zzeh.zzd(zza(application), str, j, null, null, iw2Var, 12, null);
    }

    public static final Task zzc(Application application, String str, long j) {
        return zzbv.zza(v4h.a(zza(application).zza().zza(), new zzdx(application, str, j, null)));
    }

    public static final Object zzd(Application application, String str, iw2 iw2Var) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, iw2Var, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(v4h.a(zza(application).zza().zza(), new zzdy(application, str, null)));
    }
}
