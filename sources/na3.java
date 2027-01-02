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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class na3 implements fs3 {
    public final Set H;
    public int I;
    public u54 J;
    public ja3 K;
    public ja3 L;
    public Looper M;
    public Handler N;
    public byte[] O;
    public yi8 P;
    public volatile c1 Q;
    public final UUID a;
    public final zi4 b;
    public final mi4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final yg2 n;
    public final kfi r;
    public final yhg s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public na3(UUID uuid, mi4 mi4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, kfi kfiVar) {
        uuid.getClass();
        d7i.e("Use C.CLEARKEY_UUID instead", !q61.c.equals(uuid));
        this.a = uuid;
        this.b = is4.d;
        this.c = mi4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = kfiVar;
        this.n = new yg2((byte) 27);
        this.s = new yhg(this, (byte) 26);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.H = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean c(ja3 ja3Var) {
        ja3Var.p();
        if (ja3Var.p != 1) {
            return false;
        }
        yr3 g = ja3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || lvh.c(cause);
    }

    public static ArrayList i(xr3 xr3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(xr3Var.d);
        for (int i = 0; i < xr3Var.d; i++) {
            wr3 wr3Var = xr3Var.a[i];
            if ((wr3Var.a(uuid) || (q61.d.equals(uuid) && wr3Var.a(q61.c))) && (wr3Var.e != null || z)) {
                arrayList.add(wr3Var);
            }
        }
        return arrayList;
    }

    @Override // fs3
    public final void a() {
        u54 asiVar;
        k(true);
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
                    asiVar = new is4(uuid);
                } catch (ghf unused) {
                    dog.d("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                    asiVar = new asi((byte) 19);
                }
                this.J = asiVar;
                asiVar.h(new pk6(this, (byte) 28));
                return;
            } catch (UnsupportedSchemeException e) {
                throw new ghf(e);
            } catch (Exception e2) {
                throw new ghf(e2);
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
            ((ja3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (gs4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zr3 b(Looper looper, cs3 cs3Var, wo4 wo4Var, boolean z) {
        ArrayList arrayList;
        if (this.Q == null) {
            this.Q = new c1(this, looper, (byte) 3);
        }
        xr3 xr3Var = wo4Var.x;
        int i = 0;
        ja3 ja3Var = null;
        if (xr3Var == null) {
            int h = ch7.h(wo4Var.t);
            u54 u54Var = this.J;
            u54Var.getClass();
            if (u54Var.a0() == 2) {
                HashSet hashSet = qu6.a;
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
            if (i != -1 && u54Var.a0() != 1) {
                ja3 ja3Var2 = this.K;
                if (ja3Var2 == null) {
                    sn4 sn4Var = xp5.b;
                    ja3 g = g(da9.e, true, null, z);
                    this.x.add(g);
                    this.K = g;
                } else {
                    ja3Var2.d(null);
                }
                return this.K;
            }
            return null;
        }
        if (this.O == null) {
            arrayList = i(xr3Var, this.a, false);
            if (arrayList.isEmpty()) {
                ka3 ka3Var = new ka3("Media does not support uuid: " + this.a);
                dog.e("DefaultDrmSessionMgr", "DRM error", ka3Var);
                if (cs3Var != null) {
                    cs3Var.d(ka3Var);
                }
                return new i44(new yr3(6003, ka3Var));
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
                ja3 ja3Var3 = (ja3) obj;
                if (Objects.equals(ja3Var3.a, arrayList)) {
                    ja3Var = ja3Var3;
                    break;
                }
            }
        } else {
            ja3Var = this.L;
        }
        if (ja3Var != null) {
            ja3Var.d(cs3Var);
            return ja3Var;
        }
        ja3 g2 = g(arrayList, false, cs3Var, z);
        if (!this.e) {
            this.L = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // fs3
    public final zr3 d(cs3 cs3Var, wo4 wo4Var) {
        k(false);
        d7i.q(this.I > 0);
        this.M.getClass();
        return b(this.M, cs3Var, wo4Var, true);
    }

    @Override // fs3
    public final es3 e(cs3 cs3Var, wo4 wo4Var) {
        d7i.q(this.I > 0);
        this.M.getClass();
        ma3 ma3Var = new ma3(this, cs3Var);
        Handler handler = this.N;
        handler.getClass();
        handler.post(new mu2((Object) ma3Var, (Object) wo4Var, (byte) 26));
        return ma3Var;
    }

    public final ja3 f(List list, boolean z, cs3 cs3Var) {
        this.J.getClass();
        boolean z2 = this.h | z;
        u54 u54Var = this.J;
        byte[] bArr = this.O;
        Looper looper = this.M;
        looper.getClass();
        yi8 yi8Var = this.P;
        yi8Var.getClass();
        ja3 ja3Var = new ja3(this.a, u54Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, yi8Var);
        ja3Var.d(cs3Var);
        if (this.w != -9223372036854775807L) {
            ja3Var.d(null);
        }
        return ja3Var;
    }

    public final ja3 g(List list, boolean z, cs3 cs3Var, boolean z2) {
        ja3 f = f(list, z, cs3Var);
        boolean c = c(f);
        int i = this.w;
        Set set = this.H;
        if (c && !set.isEmpty()) {
            ugf it = jq5.q(set).iterator();
            while (it.hasNext()) {
                ((zr3) it.next()).c(null);
            }
            f.c(cs3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, cs3Var);
        }
        if (c(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                ugf it2 = jq5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((ma3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    ugf it3 = jq5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((zr3) it3.next()).c(null);
                    }
                }
                f.c(cs3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, cs3Var);
            }
        }
        return f;
    }

    @Override // fs3
    public final void h(Looper looper, yi8 yi8Var) {
        synchronized (this) {
            Looper looper2 = this.M;
            if (looper2 == null) {
                this.M = looper;
                this.N = new Handler(looper);
            } else {
                d7i.q(looper2 == looper);
                this.N.getClass();
            }
        }
        this.P = yi8Var;
    }

    public final void j() {
        if (this.J != null && this.I == 0 && this.x.isEmpty() && this.y.isEmpty()) {
            u54 u54Var = this.J;
            u54Var.getClass();
            u54Var.release();
            this.J = null;
        }
    }

    public final void k(boolean z) {
        if (z && this.M == null) {
            dog.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.M;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            dog.h("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.M.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // fs3
    public final void release() {
        k(true);
        int i = this.I - 1;
        this.I = i;
        if (i != 0) {
            return;
        }
        if (this.w != -9223372036854775807L) {
            ArrayList arrayList = new ArrayList(this.x);
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                ((ja3) arrayList.get(i2)).c(null);
            }
        }
        ugf it = jq5.q(this.y).iterator();
        while (it.hasNext()) {
            ((ma3) it.next()).release();
        }
        j();
    }

    @Override // fs3
    public final int u(wo4 wo4Var) {
        k(false);
        u54 u54Var = this.J;
        u54Var.getClass();
        int a0 = u54Var.a0();
        xr3 xr3Var = wo4Var.x;
        if (xr3Var == null) {
            int h = ch7.h(wo4Var.t);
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
            if (i(xr3Var, uuid, true).isEmpty()) {
                if (xr3Var.d == 1 && xr3Var.a[0].a(q61.c)) {
                    dog.g("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = xr3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return a0;
    }
}
