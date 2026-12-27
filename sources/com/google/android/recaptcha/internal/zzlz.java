package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        ge8[] ge8VarArr = {new ge8(-4, zzcd.zzo), new ge8(-12, zzcd.zzp), new ge8(-6, zzcd.zzk), new ge8(-11, zzcd.zzm), new ge8(-13, zzcd.zzq), new ge8(-14, zzcd.zzr), new ge8(-2, zzcd.zzl), new ge8(-7, zzcd.zzs), new ge8(-5, zzcd.zzt), new ge8(-9, zzcd.zzu), new ge8(-8, zzcd.zzE), new ge8(-15, zzcd.zzn), new ge8(-1, zzcd.zzv), new ge8(-3, zzcd.zzx), new ge8(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(ny6.b(15));
        ny6.d(linkedHashMap, ge8VarArr);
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
