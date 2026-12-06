package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public class LogUtils {
    public static afe zza(long j, int i, String str, String str2, List<yee> list, xpf xpfVar) {
        qee l = ree.l();
        jee m = kee.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((kee) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((kee) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((kee) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((kee) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((kee) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((ree) l.b).k(arrayList);
        tee j3 = uee.j();
        long j4 = xpfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((uee) j3.b).l(j4);
        long j5 = xpfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((uee) j3.b).k(j5);
        long j6 = xpfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((uee) j3.b).m(j6);
        long j7 = xpfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((uee) j3.b).n(j7);
        uee ueeVar = (uee) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((ree) l.b).j(ueeVar);
        ree reeVar = (ree) l.f();
        zee k = afe.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((afe) k.b).j(reeVar);
        return (afe) k.f();
    }

    private static String zzb(Context context) {
        try {
            return ubd.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            pze.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static bee zza(Context context) {
        aee k = bee.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((bee) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((bee) k.b).m(zzb);
        }
        return (bee) k.f();
    }
}
