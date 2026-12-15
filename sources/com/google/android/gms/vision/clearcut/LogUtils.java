package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public class LogUtils {
    public static ohe zza(long j, int i, String str, String str2, List<mhe> list, lsf lsfVar) {
        ehe l = fhe.l();
        xge m = yge.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((yge) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((yge) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((yge) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((yge) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((yge) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((fhe) l.b).k(arrayList);
        hhe j3 = ihe.j();
        long j4 = lsfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ihe) j3.b).l(j4);
        long j5 = lsfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ihe) j3.b).k(j5);
        long j6 = lsfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ihe) j3.b).m(j6);
        long j7 = lsfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ihe) j3.b).n(j7);
        ihe iheVar = (ihe) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((fhe) l.b).j(iheVar);
        fhe fheVar = (fhe) l.f();
        nhe k = ohe.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((ohe) k.b).j(fheVar);
        return (ohe) k.f();
    }

    private static String zzb(Context context) {
        try {
            return hed.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            t2f.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static pge zza(Context context) {
        oge k = pge.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((pge) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((pge) k.b).m(zzb);
        }
        return (pge) k.f();
    }
}
