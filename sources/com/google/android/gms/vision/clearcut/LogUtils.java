package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public class LogUtils {
    public static ebe zza(long j, int i, String str, String str2, List<cbe> list, amf amfVar) {
        uae l = vae.l();
        nae m = oae.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((oae) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((oae) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((oae) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((oae) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((oae) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((vae) l.b).k(arrayList);
        xae j3 = yae.j();
        long j4 = amfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((yae) j3.b).l(j4);
        long j5 = amfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((yae) j3.b).k(j5);
        long j6 = amfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((yae) j3.b).m(j6);
        long j7 = amfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((yae) j3.b).n(j7);
        yae yaeVar = (yae) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((vae) l.b).j(yaeVar);
        vae vaeVar = (vae) l.f();
        dbe k = ebe.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((ebe) k.b).j(vaeVar);
        return (ebe) k.f();
    }

    private static String zzb(Context context) {
        try {
            return x7d.a(context).e(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            qve.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static fae zza(Context context) {
        eae k = fae.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((fae) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((fae) k.b).m(zzb);
        }
        return (fae) k.f();
    }
}
