package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class LogUtils {
    public static she zza(long j, int i, String str, String str2, List<qhe> list, psf psfVar) {
        ihe l = jhe.l();
        bhe m = che.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((che) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((che) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((che) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((che) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((che) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((jhe) l.b).k(arrayList);
        lhe j3 = mhe.j();
        long j4 = psfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((mhe) j3.b).l(j4);
        long j5 = psfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((mhe) j3.b).k(j5);
        long j6 = psfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((mhe) j3.b).m(j6);
        long j7 = psfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((mhe) j3.b).n(j7);
        mhe mheVar = (mhe) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((jhe) l.b).j(mheVar);
        jhe jheVar = (jhe) l.f();
        rhe k = she.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((she) k.b).j(jheVar);
        return (she) k.f();
    }

    private static String zzb(Context context) {
        try {
            return led.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            x2f.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static tge zza(Context context) {
        sge k = tge.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((tge) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((tge) k.b).m(zzb);
        }
        return (tge) k.f();
    }
}
