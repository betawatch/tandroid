package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public class LogUtils {
    public static qhe zza(long j, int i, String str, String str2, List<ohe> list, nsf nsfVar) {
        ghe l = hhe.l();
        zge m = ahe.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ahe) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ahe) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ahe) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ahe) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((ahe) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((hhe) l.b).k(arrayList);
        jhe j3 = khe.j();
        long j4 = nsfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((khe) j3.b).l(j4);
        long j5 = nsfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((khe) j3.b).k(j5);
        long j6 = nsfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((khe) j3.b).m(j6);
        long j7 = nsfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((khe) j3.b).n(j7);
        khe kheVar = (khe) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((hhe) l.b).j(kheVar);
        hhe hheVar = (hhe) l.f();
        phe k = qhe.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((qhe) k.b).j(hheVar);
        return (qhe) k.f();
    }

    private static String zzb(Context context) {
        try {
            return jed.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            v2f.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static rge zza(Context context) {
        qge k = rge.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((rge) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((rge) k.b).m(zzb);
        }
        return (rge) k.f();
    }
}
