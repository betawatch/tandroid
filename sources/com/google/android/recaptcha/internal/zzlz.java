package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        le8[] le8VarArr = {new le8(-4, zzcd.zzo), new le8(-12, zzcd.zzp), new le8(-6, zzcd.zzk), new le8(-11, zzcd.zzm), new le8(-13, zzcd.zzq), new le8(-14, zzcd.zzr), new le8(-2, zzcd.zzl), new le8(-7, zzcd.zzs), new le8(-5, zzcd.zzt), new le8(-9, zzcd.zzu), new le8(-8, zzcd.zzE), new le8(-15, zzcd.zzn), new le8(-1, zzcd.zzv), new le8(-3, zzcd.zzx), new le8(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(uy6.b(15));
        uy6.d(linkedHashMap, le8VarArr);
        int i = Build.VERSION.SDK_INT;
        if (i >= 26) {
            linkedHashMap.put(-16, zzcd.zzw);
        }
        if (i >= 27) {
            linkedHashMap.put(1, zzcd.zzA);
            linkedHashMap.put(2, zzcd.zzB);
            linkedHashMap.put(0, zzcd.zzC);
            linkedHashMap.put(3, zzcd.zzD);
        }
        if (i >= 29) {
            linkedHashMap.put(4, zzcd.zzz);
        }
        return linkedHashMap;
    }
}
