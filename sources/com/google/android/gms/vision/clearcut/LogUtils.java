package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class LogUtils {
    public static vee zza(long j, int i, String str, String str2, List<tee> list, rpf rpfVar) {
        lee l = mee.l();
        eee m = fee.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((fee) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((fee) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((fee) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((fee) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((fee) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((mee) l.b).k(arrayList);
        oee j3 = pee.j();
        long j4 = rpfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((pee) j3.b).l(j4);
        long j5 = rpfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((pee) j3.b).k(j5);
        long j6 = rpfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((pee) j3.b).m(j6);
        long j7 = rpfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((pee) j3.b).n(j7);
        pee peeVar = (pee) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((mee) l.b).j(peeVar);
        mee meeVar = (mee) l.f();
        uee k = vee.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((vee) k.b).j(meeVar);
        return (vee) k.f();
    }

    private static String zzb(Context context) {
        try {
            return obd.a(context).c(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            lze.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static wde zza(Context context) {
        vde k = wde.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((wde) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((wde) k.b).m(zzb);
        }
        return (wde) k.f();
    }
}
