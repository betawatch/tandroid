package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        v08[] v08VarArr = {new v08(-4, zzcd.zzo), new v08(-12, zzcd.zzp), new v08(-6, zzcd.zzk), new v08(-11, zzcd.zzm), new v08(-13, zzcd.zzq), new v08(-14, zzcd.zzr), new v08(-2, zzcd.zzl), new v08(-7, zzcd.zzs), new v08(-5, zzcd.zzt), new v08(-9, zzcd.zzu), new v08(-8, zzcd.zzE), new v08(-15, zzcd.zzn), new v08(-1, zzcd.zzv), new v08(-3, zzcd.zzx), new v08(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(dn6.b(15));
        dn6.d(linkedHashMap, v08VarArr);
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
