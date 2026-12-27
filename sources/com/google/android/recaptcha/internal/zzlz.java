package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        gd8[] gd8VarArr = {new gd8(-4, zzcd.zzo), new gd8(-12, zzcd.zzp), new gd8(-6, zzcd.zzk), new gd8(-11, zzcd.zzm), new gd8(-13, zzcd.zzq), new gd8(-14, zzcd.zzr), new gd8(-2, zzcd.zzl), new gd8(-7, zzcd.zzs), new gd8(-5, zzcd.zzt), new gd8(-9, zzcd.zzu), new gd8(-8, zzcd.zzE), new gd8(-15, zzcd.zzn), new gd8(-1, zzcd.zzv), new gd8(-3, zzcd.zzx), new gd8(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(zx6.b(15));
        zx6.d(linkedHashMap, gd8VarArr);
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
