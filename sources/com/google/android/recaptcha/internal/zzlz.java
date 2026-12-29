package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        e88[] e88VarArr = {new e88(-4, zzcd.zzo), new e88(-12, zzcd.zzp), new e88(-6, zzcd.zzk), new e88(-11, zzcd.zzm), new e88(-13, zzcd.zzq), new e88(-14, zzcd.zzr), new e88(-2, zzcd.zzl), new e88(-7, zzcd.zzs), new e88(-5, zzcd.zzt), new e88(-9, zzcd.zzu), new e88(-8, zzcd.zzE), new e88(-15, zzcd.zzn), new e88(-1, zzcd.zzv), new e88(-3, zzcd.zzx), new e88(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(ws6.b(15));
        ws6.d(linkedHashMap, e88VarArr);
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
