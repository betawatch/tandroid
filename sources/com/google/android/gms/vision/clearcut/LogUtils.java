package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class LogUtils {
    public static b4h zza(long j, int i, String str, String str2, List<z3h> list, vei veiVar) {
        r3h l = s3h.l();
        k3h m = l3h.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((l3h) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((l3h) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((l3h) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((l3h) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((l3h) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((s3h) l.b).k(arrayList);
        u3h j3 = v3h.j();
        long j4 = veiVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((v3h) j3.b).l(j4);
        long j5 = veiVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((v3h) j3.b).k(j5);
        long j6 = veiVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((v3h) j3.b).m(j6);
        long j7 = veiVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((v3h) j3.b).n(j7);
        v3h v3hVar = (v3h) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((s3h) l.b).j(v3hVar);
        s3h s3hVar = (s3h) l.f();
        a4h k = b4h.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((b4h) k.b).j(s3hVar);
        return (b4h) k.f();
    }

    private static String zzb(Context context) {
        try {
            return a1g.a(context).a(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            dqh.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static c3h zza(Context context) {
        b3h k = c3h.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((c3h) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((c3h) k.b).m(zzb);
        }
        return (c3h) k.f();
    }
}
