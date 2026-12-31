package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        u38[] u38VarArr = {new u38(-4, zzcd.zzo), new u38(-12, zzcd.zzp), new u38(-6, zzcd.zzk), new u38(-11, zzcd.zzm), new u38(-13, zzcd.zzq), new u38(-14, zzcd.zzr), new u38(-2, zzcd.zzl), new u38(-7, zzcd.zzs), new u38(-5, zzcd.zzt), new u38(-9, zzcd.zzu), new u38(-8, zzcd.zzE), new u38(-15, zzcd.zzn), new u38(-1, zzcd.zzv), new u38(-3, zzcd.zzx), new u38(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(bp6.b(15));
        bp6.d(linkedHashMap, u38VarArr);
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
