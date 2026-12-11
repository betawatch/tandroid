package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        b58[] b58VarArr = {new b58(-4, zzcd.zzo), new b58(-12, zzcd.zzp), new b58(-6, zzcd.zzk), new b58(-11, zzcd.zzm), new b58(-13, zzcd.zzq), new b58(-14, zzcd.zzr), new b58(-2, zzcd.zzl), new b58(-7, zzcd.zzs), new b58(-5, zzcd.zzt), new b58(-9, zzcd.zzu), new b58(-8, zzcd.zzE), new b58(-15, zzcd.zzn), new b58(-1, zzcd.zzv), new b58(-3, zzcd.zzx), new b58(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(rq6.b(15));
        rq6.d(linkedHashMap, b58VarArr);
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
