package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        z78[] z78VarArr = {new z78(-4, zzcd.zzo), new z78(-12, zzcd.zzp), new z78(-6, zzcd.zzk), new z78(-11, zzcd.zzm), new z78(-13, zzcd.zzq), new z78(-14, zzcd.zzr), new z78(-2, zzcd.zzl), new z78(-7, zzcd.zzs), new z78(-5, zzcd.zzt), new z78(-9, zzcd.zzu), new z78(-8, zzcd.zzE), new z78(-15, zzcd.zzn), new z78(-1, zzcd.zzv), new z78(-3, zzcd.zzx), new z78(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(ss6.b(15));
        ss6.d(linkedHashMap, z78VarArr);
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
