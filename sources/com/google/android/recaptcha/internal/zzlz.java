package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        g68[] g68VarArr = {new g68(-4, zzcd.zzo), new g68(-12, zzcd.zzp), new g68(-6, zzcd.zzk), new g68(-11, zzcd.zzm), new g68(-13, zzcd.zzq), new g68(-14, zzcd.zzr), new g68(-2, zzcd.zzl), new g68(-7, zzcd.zzs), new g68(-5, zzcd.zzt), new g68(-9, zzcd.zzu), new g68(-8, zzcd.zzE), new g68(-15, zzcd.zzn), new g68(-1, zzcd.zzv), new g68(-3, zzcd.zzx), new g68(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(or6.b(15));
        or6.d(linkedHashMap, g68VarArr);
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
