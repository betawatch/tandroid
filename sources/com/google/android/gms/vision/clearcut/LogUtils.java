package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public class LogUtils {
    public static mfe zza(long j, int i, String str, String str2, List<kfe> list, iqf iqfVar) {
        cfe l = dfe.l();
        vee m = wee.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((wee) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((wee) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((wee) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((wee) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((wee) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((dfe) l.b).k(arrayList);
        ffe j3 = gfe.j();
        long j4 = iqfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((gfe) j3.b).l(j4);
        long j5 = iqfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((gfe) j3.b).k(j5);
        long j6 = iqfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((gfe) j3.b).m(j6);
        long j7 = iqfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((gfe) j3.b).n(j7);
        gfe gfeVar = (gfe) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((dfe) l.b).j(gfeVar);
        dfe dfeVar = (dfe) l.f();
        lfe k = mfe.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((mfe) k.b).j(dfeVar);
        return (mfe) k.f();
    }

    private static String zzb(Context context) {
        try {
            return fcd.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            p0f.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static nee zza(Context context) {
        mee k = nee.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((nee) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((nee) k.b).m(zzb);
        }
        return (nee) k.f();
    }
}
