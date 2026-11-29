package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class LogUtils {
    public static y9e zza(long j, int i, String str, String str2, List<w9e> list, ukf ukfVar) {
        o9e l = p9e.l();
        h9e m = i9e.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((i9e) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((i9e) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((i9e) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((i9e) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((i9e) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((p9e) l.b).k(arrayList);
        r9e j3 = s9e.j();
        long j4 = ukfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((s9e) j3.b).l(j4);
        long j5 = ukfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((s9e) j3.b).k(j5);
        long j6 = ukfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((s9e) j3.b).m(j6);
        long j7 = ukfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((s9e) j3.b).n(j7);
        s9e s9eVar = (s9e) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((p9e) l.b).j(s9eVar);
        p9e p9eVar = (p9e) l.f();
        x9e k = y9e.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((y9e) k.b).j(p9eVar);
        return (y9e) k.f();
    }

    private static String zzb(Context context) {
        try {
            return r6d.a(context).e(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            gue.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static z8e zza(Context context) {
        y8e k = z8e.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((z8e) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((z8e) k.b).m(zzb);
        }
        return (z8e) k.f();
    }
}
