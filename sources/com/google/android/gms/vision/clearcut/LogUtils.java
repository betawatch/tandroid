package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class LogUtils {
    public static jfh zza(long j, int i, String str, String str2, List<hfh> list, aqi aqiVar) {
        zeh l = afh.l();
        seh m = teh.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((teh) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((teh) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((teh) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((teh) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((teh) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((afh) l.b).k(arrayList);
        cfh j3 = dfh.j();
        long j4 = aqiVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((dfh) j3.b).l(j4);
        long j5 = aqiVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((dfh) j3.b).k(j5);
        long j6 = aqiVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((dfh) j3.b).m(j6);
        long j7 = aqiVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((dfh) j3.b).n(j7);
        dfh dfhVar = (dfh) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((afh) l.b).j(dfhVar);
        afh afhVar = (afh) l.f();
        ifh k = jfh.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((jfh) k.b).j(afhVar);
        return (jfh) k.f();
    }

    private static String zzb(Context context) {
        try {
            return kcg.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            a2i.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static keh zza(Context context) {
        jeh k = keh.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((keh) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((keh) k.b).m(zzb);
        }
        return (keh) k.f();
    }
}
