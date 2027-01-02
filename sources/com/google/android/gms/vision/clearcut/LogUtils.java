package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public class LogUtils {
    public static cfh zza(long j, int i, String str, String str2, List<afh> list, tpi tpiVar) {
        seh l = teh.l();
        leh m = meh.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((meh) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((meh) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((meh) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((meh) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((meh) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((teh) l.b).k(arrayList);
        veh j3 = weh.j();
        long j4 = tpiVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((weh) j3.b).l(j4);
        long j5 = tpiVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((weh) j3.b).k(j5);
        long j6 = tpiVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((weh) j3.b).m(j6);
        long j7 = tpiVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((weh) j3.b).n(j7);
        weh wehVar = (weh) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((teh) l.b).j(wehVar);
        teh tehVar = (teh) l.f();
        bfh k = cfh.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((cfh) k.b).j(tehVar);
        return (cfh) k.f();
    }

    private static String zzb(Context context) {
        try {
            return hcg.a(context).e(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            a2i.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static deh zza(Context context) {
        ceh k = deh.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((deh) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((deh) k.b).m(zzb);
        }
        return (deh) k.f();
    }
}
