package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public class LogUtils {
    public static ehe zza(long j, int i, String str, String str2, List<che> list, bsf bsfVar) {
        uge l = vge.l();
        nge m = oge.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((oge) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((oge) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((oge) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((oge) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((oge) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((vge) l.b).k(arrayList);
        xge j3 = yge.j();
        long j4 = bsfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((yge) j3.b).l(j4);
        long j5 = bsfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((yge) j3.b).k(j5);
        long j6 = bsfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((yge) j3.b).m(j6);
        long j7 = bsfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((yge) j3.b).n(j7);
        yge ygeVar = (yge) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((vge) l.b).j(ygeVar);
        vge vgeVar = (vge) l.f();
        dhe k = ehe.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((ehe) k.b).j(vgeVar);
        return (ehe) k.f();
    }

    private static String zzb(Context context) {
        try {
            return ydd.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            j2f.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static fge zza(Context context) {
        ege k = fge.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((fge) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((fge) k.b).m(zzb);
        }
        return (fge) k.f();
    }
}
