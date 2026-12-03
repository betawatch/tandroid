package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        p28[] p28VarArr = {new p28(-4, zzcd.zzo), new p28(-12, zzcd.zzp), new p28(-6, zzcd.zzk), new p28(-11, zzcd.zzm), new p28(-13, zzcd.zzq), new p28(-14, zzcd.zzr), new p28(-2, zzcd.zzl), new p28(-7, zzcd.zzs), new p28(-5, zzcd.zzt), new p28(-9, zzcd.zzu), new p28(-8, zzcd.zzE), new p28(-15, zzcd.zzn), new p28(-1, zzcd.zzv), new p28(-3, zzcd.zzx), new p28(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(to6.b(15));
        to6.d(linkedHashMap, p28VarArr);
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
