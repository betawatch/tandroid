package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class LogUtils {
    public static nue zza(long j, int i, String str, String str2, List<lue> list, h5g h5gVar) {
        due l = eue.l();
        wte m = xte.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((xte) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((xte) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((xte) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((xte) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((xte) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((eue) l.b).k(arrayList);
        gue j3 = hue.j();
        long j4 = h5gVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((hue) j3.b).l(j4);
        long j5 = h5gVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((hue) j3.b).k(j5);
        long j6 = h5gVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((hue) j3.b).m(j6);
        long j7 = h5gVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((hue) j3.b).n(j7);
        hue hueVar = (hue) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((eue) l.b).j(hueVar);
        eue eueVar = (eue) l.f();
        mue k = nue.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((nue) k.b).j(eueVar);
        return (nue) k.f();
    }

    private static String zzb(Context context) {
        try {
            return lrd.a(context).c(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            fgf.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static ote zza(Context context) {
        nte k = ote.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((ote) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((ote) k.b).m(zzb);
        }
        return (ote) k.f();
    }
}
