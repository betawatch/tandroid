package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        oz7[] oz7VarArr = {new oz7(-4, zzcd.zzo), new oz7(-12, zzcd.zzp), new oz7(-6, zzcd.zzk), new oz7(-11, zzcd.zzm), new oz7(-13, zzcd.zzq), new oz7(-14, zzcd.zzr), new oz7(-2, zzcd.zzl), new oz7(-7, zzcd.zzs), new oz7(-5, zzcd.zzt), new oz7(-9, zzcd.zzu), new oz7(-8, zzcd.zzE), new oz7(-15, zzcd.zzn), new oz7(-1, zzcd.zzv), new oz7(-3, zzcd.zzx), new oz7(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(zl6.b(15));
        zl6.d(linkedHashMap, oz7VarArr);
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
