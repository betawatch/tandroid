package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class LogUtils {
    public static fde zza(long j, int i, String str, String str2, List<dde> list, cof cofVar) {
        vce l = wce.l();
        oce m = pce.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((pce) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((pce) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((pce) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((pce) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((pce) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((wce) l.b).k(arrayList);
        yce j3 = zce.j();
        long j4 = cofVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((zce) j3.b).l(j4);
        long j5 = cofVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((zce) j3.b).k(j5);
        long j6 = cofVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((zce) j3.b).m(j6);
        long j7 = cofVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((zce) j3.b).n(j7);
        zce zceVar = (zce) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((wce) l.b).j(zceVar);
        wce wceVar = (wce) l.f();
        ede k = fde.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((fde) k.b).j(wceVar);
        return (fde) k.f();
    }

    private static String zzb(Context context) {
        try {
            return z9d.a(context).c(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            uxe.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static gce zza(Context context) {
        fce k = gce.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((gce) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((gce) k.b).m(zzb);
        }
        return (gce) k.f();
    }
}
