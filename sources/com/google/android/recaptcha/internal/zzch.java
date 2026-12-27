package com.google.android.recaptcha.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zzch {
    public zzch() {
        zzb();
    }

    public static final Set zza(Context context) {
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                linkedHashSet.add(zzvs.zzM);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(0)) {
                linkedHashSet.add(zzvs.zzN);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                linkedHashSet.add(zzvs.zzO);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(3)) {
                linkedHashSet.add(zzvs.zzP);
            }
            if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                linkedHashSet.add(zzvs.zzr);
            }
            return linkedHashSet;
        } catch (Exception unused) {
            return u94.a;
        }
    }

    private static final Map zzb() {
        gd8[] gd8VarArr = {new gd8(0, zzvs.zzb), new gd8(1, zzvs.zzc), new gd8(2, zzvs.zzd), new gd8(3, zzvs.zze), new gd8(4, zzvs.zzf), new gd8(5, zzvs.zzg), new gd8(6, zzvs.zzh), new gd8(7, zzvs.zzi), new gd8(8, zzvs.zzj), new gd8(9, zzvs.zzk), new gd8(10, zzvs.zzl), new gd8(11, zzvs.zzm), new gd8(12, zzvs.zzn), new gd8(13, zzvs.zzo), new gd8(14, zzvs.zzp), new gd8(15, zzvs.zzq)};
        LinkedHashMap linkedHashMap = new LinkedHashMap(zx6.b(16));
        zx6.d(linkedHashMap, gd8VarArr);
        linkedHashMap.put(17, zzvs.zzs);
        linkedHashMap.put(16, zzvs.zzr);
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            linkedHashMap.put(18, zzvs.zzt);
            linkedHashMap.put(19, zzvs.zzu);
            linkedHashMap.put(20, zzvs.zzv);
            linkedHashMap.put(21, zzvs.zzw);
        }
        if (i >= 29) {
            linkedHashMap.put(23, zzvs.zzy);
        }
        if (i >= 30) {
            linkedHashMap.put(25, zzvs.zzA);
        }
        if (i >= 31) {
            linkedHashMap.put(32, zzvs.zzH);
            linkedHashMap.put(29, zzvs.zzE);
        }
        if (i >= 33) {
            linkedHashMap.put(35, zzvs.zzK);
            linkedHashMap.put(34, zzvs.zzJ);
            linkedHashMap.put(33, zzvs.zzI);
        }
        return linkedHashMap;
    }
}
