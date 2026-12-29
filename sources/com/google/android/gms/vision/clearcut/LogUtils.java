package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class LogUtils {
    public static v7h zza(long j, int i, String str, String str2, List<t7h> list, pii piiVar) {
        l7h l = m7h.l();
        e7h m = f7h.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((f7h) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((f7h) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((f7h) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((f7h) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((f7h) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((m7h) l.b).k(arrayList);
        o7h j3 = p7h.j();
        long j4 = piiVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((p7h) j3.b).l(j4);
        long j5 = piiVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((p7h) j3.b).k(j5);
        long j6 = piiVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((p7h) j3.b).m(j6);
        long j7 = piiVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((p7h) j3.b).n(j7);
        p7h p7hVar = (p7h) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((m7h) l.b).j(p7hVar);
        m7h m7hVar = (m7h) l.f();
        u7h k = v7h.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((v7h) k.b).j(m7hVar);
        return (v7h) k.f();
    }

    private static String zzb(Context context) {
        try {
            return v4g.a(context).a(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            xth.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static w6h zza(Context context) {
        v6h k = w6h.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((w6h) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((w6h) k.b).m(zzb);
        }
        return (w6h) k.f();
    }
}
