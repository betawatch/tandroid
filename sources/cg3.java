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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class cg3 implements ey3 {
    public final Set H;
    public int I;
    public ad4 J;
    public yf3 K;
    public yf3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public ew8 P;
    public volatile c1 Q;
    public final UUID a;
    public final zq4 b;
    public final lq4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final ea7 n;
    public final jgg r;
    public final h3a s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public cg3(UUID uuid, lq4 lq4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, jgg jggVar) {
        uuid.getClass();
        v2h.e("Use C.CLEARKEY_UUID instead", !k81.c.equals(uuid));
        this.a = uuid;
        this.b = q05.d;
        this.c = lq4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = jggVar;
        this.n = new ea7((byte) 21);
        this.s = new h3a((Object) this, (byte) 29);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean b(yf3 yf3Var) {
        yf3Var.p();
        if (yf3Var.p != 1) {
            return false;
        }
        xx3 g = yf3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || dqg.c(cause);
    }

    public static ArrayList h(wx3 wx3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(wx3Var.d);
        for (int i = 0; i < wx3Var.d; i++) {
            vx3 vx3Var = wx3Var.a[i];
            if ((vx3Var.a(uuid) || (k81.d.equals(uuid) && vx3Var.a(k81.c))) && (vx3Var.e != null || z)) {
                arrayList.add(vx3Var);
            }
        }
        return arrayList;
    }

    @Override // ey3
    public final int B0(bx4 bx4Var) {
        j(false);
        ad4 ad4Var = this.J;
        ad4Var.getClass();
        int z = ad4Var.z();
        wx3 wx3Var = bx4Var.x;
        if (wx3Var == null) {
            int h = ht7.h(bx4Var.t);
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
        } else if (this.O == null) {
            UUID uuid = this.a;
            if (h(wx3Var, uuid, true).isEmpty()) {
                if (wx3Var.d == 1 && wx3Var.a[0].a(k81.c)) {
                    flf.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = wx3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return z;
    }

    @Override // ey3
    public final void N(Looper looper, ew8 ew8Var) {
        synchronized (this) {
            Looper looper2 = this.M;
            if (looper2 == null) {
                this.M = looper;
                this.N = new Handler(looper);
            } else {
                v2h.q(looper2 == looper);
                this.N.getClass();
            }
        }
        this.P = ew8Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (o05.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yx3 a(Looper looper, by3 by3Var, bx4 bx4Var, boolean z) {
        ArrayList arrayList;
        if (this.Q == null) {
            this.Q = new c1(this, looper, (byte) 3);
        }
        wx3 wx3Var = bx4Var.x;
        int i = 0;
        yf3 yf3Var = null;
        if (wx3Var == null) {
            int h = ht7.h(bx4Var.t);
            ad4 ad4Var = this.J;
            ad4Var.getClass();
            if (ad4Var.z() == 2) {
                HashSet hashSet = y57.a;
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
            if (i != -1 && ad4Var.z() != 1) {
                yf3 yf3Var2 = this.K;
                if (yf3Var2 == null) {
                    uv4 uv4Var = r06.b;
                    yf3 e = e(up9.e, true, null, z);
                    this.x.add(e);
                    this.K = e;
                } else {
                    yf3Var2.d(null);
                }
                return this.K;
            }
            return null;
        }
        if (this.O == null) {
            arrayList = h(wx3Var, this.a, false);
            if (arrayList.isEmpty()) {
                zf3 zf3Var = new zf3("Media does not support uuid: " + this.a);
                flf.e("DefaultDrmSessionMgr", "DRM error", zf3Var);
                if (by3Var != null) {
                    by3Var.d(zf3Var);
                }
                return new ob4(new xx3(6003, zf3Var));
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
                yf3 yf3Var3 = (yf3) obj;
                if (Objects.equals(yf3Var3.a, arrayList)) {
                    yf3Var = yf3Var3;
                    break;
                }
            }
        } else {
            yf3Var = this.L;
        }
        if (yf3Var != null) {
            yf3Var.d(by3Var);
            return yf3Var;
        }
        yf3 e2 = e(arrayList, false, by3Var, z);
        if (!this.e) {
            this.L = e2;
        }
        this.x.add(e2);
        return e2;
    }

    public final yf3 c(List list, boolean z, by3 by3Var) {
        this.J.getClass();
        boolean z2 = this.h | z;
        ad4 ad4Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        ew8 ew8Var = this.P;
        ew8Var.getClass();
        yf3 yf3Var = new yf3(this.a, ad4Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, ew8Var);
        yf3Var.d(by3Var);
        if (this.w != -9223372036854775807L) {
            yf3Var.d(null);
        }
        return yf3Var;
    }

    @Override // ey3
    public final void d() {
        ad4 tfhVar;
        j(true);
        int i = this.I;
        this.I = i + 1;
        if (i != 0) {
            return;
        }
        if (this.J == null) {
            UUID uuid = this.a;
            this.b.getClass();
            try {
                try {
                    tfhVar = new q05(uuid);
                } catch (jde unused) {
                    flf.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    tfhVar = new tfh((byte) 19);
                }
                this.J = tfhVar;
                tfhVar.s(new xef((Object) this, (byte) 28));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new jde(e);
            } catch (Exception e2) {
                throw new jde(e2);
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
            ((yf3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    public final yf3 e(List list, boolean z, by3 by3Var, boolean z2) {
        yf3 c = c(list, z, by3Var);
        boolean b = b(c);
        int i = this.w;
        Set set = this.H;
        if (b && !set.isEmpty()) {
            xce it = d16.q(set).iterator();
            while (it.hasNext()) {
                ((yx3) it.next()).c(null);
            }
            c.c(by3Var);
            if (i != -9223372036854775807L) {
                c.c(null);
            }
            c = c(list, z, by3Var);
        }
        if (b(c) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                xce it2 = d16.q(set2).iterator();
                while (it2.hasNext()) {
                    ((bg3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    xce it3 = d16.q(set).iterator();
                    while (it3.hasNext()) {
                        ((yx3) it3.next()).c(null);
                    }
                }
                c.c(by3Var);
                if (i != -9223372036854775807L) {
                    c.c(null);
                }
                return c(list, z, by3Var);
            }
        }
        return c;
    }

    @Override // ey3
    public final yx3 f(by3 by3Var, bx4 bx4Var) {
        j(false);
        v2h.q(this.I > 0);
        this.M.getClass();
        return a(this.M, by3Var, bx4Var, true);
    }

    @Override // ey3
    public final dy3 g(by3 by3Var, bx4 bx4Var) {
        v2h.q(this.I > 0);
        this.M.getClass();
        bg3 bg3Var = new bg3(this, by3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new rz2(bg3Var, bx4Var, (byte) 26));
        return bg3Var;
    }

    public final void i() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            ad4 ad4Var = this.J;
            ad4Var.getClass();
            ad4Var.release();
            this.J = null;
        }
    }

    public final void j(boolean z) {
        if (z && this.M == null) {
            flf.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            flf.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // ey3
    public final void release() {
        j(true);
        int i = this.I - 1;
        this.I = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((yf3) arrayList.get(i2)).c(null);
            }
        }
        xce it = d16.q(this.y).iterator();
        while (it.hasNext()) {
            ((bg3) it.next()).release();
        }
        i();
    }
}
