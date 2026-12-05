package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        y38[] y38VarArr = {new y38(-4, zzcd.zzo), new y38(-12, zzcd.zzp), new y38(-6, zzcd.zzk), new y38(-11, zzcd.zzm), new y38(-13, zzcd.zzq), new y38(-14, zzcd.zzr), new y38(-2, zzcd.zzl), new y38(-7, zzcd.zzs), new y38(-5, zzcd.zzt), new y38(-9, zzcd.zzu), new y38(-8, zzcd.zzE), new y38(-15, zzcd.zzn), new y38(-1, zzcd.zzv), new y38(-3, zzcd.zzx), new y38(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(fp6.b(15));
        fp6.d(linkedHashMap, y38VarArr);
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
