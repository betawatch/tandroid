package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zztn {
    public static final boolean zza(Object obj) {
        return !((zztm) obj).zze();
    }

    public static final Object zzb(Object obj, Object obj2) {
        zztm zztmVar = (zztm) obj;
        zztm zztmVar2 = (zztm) obj2;
        if (!zztmVar2.isEmpty()) {
            if (!zztmVar.zze()) {
                zztmVar = zztmVar.zzb();
            }
            zztmVar.zzd(zztmVar2);
        }
        return zztmVar;
    }
}
