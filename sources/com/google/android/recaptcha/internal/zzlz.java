package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        a28[] a28VarArr = {new a28(-4, zzcd.zzo), new a28(-12, zzcd.zzp), new a28(-6, zzcd.zzk), new a28(-11, zzcd.zzm), new a28(-13, zzcd.zzq), new a28(-14, zzcd.zzr), new a28(-2, zzcd.zzl), new a28(-7, zzcd.zzs), new a28(-5, zzcd.zzt), new a28(-9, zzcd.zzu), new a28(-8, zzcd.zzE), new a28(-15, zzcd.zzn), new a28(-1, zzcd.zzv), new a28(-3, zzcd.zzx), new a28(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(ao6.b(15));
        ao6.d(linkedHashMap, a28VarArr);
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
