package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class LogUtils {
    public static tdg zza(long j, int i, String str, String str2, List<rdg> list, noh nohVar) {
        jdg l = kdg.l();
        cdg m = ddg.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ddg) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ddg) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ddg) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ddg) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((ddg) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((kdg) l.b).k(arrayList);
        mdg j3 = ndg.j();
        long j4 = nohVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ndg) j3.b).l(j4);
        long j5 = nohVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ndg) j3.b).k(j5);
        long j6 = nohVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ndg) j3.b).m(j6);
        long j7 = nohVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ndg) j3.b).n(j7);
        ndg ndgVar = (ndg) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((kdg) l.b).j(ndgVar);
        kdg kdgVar = (kdg) l.f();
        sdg k = tdg.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((tdg) k.b).j(kdgVar);
        return (tdg) k.f();
    }

    private static String zzb(Context context) {
        try {
            return qaf.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            mzg.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static ucg zza(Context context) {
        tcg k = ucg.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((ucg) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((ucg) k.b).m(zzb);
        }
        return (ucg) k.f();
    }
}
