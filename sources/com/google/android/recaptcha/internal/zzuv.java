package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
abstract class zzuv {
    private static volatile int zza = 100;

    public abstract Object zza(Object obj);

    public abstract Object zzb();

    public abstract Object zzc(Object obj);

    public abstract void zzd(Object obj, int i, int i2);

    public abstract void zze(Object obj, int i, long j);

    public abstract void zzf(Object obj, int i, Object obj2);

    public abstract void zzg(Object obj, int i, zzqm zzqmVar);

    public abstract void zzh(Object obj, int i, long j);

    public abstract void zzi(Object obj);

    public abstract void zzj(Object obj, Object obj2);

    public final boolean zzk(Object obj, zzuf zzufVar, int i) {
        int zzd = zzufVar.zzd();
        int i2 = zzd >>> 3;
        int i3 = zzd & 7;
        if (i3 == 0) {
            zzh(obj, i2, zzufVar.zzl());
            return true;
        }
        if (i3 == 1) {
            zze(obj, i2, zzufVar.zzk());
            return true;
        }
        if (i3 == 2) {
            zzg(obj, i2, zzufVar.zzp());
            return true;
        }
        if (i3 != 3) {
            if (i3 == 4) {
                if (i != 0) {
                    return false;
                }
                zad.j("Protocol message end-group tag did not match expected tag.");
                return false;
            }
            if (i3 == 5) {
                zzd(obj, i2, zzufVar.zzf());
                return true;
            }
            zad.h();
            return false;
        }
        Object zzb = zzb();
        int i4 = i2 << 3;
        int i5 = i + 1;
        if (i5 >= zza) {
            zad.j("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
            return false;
        }
        while (zzufVar.zzc() != Integer.MAX_VALUE && zzk(zzb, zzufVar, i5)) {
        }
        if ((i4 | 4) == zzufVar.zzd()) {
            zzf(obj, i2, zzc(zzb));
            return true;
        }
        zad.j("Protocol message end-group tag did not match expected tag.");
        return false;
    }
}
