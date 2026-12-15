package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        c68[] c68VarArr = {new c68(-4, zzcd.zzo), new c68(-12, zzcd.zzp), new c68(-6, zzcd.zzk), new c68(-11, zzcd.zzm), new c68(-13, zzcd.zzq), new c68(-14, zzcd.zzr), new c68(-2, zzcd.zzl), new c68(-7, zzcd.zzs), new c68(-5, zzcd.zzt), new c68(-9, zzcd.zzu), new c68(-8, zzcd.zzE), new c68(-15, zzcd.zzn), new c68(-1, zzcd.zzv), new c68(-3, zzcd.zzx), new c68(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(lr6.b(15));
        lr6.d(linkedHashMap, c68VarArr);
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
