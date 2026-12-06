package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        e48[] e48VarArr = {new e48(-4, zzcd.zzo), new e48(-12, zzcd.zzp), new e48(-6, zzcd.zzk), new e48(-11, zzcd.zzm), new e48(-13, zzcd.zzq), new e48(-14, zzcd.zzr), new e48(-2, zzcd.zzl), new e48(-7, zzcd.zzs), new e48(-5, zzcd.zzt), new e48(-9, zzcd.zzu), new e48(-8, zzcd.zzE), new e48(-15, zzcd.zzn), new e48(-1, zzcd.zzv), new e48(-3, zzcd.zzx), new e48(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(lp6.b(15));
        lp6.d(linkedHashMap, e48VarArr);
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
