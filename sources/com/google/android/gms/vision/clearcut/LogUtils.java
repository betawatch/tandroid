package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public class LogUtils {
    public static yre zza(long j, int i, String str, String str2, List<wre> list, v2g v2gVar) {
        ore l = pre.l();
        hre m = ire.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ire) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ire) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ire) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ire) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((ire) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((pre) l.b).k(arrayList);
        rre j3 = sre.j();
        long j4 = v2gVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((sre) j3.b).l(j4);
        long j5 = v2gVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((sre) j3.b).k(j5);
        long j6 = v2gVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((sre) j3.b).m(j6);
        long j7 = v2gVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((sre) j3.b).n(j7);
        sre sreVar = (sre) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((pre) l.b).j(sreVar);
        pre preVar = (pre) l.f();
        xre k = yre.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((yre) k.b).j(preVar);
        return (yre) k.f();
    }

    private static String zzb(Context context) {
        try {
            return wod.a(context).c(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            sdf.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static zqe zza(Context context) {
        yqe k = zqe.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((zqe) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((zqe) k.b).m(zzb);
        }
        return (zqe) k.f();
    }
}
