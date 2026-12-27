package com.google.android.gms.vision.clearcut;

import android.content.Context;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public class LogUtils {
    public static ecg zza(long j, int i, String str, String str2, List<ccg> list, ymh ymhVar) {
        ubg l = vbg.l();
        nbg m = obg.m();
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((obg) m.b).l(str2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((obg) m.b).j(j);
        long j2 = i;
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((obg) m.b).n(j2);
        if (m.c) {
            m.d();
            m.c = false;
        }
        ((obg) m.b).k(list);
        ArrayList arrayList = new ArrayList();
        arrayList.add((obg) m.f());
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((vbg) l.b).k(arrayList);
        xbg j3 = ybg.j();
        long j4 = ymhVar.b;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ybg) j3.b).l(j4);
        long j5 = ymhVar.a;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ybg) j3.b).k(j5);
        long j6 = ymhVar.c;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ybg) j3.b).m(j6);
        long j7 = ymhVar.d;
        if (j3.c) {
            j3.d();
            j3.c = false;
        }
        ((ybg) j3.b).n(j7);
        ybg ybgVar = (ybg) j3.f();
        if (l.c) {
            l.d();
            l.c = false;
        }
        ((vbg) l.b).j(ybgVar);
        vbg vbgVar = (vbg) l.f();
        dcg k = ecg.k();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((ecg) k.b).j(vbgVar);
        return (ecg) k.f();
    }

    private static String zzb(Context context) {
        try {
            return b9f.a(context).b(0, context.getPackageName()).versionName;
        } catch (PackageManager.NameNotFoundException e) {
            yxg.a(e, "Unable to find calling package info for %s", context.getPackageName());
            return null;
        }
    }

    public static fbg zza(Context context) {
        ebg k = fbg.k();
        String packageName = context.getPackageName();
        if (k.c) {
            k.d();
            k.c = false;
        }
        ((fbg) k.b).j(packageName);
        String zzb = zzb(context);
        if (zzb != null) {
            if (k.c) {
                k.d();
                k.c = false;
            }
            ((fbg) k.b).m(zzb);
        }
        return (fbg) k.f();
    }
}
