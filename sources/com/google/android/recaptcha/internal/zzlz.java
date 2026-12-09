package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        m58[] m58VarArr = {new m58(-4, zzcd.zzo), new m58(-12, zzcd.zzp), new m58(-6, zzcd.zzk), new m58(-11, zzcd.zzm), new m58(-13, zzcd.zzq), new m58(-14, zzcd.zzr), new m58(-2, zzcd.zzl), new m58(-7, zzcd.zzs), new m58(-5, zzcd.zzt), new m58(-9, zzcd.zzu), new m58(-8, zzcd.zzE), new m58(-15, zzcd.zzn), new m58(-1, zzcd.zzv), new m58(-3, zzcd.zzx), new m58(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(sq6.b(15));
        sq6.d(linkedHashMap, m58VarArr);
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
