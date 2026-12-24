package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class LogUtils {
    public static ble zza(long j, int i, String str, String str2, List<zke> list, xvf xvfVar) {
        rke l = ske.l();
        kke m = lke.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((lke) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((lke) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((lke) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((lke) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((lke) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((ske) l.b).k(arrayList);
        uke j3 = vke.j();
        long j4 = xvfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((vke) j3.b).l(j4);
        long j5 = xvfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((vke) j3.b).k(j5);
        long j6 = xvfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((vke) j3.b).m(j6);
        long j7 = xvfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((vke) j3.b).n(j7);
        vke vkeVar = (vke) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((ske) l.b).j(vkeVar);
        ske skeVar = (ske) l.f();
        ale k = ble.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((ble) k.b).j(skeVar);
        return (ble) k.f();
    }

    private static String zzb(Context context) {
        try {
            return vhd.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            p5f.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static cke zza(Context context) {
        bke k = cke.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((cke) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((cke) k.b).m(zzb);
        }
        return (cke) k.f();
    }
}
