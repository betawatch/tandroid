package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        ld8[] ld8VarArr = {new ld8(-4, zzcd.zzo), new ld8(-12, zzcd.zzp), new ld8(-6, zzcd.zzk), new ld8(-11, zzcd.zzm), new ld8(-13, zzcd.zzq), new ld8(-14, zzcd.zzr), new ld8(-2, zzcd.zzl), new ld8(-7, zzcd.zzs), new ld8(-5, zzcd.zzt), new ld8(-9, zzcd.zzu), new ld8(-8, zzcd.zzE), new ld8(-15, zzcd.zzn), new ld8(-1, zzcd.zzv), new ld8(-3, zzcd.zzx), new ld8(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(fy6.b(15));
        fy6.d(linkedHashMap, ld8VarArr);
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
