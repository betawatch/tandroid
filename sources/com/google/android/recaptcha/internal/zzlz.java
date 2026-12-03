package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        q28[] q28VarArr = {new q28(-4, zzcd.zzo), new q28(-12, zzcd.zzp), new q28(-6, zzcd.zzk), new q28(-11, zzcd.zzm), new q28(-13, zzcd.zzq), new q28(-14, zzcd.zzr), new q28(-2, zzcd.zzl), new q28(-7, zzcd.zzs), new q28(-5, zzcd.zzt), new q28(-9, zzcd.zzu), new q28(-8, zzcd.zzE), new q28(-15, zzcd.zzn), new q28(-1, zzcd.zzv), new q28(-3, zzcd.zzx), new q28(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(vo6.b(15));
        vo6.d(linkedHashMap, q28VarArr);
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
