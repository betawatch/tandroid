package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        m68[] m68VarArr = {new m68(-4, zzcd.zzo), new m68(-12, zzcd.zzp), new m68(-6, zzcd.zzk), new m68(-11, zzcd.zzm), new m68(-13, zzcd.zzq), new m68(-14, zzcd.zzr), new m68(-2, zzcd.zzl), new m68(-7, zzcd.zzs), new m68(-5, zzcd.zzt), new m68(-9, zzcd.zzu), new m68(-8, zzcd.zzE), new m68(-15, zzcd.zzn), new m68(-1, zzcd.zzv), new m68(-3, zzcd.zzx), new m68(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(pr6.b(15));
        pr6.d(linkedHashMap, m68VarArr);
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
