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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class sd3 implements mu3 {
    public final Set E;
    public int F;
    public z84 G;
    public od3 H;
    public od3 I;
    public Looper J;
    public Handler K;
    public byte[] L;
    public zo8 M;
    public volatile d1 N;
    public final UUID a;
    public final im4 b;
    public final tl4 c;
    public final HashMap d;
    public final boolean e;
    public final int[] f;
    public final boolean h;
    public final vj2 n;
    public final ohf r;
    public final pv2 s;
    public final int w;
    public final ArrayList x;
    public final Set y;

    public sd3(UUID uuid, tl4 tl4Var, HashMap hashMap, boolean z, int[] iArr, boolean z2, ohf ohfVar) {
        uuid.getClass();
        a7f.e("Use C.CLEARKEY_UUID instead", !a71.c.equals(uuid));
        this.a = uuid;
        this.b = mv4.d;
        this.c = tl4Var;
        this.d = hashMap;
        this.e = z;
        this.f = iArr;
        this.h = z2;
        this.r = ohfVar;
        this.n = new vj2((byte) 20);
        this.s = new pv2(this);
        this.x = new ArrayList();
        this.y = Collections.newSetFromMap(new IdentityHashMap());
        this.E = Collections.newSetFromMap(new IdentityHashMap());
        this.w = 300000;
    }

    public static boolean d(od3 od3Var) {
        od3Var.p();
        if (od3Var.p != 1) {
            return false;
        }
        fu3 g = od3Var.g();
        g.getClass();
        Throwable cause = g.getCause();
        return (cause instanceof ResourceBusyException) || kue.c(cause);
    }

    public static ArrayList h(eu3 eu3Var, UUID uuid, boolean z) {
        ArrayList arrayList = new ArrayList(eu3Var.d);
        for (int i = 0; i < eu3Var.d; i++) {
            du3 du3Var = eu3Var.a[i];
            if ((du3Var.a(uuid) || (a71.d.equals(uuid) && du3Var.a(a71.c))) && (du3Var.e != null || z)) {
                arrayList.add(du3Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // mu3
    public final void a() {
        z84 iufVar;
        j(true);
        int i = this.F;
        this.F = i + 1;
        if (i != 0) {
            return;
        }
        int i2 = 0;
        Object[] objArr = 0;
        if (this.G == null) {
            UUID uuid = this.a;
            this.b.getClass();
            try {
                try {
                    try {
                        iufVar = new mv4(uuid);
                    } catch (Exception e) {
                        throw new fkc(e);
                    }
                } catch (UnsupportedSchemeException e2) {
                    throw new fkc(e2);
                }
            } catch (fkc unused) {
                zpd.c("FrameworkMediaDrm", "Failed to instantiate a FrameworkMediaDrm for uuid: " + uuid + ".");
                iufVar = new iuf((byte) 18);
            }
            this.G = iufVar;
            iufVar.k(new pd3(this, objArr == true ? 1 : 0));
            return;
        }
        if (this.w == -9223372036854775807L) {
            return;
        }
        while (true) {
            ArrayList arrayList = this.x;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((od3) arrayList.get(i2)).d(null);
            i2++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        if (kv4.c == false) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gu3 b(Looper looper, ju3 ju3Var, fs4 fs4Var, boolean z) {
        ArrayList arrayList;
        if (this.N == null) {
            this.N = new d1(this, looper, (byte) 3);
        }
        eu3 eu3Var = fs4Var.x;
        int i = 0;
        od3 od3Var = null;
        if (eu3Var == null) {
            int h = qm7.h(fs4Var.t);
            z84 z84Var = this.G;
            z84Var.getClass();
            if (z84Var.v() == 2) {
                HashSet hashSet = iz6.a;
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
            if (i != -1 && z84Var.v() != 1) {
                od3 od3Var2 = this.H;
                if (od3Var2 == null) {
                    uu5 uu5Var = wu5.b;
                    od3 g = g(fi9.e, true, null, z);
                    this.x.add(g);
                    this.H = g;
                } else {
                    od3Var2.d(null);
                }
                return this.H;
            }
            return null;
        }
        if (this.L == null) {
            arrayList = h(eu3Var, this.a, false);
            if (arrayList.isEmpty()) {
                qd3 qd3Var = new qd3("Media does not support uuid: " + this.a);
                zpd.d("DefaultDrmSessionMgr", "DRM error", qd3Var);
                if (ju3Var != null) {
                    ju3Var.d(qd3Var);
                }
                return new q74(new fu3(6003, qd3Var));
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
                od3 od3Var3 = (od3) obj;
                if (Objects.equals(od3Var3.a, arrayList)) {
                    od3Var = od3Var3;
                    break;
                }
            }
        } else {
            od3Var = this.I;
        }
        if (od3Var != null) {
            od3Var.d(ju3Var);
            return od3Var;
        }
        od3 g2 = g(arrayList, false, ju3Var, z);
        if (!this.e) {
            this.I = g2;
        }
        this.x.add(g2);
        return g2;
    }

    @Override // mu3
    public final gu3 c(ju3 ju3Var, fs4 fs4Var) {
        j(false);
        a7f.p(this.F > 0);
        this.J.getClass();
        return b(this.J, ju3Var, fs4Var, true);
    }

    @Override // mu3
    public final lu3 e(ju3 ju3Var, fs4 fs4Var) {
        a7f.p(this.F > 0);
        this.J.getClass();
        rd3 rd3Var = new rd3(this, ju3Var);
        Handler handler = this.K;
        handler.getClass();
        handler.post(new ty2(rd3Var, fs4Var, (byte) 24));
        return rd3Var;
    }

    public final od3 f(List list, boolean z, ju3 ju3Var) {
        this.G.getClass();
        boolean z2 = this.h | z;
        z84 z84Var = this.G;
        byte[] bArr = this.L;
        Looper looper = this.J;
        looper.getClass();
        zo8 zo8Var = this.M;
        zo8Var.getClass();
        od3 od3Var = new od3(this.a, z84Var, this.n, this.s, list, z2, z, bArr, this.d, this.c, looper, this.r, zo8Var);
        od3Var.d(ju3Var);
        if (this.w != -9223372036854775807L) {
            od3Var.d(null);
        }
        return od3Var;
    }

    public final od3 g(List list, boolean z, ju3 ju3Var, boolean z2) {
        od3 f = f(list, z, ju3Var);
        boolean d = d(f);
        int i = this.w;
        Set set = this.E;
        if (d && !set.isEmpty()) {
            ujc it = iv5.q(set).iterator();
            while (it.hasNext()) {
                ((gu3) it.next()).c(null);
            }
            f.c(ju3Var);
            if (i != -9223372036854775807L) {
                f.c(null);
            }
            f = f(list, z, ju3Var);
        }
        if (d(f) && z2) {
            Set set2 = this.y;
            if (!set2.isEmpty()) {
                ujc it2 = iv5.q(set2).iterator();
                while (it2.hasNext()) {
                    ((rd3) it2.next()).release();
                }
                if (!set.isEmpty()) {
                    ujc it3 = iv5.q(set).iterator();
                    while (it3.hasNext()) {
                        ((gu3) it3.next()).c(null);
                    }
                }
                f.c(ju3Var);
                if (i != -9223372036854775807L) {
                    f.c(null);
                }
                return f(list, z, ju3Var);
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
            zpd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed before setPlayer(), possibly on the wrong thread.", new IllegalStateException());
            return;
        }
        Thread currentThread = Thread.currentThread();
        Looper looper = this.J;
        looper.getClass();
        if (currentThread != looper.getThread()) {
            zpd.g("DefaultDrmSessionMgr", "DefaultDrmSessionManager accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + this.J.getThread().getName(), new IllegalStateException());
        }
    }

    @Override // mu3
    public final void n(Looper looper, zo8 zo8Var) {
        synchronized (this) {
            Looper looper2 = this.J;
            if (looper2 == null) {
                this.J = looper;
                this.K = new Handler(looper);
            } else {
                a7f.p(looper2 == looper);
                this.K.getClass();
            }
        }
        this.M = zo8Var;
    }

    @Override // mu3
    public final int o(fs4 fs4Var) {
        j(false);
        z84 z84Var = this.G;
        z84Var.getClass();
        int v = z84Var.v();
        eu3 eu3Var = fs4Var.x;
        if (eu3Var == null) {
            int h = qm7.h(fs4Var.t);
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
            if (h(eu3Var, uuid, true).isEmpty()) {
                if (eu3Var.d == 1 && eu3Var.a[0].a(a71.c)) {
                    zpd.f("DefaultDrmSessionMgr", "DrmInitData only contains common PSSH SchemeData. Assuming support for: " + uuid);
                }
                return 1;
            }
            String str = eu3Var.c;
            if (str != null && !"cenc".equals(str) && (!"cbcs".equals(str) ? "cbc1".equals(str) || "cens".equals(str) : Build.VERSION.SDK_INT < 25)) {
                return 1;
            }
        }
        return v;
    }

    @Override // mu3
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
                ((od3) arrayList.get(i2)).c(null);
            }
        }
        ujc it = iv5.q(this.y).iterator();
        while (it.hasNext()) {
            ((rd3) it.next()).release();
        }
        i();
    }
}
