package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        e18[] e18VarArr = {new e18(-4, zzcd.zzo), new e18(-12, zzcd.zzp), new e18(-6, zzcd.zzk), new e18(-11, zzcd.zzm), new e18(-13, zzcd.zzq), new e18(-14, zzcd.zzr), new e18(-2, zzcd.zzl), new e18(-7, zzcd.zzs), new e18(-5, zzcd.zzt), new e18(-9, zzcd.zzu), new e18(-8, zzcd.zzE), new e18(-15, zzcd.zzn), new e18(-1, zzcd.zzv), new e18(-3, zzcd.zzx), new e18(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(vm6.b(15));
        vm6.d(linkedHashMap, e18VarArr);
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
