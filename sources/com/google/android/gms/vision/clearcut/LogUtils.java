package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public class LogUtils {
    public static ete zza(long j, int i, String str, String str2, List<cte> list, y3g y3gVar) {
        use l = vse.l();
        nse m = ose.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ose) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ose) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ose) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((ose) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((ose) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((vse) l.b).k(arrayList);
        xse j3 = yse.j();
        long j4 = y3gVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((yse) j3.b).l(j4);
        long j5 = y3gVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((yse) j3.b).k(j5);
        long j6 = y3gVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((yse) j3.b).m(j6);
        long j7 = y3gVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((yse) j3.b).n(j7);
        yse yseVar = (yse) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((vse) l.b).j(yseVar);
        vse vseVar = (vse) l.f();
        dte k = ete.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((ete) k.b).j(vseVar);
        return (ete) k.f();
    }

    private static String zzb(Context context) {
        try {
            return cqd.a(context).c(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            xef.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static fse zza(Context context) {
        ese k = fse.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((fse) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((fse) k.b).m(zzb);
        }
        return (fse) k.f();
    }
}
