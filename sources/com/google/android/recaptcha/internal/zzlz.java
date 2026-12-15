package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        f68[] f68VarArr = {new f68(-4, zzcd.zzo), new f68(-12, zzcd.zzp), new f68(-6, zzcd.zzk), new f68(-11, zzcd.zzm), new f68(-13, zzcd.zzq), new f68(-14, zzcd.zzr), new f68(-2, zzcd.zzl), new f68(-7, zzcd.zzs), new f68(-5, zzcd.zzt), new f68(-9, zzcd.zzu), new f68(-8, zzcd.zzE), new f68(-15, zzcd.zzn), new f68(-1, zzcd.zzv), new f68(-3, zzcd.zzx), new f68(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(nr6.b(15));
        nr6.d(linkedHashMap, f68VarArr);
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
