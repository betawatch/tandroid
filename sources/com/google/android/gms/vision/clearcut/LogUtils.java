package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public class LogUtils {
    public static tfe zza(long j, int i, String str, String str2, List<rfe> list, qqf qqfVar) {
        jfe l = kfe.l();
        cfe m = dfe.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((dfe) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((dfe) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((dfe) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((dfe) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((dfe) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((kfe) l.b).k(arrayList);
        mfe j3 = nfe.j();
        long j4 = qqfVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((nfe) j3.b).l(j4);
        long j5 = qqfVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((nfe) j3.b).k(j5);
        long j6 = qqfVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((nfe) j3.b).m(j6);
        long j7 = qqfVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((nfe) j3.b).n(j7);
        nfe nfeVar = (nfe) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((kfe) l.b).j(nfeVar);
        kfe kfeVar = (kfe) l.f();
        sfe k = tfe.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((tfe) k.b).j(kfeVar);
        return (tfe) k.f();
    }

    private static String zzb(Context context) {
        try {
            return ncd.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            y0f.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static uee zza(Context context) {
        tee k = uee.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((uee) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((uee) k.b).m(zzb);
        }
        return (uee) k.f();
    }
}
