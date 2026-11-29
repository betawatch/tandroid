package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        a08[] a08VarArr = {new a08(-4, zzcd.zzo), new a08(-12, zzcd.zzp), new a08(-6, zzcd.zzk), new a08(-11, zzcd.zzm), new a08(-13, zzcd.zzq), new a08(-14, zzcd.zzr), new a08(-2, zzcd.zzl), new a08(-7, zzcd.zzs), new a08(-5, zzcd.zzt), new a08(-9, zzcd.zzu), new a08(-8, zzcd.zzE), new a08(-15, zzcd.zzn), new a08(-1, zzcd.zzv), new a08(-3, zzcd.zzx), new a08(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(um6.b(15));
        um6.d(linkedHashMap, a08VarArr);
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
