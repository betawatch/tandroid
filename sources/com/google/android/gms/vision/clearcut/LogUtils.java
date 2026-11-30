package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class LogUtils {
    public static k9e zza(long j, int i, String str, String str2, List<i9e> list, ikf ikfVar) {
        a9e l = b9e.l();
        t8e m = u8e.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((u8e) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((u8e) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((u8e) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((u8e) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((u8e) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((b9e) l.b).k(arrayList);
        d9e j3 = e9e.j();
        long j4 = ikfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((e9e) j3.b).l(j4);
        long j5 = ikfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((e9e) j3.b).k(j5);
        long j6 = ikfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((e9e) j3.b).m(j6);
        long j7 = ikfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((e9e) j3.b).n(j7);
        e9e e9eVar = (e9e) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((b9e) l.b).j(e9eVar);
        b9e b9eVar = (b9e) l.f();
        j9e k = k9e.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((k9e) k.b).j(b9eVar);
        return (k9e) k.f();
    }

    private static String zzb(Context context) {
        try {
            return e6d.a(context).a(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            qte.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static l8e zza(Context context) {
        k8e k = l8e.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((l8e) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((l8e) k.b).m(zzb);
        }
        return (l8e) k.f();
    }
}
