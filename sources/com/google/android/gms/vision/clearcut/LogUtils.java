package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public class LogUtils {
    public static hce zza(long j, int i, String str, String str2, List<fce> list, dnf dnfVar) {
        xbe l = ybe.l();
        qbe m = rbe.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((rbe) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((rbe) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((rbe) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((rbe) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((rbe) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((ybe) l.b).k(arrayList);
        ace j3 = bce.j();
        long j4 = dnfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((bce) j3.b).l(j4);
        long j5 = dnfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((bce) j3.b).k(j5);
        long j6 = dnfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((bce) j3.b).m(j6);
        long j7 = dnfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((bce) j3.b).n(j7);
        bce bceVar = (bce) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((ybe) l.b).j(bceVar);
        ybe ybeVar = (ybe) l.f();
        gce k = hce.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((hce) k.b).j(ybeVar);
        return (hce) k.f();
    }

    private static String zzb(Context context) {
        try {
            return b9d.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            xwe.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static ibe zza(Context context) {
        hbe k = ibe.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((ibe) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((ibe) k.b).m(zzb);
        }
        return (ibe) k.f();
    }
}
