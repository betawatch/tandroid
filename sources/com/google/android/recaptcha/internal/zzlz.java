package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        z18[] z18VarArr = {new z18(-4, zzcd.zzo), new z18(-12, zzcd.zzp), new z18(-6, zzcd.zzk), new z18(-11, zzcd.zzm), new z18(-13, zzcd.zzq), new z18(-14, zzcd.zzr), new z18(-2, zzcd.zzl), new z18(-7, zzcd.zzs), new z18(-5, zzcd.zzt), new z18(-9, zzcd.zzu), new z18(-8, zzcd.zzE), new z18(-15, zzcd.zzn), new z18(-1, zzcd.zzv), new z18(-3, zzcd.zzx), new z18(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(bo6.b(15));
        bo6.d(linkedHashMap, z18VarArr);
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
