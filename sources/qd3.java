// default package

import android.net.Uri;
import android.os.SystemClock;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qd3 {
    public final zl5 a;
    public final HashMap b;
    public final boolean c;
    public final /* synthetic */ rd3 d;

    public qd3(rd3 rd3Var, zl5 zl5Var, boolean z) {
        this.d = rd3Var;
        this.a = zl5Var;
        HashMap hashMap = new HashMap();
        rhc it = zl5Var.a().iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Uri uri = (Uri) zl5Var.b.get(str);
            uri.getClass();
            hashMap.put(uri, new pd3(this.d, uri, str));
        }
        this.b = hashMap;
        this.c = z;
    }

    public final boolean a(long j, Uri uri, String str) {
        Uri uri2;
        HashMap hashMap = this.b;
        u4f.p(hashMap.containsKey(uri));
        pd3 pd3Var = (pd3) hashMap.get(uri);
        pd3Var.getClass();
        pd3Var.r = SystemClock.elapsedRealtime() + j;
        rd3 rd3Var = this.d;
        dl5 dl5Var = rd3Var.y;
        if ((!(dl5Var != null && dl5Var.k && str == null) && f(str, false)) || !((uri2 = rd3Var.I) == null || uri.equals(uri2))) {
            return true;
        }
        ys5 ys5Var = rd3Var.E;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        for (int i = 0; i < ys5Var.size(); i++) {
            Uri b = ((zl5) ys5Var.get(i)).b();
            qd3 qd3Var = (qd3) rd3Var.d.get(b);
            qd3Var.getClass();
            if (!qd3Var.c(elapsedRealtime, b)) {
                rd3Var.I = b;
                qd3Var.d(b, rd3Var.d(b));
                return true;
            }
        }
        return false;
    }

    public final ol5 b(Uri uri) {
        HashMap hashMap = this.b;
        u4f.p(hashMap.containsKey(uri));
        pd3 pd3Var = (pd3) hashMap.get(uri);
        pd3Var.getClass();
        return pd3Var.e;
    }

    public final boolean c(long j, Uri uri) {
        HashMap hashMap = this.b;
        u4f.p(hashMap.containsKey(uri));
        pd3 pd3Var = (pd3) hashMap.get(uri);
        pd3Var.getClass();
        return j <= pd3Var.r;
    }

    public final void d(Uri uri, Uri uri2) {
        HashMap hashMap = this.b;
        u4f.p(hashMap.containsKey(uri));
        pd3 pd3Var = (pd3) hashMap.get(uri);
        pd3Var.getClass();
        pd3Var.c(uri2);
    }

    public final void e(Uri uri, boolean z) {
        HashMap hashMap = this.b;
        u4f.p(hashMap.containsKey(uri));
        pd3 pd3Var = (pd3) hashMap.get(uri);
        pd3Var.getClass();
        pd3Var.c(z ? pd3Var.a() : pd3Var.a);
    }

    public final boolean f(String str, boolean z) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        zl5 zl5Var = this.a;
        HashMap hashMap = this.b;
        if (str == null) {
            Iterator it = hashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    str = null;
                    break;
                }
                pd3 pd3Var = (pd3) it.next();
                if (!pd3Var.b.contains(zl5Var.d) && elapsedRealtime > pd3Var.r) {
                    str = (String) pd3Var.b.iterator().next();
                    break;
                }
            }
        } else {
            for (pd3 pd3Var2 : hashMap.values()) {
                if (pd3Var2.b.contains(str)) {
                    pd3Var2.r = 0L;
                }
            }
        }
        if (str == null) {
            return false;
        }
        Uri b = zl5Var.b();
        u4f.p(zl5Var.b.containsKey(str));
        zl5Var.d = str;
        Uri b2 = zl5Var.b();
        rd3 rd3Var = this.d;
        if (b.equals(rd3Var.I)) {
            rd3Var.h(b2, z);
        }
        pd3 pd3Var3 = (pd3) hashMap.get(b);
        pd3Var3.getClass();
        pd3 pd3Var4 = (pd3) hashMap.get(b2);
        pd3Var4.getClass();
        pd3Var4.x = pd3Var3.x;
        pd3Var3.x = false;
        return true;
    }
}
