package com.google.android.recaptcha.internal;

import android.os.Build;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zzlz {
    public static final Map zza() {
        i68[] i68VarArr = {new i68(-4, zzcd.zzo), new i68(-12, zzcd.zzp), new i68(-6, zzcd.zzk), new i68(-11, zzcd.zzm), new i68(-13, zzcd.zzq), new i68(-14, zzcd.zzr), new i68(-2, zzcd.zzl), new i68(-7, zzcd.zzs), new i68(-5, zzcd.zzt), new i68(-9, zzcd.zzu), new i68(-8, zzcd.zzE), new i68(-15, zzcd.zzn), new i68(-1, zzcd.zzv), new i68(-3, zzcd.zzx), new i68(-10, zzcd.zzy)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(qr6.b(15));
        qr6.d(linkedHashMap, i68VarArr);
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
