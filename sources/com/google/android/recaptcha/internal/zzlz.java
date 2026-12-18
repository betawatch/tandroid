package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        wc8[] wc8VarArr = {new wc8(-4, zzcd.zzo), new wc8(-12, zzcd.zzp), new wc8(-6, zzcd.zzk), new wc8(-11, zzcd.zzm), new wc8(-13, zzcd.zzq), new wc8(-14, zzcd.zzr), new wc8(-2, zzcd.zzl), new wc8(-7, zzcd.zzs), new wc8(-5, zzcd.zzt), new wc8(-9, zzcd.zzu), new wc8(-8, zzcd.zzE), new wc8(-15, zzcd.zzn), new wc8(-1, zzcd.zzv), new wc8(-3, zzcd.zzx), new wc8(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(kx6.b(15));
        kx6.d(linkedHashMap, wc8VarArr);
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
