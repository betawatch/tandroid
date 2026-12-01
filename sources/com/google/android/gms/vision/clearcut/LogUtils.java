package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class LogUtils {
    public static gce zza(long j, int i, String str, String str2, List<ece> list, cnf cnfVar) {
        wbe l = xbe.l();
        pbe m = qbe.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((qbe) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((qbe) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((qbe) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((qbe) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((qbe) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((xbe) l.b).k(arrayList);
        zbe j3 = ace.j();
        long j4 = cnfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ace) j3.b).l(j4);
        long j5 = cnfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ace) j3.b).k(j5);
        long j6 = cnfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ace) j3.b).m(j6);
        long j7 = cnfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ace) j3.b).n(j7);
        ace aceVar = (ace) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((xbe) l.b).j(aceVar);
        xbe xbeVar = (xbe) l.f();
        fce k = gce.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((gce) k.b).j(xbeVar);
        return (gce) k.f();
    }

    private static String zzb(Context context) {
        try {
            return a9d.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            wwe.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static hbe zza(Context context) {
        gbe k = hbe.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((hbe) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((hbe) k.b).m(zzb);
        }
        return (hbe) k.f();
    }
}
