package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public class LogUtils {
    public static gde zza(long j, int i, String str, String str2, List<ede> list, dof dofVar) {
        wce l = xce.l();
        pce m = qce.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((qce) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((qce) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((qce) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((qce) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((qce) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((xce) l.b).k(arrayList);
        zce j3 = ade.j();
        long j4 = dofVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ade) j3.b).l(j4);
        long j5 = dofVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ade) j3.b).k(j5);
        long j6 = dofVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ade) j3.b).m(j6);
        long j7 = dofVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ade) j3.b).n(j7);
        ade adeVar = (ade) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((xce) l.b).j(adeVar);
        xce xceVar = (xce) l.f();
        fde k = gde.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((gde) k.b).j(xceVar);
        return (gde) k.f();
    }

    private static String zzb(Context context) {
        try {
            return aad.a(context).c(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            vxe.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static hce zza(Context context) {
        gce k = hce.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((hce) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((hce) k.b).m(zzb);
        }
        return (hce) k.f();
    }
}
