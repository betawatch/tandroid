package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
