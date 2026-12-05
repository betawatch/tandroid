// default package

import android.media.DeniedByServerException;
import android.media.MediaDrm;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Pair;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class sc3 implements mt3 {
    public final List a;
    public final e84 b;
    public final aj2 c;
    public final qt9 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final bz2 h;
    public final fff i;
    public final vm8 j;
    public final bl4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public qc3 s;
    public pu4 t;
    public lt3 u;
    public byte[] v;
    public byte[] w;
    public c84 x;
    public qj4 y;
    public d84 z;

    public sc3(UUID uuid, e84 e84Var, aj2 aj2Var, qt9 qt9Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, bl4 bl4Var, Looper looper, fff fffVar, vm8 vm8Var) {
        this.l = uuid;
        this.c = aj2Var;
        this.d = qt9Var;
        this.b = e84Var;
        this.e = z;
        this.f = z2;
        if (bArr != null) {
            this.w = bArr;
            this.a = null;
        } else {
            list.getClass();
            this.a = DesugarCollections.unmodifiableList(list);
        }
        this.g = hashMap;
        this.k = bl4Var;
        this.h = new bz2();
        this.i = fffVar;
        this.j = vm8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new d1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // mt3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // mt3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // mt3
    public final void c(pt3 pt3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            qnd.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = wjc.a;
            d1Var.removeCallbacksAndMessages(null);
            this.s.b();
            this.s = null;
            this.r.quit();
            this.r = null;
            this.t = null;
            this.u = null;
            this.x = null;
            synchronized (this.o) {
                this.y = null;
            }
            this.z = null;
            byte[] bArr = this.v;
            if (bArr != null) {
                this.b.k(bArr);
                this.v = null;
            }
        }
        if (pt3Var != null) {
            this.h.i(pt3Var);
            if (this.h.h(pt3Var) == 0) {
                pt3Var.e();
            }
        }
        qt9 qt9Var = this.d;
        int i3 = this.q;
        vc3 vc3Var = (vc3) qt9Var.b;
        if (i3 == 1 && vc3Var.F > 0 && vc3Var.w != -9223372036854775807L) {
            vc3Var.E.add(this);
            Handler handler = vc3Var.K;
            handler.getClass();
            handler.postAtTime(new be2(this, (byte) 29), this, SystemClock.uptimeMillis() + vc3Var.w);
        } else if (i3 == 0) {
            vc3Var.x.remove(this);
            if (vc3Var.H == this) {
                vc3Var.H = null;
            }
            if (vc3Var.I == this) {
                vc3Var.I = null;
            }
            aj2 aj2Var = vc3Var.n;
            HashSet hashSet = (HashSet) aj2Var.b;
            hashSet.remove(this);
            if (((sc3) aj2Var.c) == this) {
                aj2Var.c = null;
                if (!hashSet.isEmpty()) {
                    sc3 sc3Var = (sc3) hashSet.iterator().next();
                    aj2Var.c = sc3Var;
                    d84 d = sc3Var.b.d();
                    sc3Var.z = d;
                    qc3 qc3Var = sc3Var.s;
                    String str2 = wjc.a;
                    d.getClass();
                    qc3Var.getClass();
                    qc3Var.obtainMessage(1, new rc3(ue6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d)).sendToTarget();
                }
            }
            if (vc3Var.w != -9223372036854775807L) {
                Handler handler2 = vc3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                vc3Var.E.remove(this);
            }
        }
        vc3Var.i();
    }

    @Override // mt3
    public final void d(pt3 pt3Var) {
        p();
        if (this.q < 0) {
            qnd.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (pt3Var != null) {
            bz2 bz2Var = this.h;
            synchronized (bz2Var.a) {
                ArrayList arrayList = new ArrayList(bz2Var.d);
                arrayList.add(pt3Var);
                bz2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) bz2Var.b.get(pt3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(bz2Var.c);
                    hashSet.add(pt3Var);
                    bz2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                bz2Var.b.put(pt3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            q4f.p(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new qc3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (pt3Var != null && k() && this.h.h(pt3Var) == 1) {
            pt3Var.c(this.p);
        }
        vc3 vc3Var = (vc3) this.d.b;
        if (vc3Var.w != -9223372036854775807L) {
            vc3Var.E.remove(this);
            Handler handler = vc3Var.K;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // mt3
    public final int e() {
        p();
        return this.p;
    }

    @Override // mt3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.v(str, bArr);
    }

    @Override // mt3
    public final lt3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // mt3
    public final pu4 h() {
        p();
        return this.t;
    }

    public final void i(kv2 kv2Var) {
        Set set;
        bz2 bz2Var = this.h;
        synchronized (bz2Var.a) {
            set = bz2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            kv2Var.accept((pt3) it.next());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:40|41|42|(6:44|45|46|47|(1:49)|51)|54|45|46|47|(0)|51) */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0070 A[Catch: NumberFormatException -> 0x0074, TRY_LEAVE, TryCatch #2 {NumberFormatException -> 0x0074, blocks: (B:47:0x0068, B:49:0x0070), top: B:46:0x0068 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(boolean z) {
        long min;
        long j;
        String str;
        String str2;
        Set set;
        if (this.f) {
            return;
        }
        byte[] bArr = this.v;
        String str3 = wjc.a;
        boolean z2 = true;
        if (this.w == null) {
            o(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.j(this.v, this.w);
            } catch (Exception | NoSuchMethodError e) {
                l(1, e);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (n61.e.equals(this.l)) {
            p();
            byte[] bArr2 = this.v;
            Pair pair = null;
            Map c = bArr2 == null ? null : this.b.c(bArr2);
            if (c != null) {
                long j2 = -9223372036854775807L;
                try {
                    str2 = (String) c.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                if (str2 != null) {
                    j = Long.parseLong(str2);
                    Long valueOf = Long.valueOf(j);
                    str = (String) c.get("PlaybackDurationRemaining");
                    if (str != null) {
                        j2 = Long.parseLong(str);
                    }
                    pair = new Pair(valueOf, Long.valueOf(j2));
                }
                j = -9223372036854775807L;
                Long valueOf2 = Long.valueOf(j);
                str = (String) c.get("PlaybackDurationRemaining");
                if (str != null) {
                }
                pair = new Pair(valueOf2, Long.valueOf(j2));
            }
            pair.getClass();
            min = Math.min(((Long) pair.first).longValue(), ((Long) pair.second).longValue());
        } else {
            min = Long.MAX_VALUE;
        }
        if (min <= 60) {
            qnd.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new a26());
            return;
        }
        this.p = (byte) 4;
        bz2 bz2Var = this.h;
        synchronized (bz2Var.a) {
            set = bz2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((pt3) it.next()).b();
        }
    }

    public final boolean k() {
        byte b = this.p;
        return b == 3 || b == 4;
    }

    public final void l(int i, Throwable th) {
        int i2;
        Set set;
        if (th instanceof MediaDrm.MediaDrmStateException) {
            i2 = wjc.A(wjc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !xre.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof vhc) {
                        i2 = 6001;
                    } else if (th instanceof tc3) {
                        i2 = 6003;
                    } else if (th instanceof a26) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            ab8.i();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new lt3(i2, th);
        qnd.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            bz2 bz2Var = this.h;
            synchronized (bz2Var.a) {
                set = bz2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((pt3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            zt3.f("Unexpected Throwable subclass", th);
            return;
        } else if (!xre.c(th) && !xre.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || xre.b(th)) {
            this.c.N(this);
        } else {
            l(z ? 1 : 2, th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean n() {
        Set set;
        if (k()) {
            return true;
        }
        try {
            byte[] h = this.b.h();
            this.v = h;
            this.b.u(h, this.j);
            this.t = this.b.g(this.v);
            this.p = (byte) 3;
            bz2 bz2Var = this.h;
            synchronized (bz2Var.a) {
                set = bz2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((pt3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.N(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (xre.b(e)) {
                l(1, e);
                return false;
            }
            this.c.N(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (xre.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new qj4((byte) 10);
                List list = this.a;
                if (list != null) {
                    rs5.q(list);
                }
            }
            c84 r = this.b.r(bArr, this.a, i, this.g);
            this.x = r;
            qc3 qc3Var = this.s;
            String str = wjc.a;
            r.getClass();
            qc3Var.getClass();
            qc3Var.obtainMessage(2, new rc3(ue6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), r)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            qnd.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
