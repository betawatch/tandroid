// default package

import android.media.ResourceBusyException;
import android.media.UnsupportedSchemeException;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class md3 implements qu3 {
    public final Set E;
    public int F;
    public z84 G;
    public jd3 H;
    public jd3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public vq8 M;
    public volatile d1 N;
    public final UUID a;
    public final nm4 b;
    public final sl4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final a57 n;
    public final llf r;
    public final cq6 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public md3(UUID uuid, sl4 sl4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, llf llfVar) {
        uuid.getClass();
        vaf.e("Use C.CLEARKEY_UUID instead", !x61.c.equals(uuid));
        this.a = uuid;
        this.b = wv4.d;
        this.c = sl4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = llfVar;
        this.n = new a57((byte) 19);
        this.s = new cq6(this, (byte) 23);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(jd3 jd3Var) {
        jd3Var.p();
        if (jd3Var.p != 1) {
            return false;
        }
        ju3 g = jd3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || yxe.c(cause);
    }

    public static ArrayList h(iu3 iu3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(iu3Var.d);
        for (int i = 0; i < iu3Var.d; i++) {
            hu3 hu3Var = iu3Var.a[i];
            if ((hu3Var.a(uuid) || (x61.d.equals(uuid) && hu3Var.a(x61.c))) && (hu3Var.e != null || z)) {
                arrayList.add(hu3Var);
            }
        }
        return arrayList;
    }

    @Override // qu3
    public final void a() {
        z84 eyfVar;
        j(true);
        int i = this.F;
        this.F = i + 1;
        if (i != 0) {
            return;
        }
        if (this.G == null) {
            UUID uuid = this.a;
            this.b.getClass();
            try {
                try {
                    eyfVar = new wv4(uuid);
                } catch (inc unused) {
                    rtd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    eyfVar = new eyf((byte) 18);
                }
                this.G = eyfVar;
                eyfVar.p(new d65(this));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new inc(e);
            } catch (Exception e2) {
                throw new inc(e2);
            }
        }
        if (this.w == -9223372036854775807L) {
            return;
        }
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.x;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((jd3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (uv4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ku3 b(Looper looper, nu3 nu3Var, is4 is4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        iu3 iu3Var = is4Var.x;
        int i = 0;
        jd3 jd3Var = null;
        if (iu3Var == null) {
            int h = yn7.h(is4Var.t);
            z84 z84Var = this.G;
            z84Var.getClass();
            if (z84Var.w() == 2) {
                HashSet hashSet = q07.a;
            }
            int[] iArr = this.f;
            while (true) {
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == h) {
                    break;
                }
                i++;
            }
            if (i != -1 && z84Var.w() != 1) {
                jd3 jd3Var2 = this.H;
                if (jd3Var2 == null) {
                    jv5 jv5Var = lv5.b;
                    jd3 g = g(gk9.e, true, null, z);
                    this.x.add(g);
                    this.H = g;
                } else {
                    jd3Var2.d(null);
                }
                return this.H;
            }
            return null;
        }
        if (this.L == null) {
            arrayList = h(iu3Var, this.a, false);
            if (arrayList.isEmpty()) {
                kd3 kd3Var = new kd3("Media does not support uuid: " + this.a);
                rtd.d("DefaultDrmSessionMgr", "DRM error", kd3Var);
                if (nu3Var != null) {
                    nu3Var.d(kd3Var);
                }
                return new q74(new ju3(6003, kd3Var));
            }
        } else {
            arrayList = null;
        }
        if (this.e) {
            ArrayList arrayList2 = this.x;
            int size = arrayList2.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList2.get(i2);
                i2++;
                jd3 jd3Var3 = (jd3) obj;
                if (Objects.equals(jd3Var3.a, arrayList)) {
                    jd3Var = jd3Var3;
                    break;
                }
            }
        } else {
            jd3Var = this.I;
        }
        if (jd3Var != null) {
            jd3Var.d(nu3Var);
            return jd3Var;
        }
        jd3 g2 = g(arrayList, false, nu3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // qu3
    public final ku3 c(nu3 nu3Var, is4 is4Var) {
        j(false);
        vaf.p(this.F > 0);
        this.J.getClass();
        return b(this.J, nu3Var, is4Var, true);
    }

    @Override // qu3
    public final pu3 e(nu3 nu3Var, is4 is4Var) {
        vaf.p(this.F > 0);
        this.J.getClass();
        ld3 ld3Var = new ld3(this, nu3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new qy2(ld3Var, is4Var, (byte) 24));
        return ld3Var;
    }

    public final jd3 f(List list, boolean z, nu3 nu3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        z84 z84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        vq8 vq8Var = this.M;
        vq8Var.getClass();
        jd3 jd3Var = new jd3(this.a, z84Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, vq8Var);
        jd3Var.d(nu3Var);
        if (this.w != -9223372036854775807L) {
            jd3Var.d(null);
        }
        return jd3Var;
    }

    public final jd3 g(List list, boolean z, nu3 nu3Var, boolean z2) {
        jd3 f = f(list, z, nu3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            xmc it = xv5.q(set).iterator();
            while (it.hasNext()) {
                ((ku3) it.next()).c(null);
            }
            f.c(nu3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, nu3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                xmc it2 = xv5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((ld3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    xmc it3 = xv5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((ku3) it3.next()).c(null);
                    }
                }
                f.c(nu3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, nu3Var);
            }
        }
        return f;
    }

    public final void i() {
        if (this.G != null && this.F == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            z84 z84Var = this.G;
            z84Var.getClass();
            z84Var.release();
            this.G = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.J == null) {
            rtd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            rtd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // qu3
    public final void q(Looper looper, vq8 vq8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                vaf.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = vq8Var;
    }

    @Override // qu3
    public final void release() {
        j(true);
        int i = this.F - 1;
        this.F = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((jd3) arrayList.get(i2)).c(null);
            }
        }
        xmc it = xv5.q(this.y).iterator();
        while (it.hasNext()) {
            ((ld3) it.next()).release();
        }
        i();
    }

    @Override // qu3
    public final int v(is4 is4Var) {
        j(false);
        z84 z84Var = this.G;
        z84Var.getClass();
        int w = z84Var.w();
        iu3 iu3Var = is4Var.x;
        if (iu3Var == null) {
            int h = yn7.h(is4Var.t);
            int i = 0;
            while (true) {
                int[] iArr = this.f;
                if (i >= iArr.length) {
                    i = -1;
                    break;
                }
                if (iArr[i] == h) {
                    break;
                }
                i++;
            }
            if (i == -1) {
                return 0;
            }
        } else if (this.L == null) {
            UUID uuid = this.a;
            if (h(iu3Var, uuid, true).isEmpty()) {
                if (iu3Var.d == 1 && iu3Var.a[0].a(x61.c)) {
                    rtd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = iu3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return w;
    }
}
