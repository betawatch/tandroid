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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class tc3 implements lt3 {
    public final List a;
    public final f84 b;
    public final bj2 c;
    public final ls9 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final cz2 h;
    public final qdf i;
    public final ol8 j;
    public final qk4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public rc3 s;
    public hu4 t;
    public kt3 u;
    public byte[] v;
    public byte[] w;
    public d84 x;
    public gj4 y;
    public e84 z;

    public tc3(UUID uuid, f84 f84Var, bj2 bj2Var, ls9 ls9Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, qk4 qk4Var, Looper looper, qdf qdfVar, ol8 ol8Var) {
        this.l = uuid;
        this.c = bj2Var;
        this.d = ls9Var;
        this.b = f84Var;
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
        this.k = qk4Var;
        this.h = new cz2();
        this.i = qdfVar;
        this.j = ol8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new d1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // lt3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // lt3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // lt3
    public final void c(ot3 ot3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            amd.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = hic.a;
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
                this.b.j(bArr);
                this.v = null;
            }
        }
        if (ot3Var != null) {
            this.h.i(ot3Var);
            if (this.h.h(ot3Var) == 0) {
                ot3Var.e();
            }
        }
        ls9 ls9Var = this.d;
        int i3 = this.q;
        wc3 wc3Var = (wc3) ls9Var.b;
        if (i3 == 1 && wc3Var.F > 0 && wc3Var.w != -9223372036854775807L) {
            wc3Var.E.add(this);
            Handler handler = wc3Var.K;
            handler.getClass();
            handler.postAtTime(new ce2(this, (byte) 29), this, SystemClock.uptimeMillis() + wc3Var.w);
        } else if (i3 == 0) {
            wc3Var.x.remove(this);
            if (wc3Var.H == this) {
                wc3Var.H = null;
            }
            if (wc3Var.I == this) {
                wc3Var.I = null;
            }
            bj2 bj2Var = wc3Var.n;
            HashSet hashSet = (HashSet) bj2Var.b;
            hashSet.remove(this);
            if (((tc3) bj2Var.c) == this) {
                bj2Var.c = null;
                if (!hashSet.isEmpty()) {
                    tc3 tc3Var = (tc3) hashSet.iterator().next();
                    bj2Var.c = tc3Var;
                    e84 d = tc3Var.b.d();
                    tc3Var.z = d;
                    rc3 rc3Var = tc3Var.s;
                    String str2 = hic.a;
                    d.getClass();
                    rc3Var.getClass();
                    rc3Var.obtainMessage(1, new sc3(ke6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d)).sendToTarget();
                }
            }
            if (wc3Var.w != -9223372036854775807L) {
                Handler handler2 = wc3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                wc3Var.E.remove(this);
            }
        }
        wc3Var.i();
    }

    @Override // lt3
    public final void d(ot3 ot3Var) {
        p();
        if (this.q < 0) {
            amd.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (ot3Var != null) {
            cz2 cz2Var = this.h;
            synchronized (cz2Var.a) {
                ArrayList arrayList = new ArrayList(cz2Var.d);
                arrayList.add(ot3Var);
                cz2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) cz2Var.b.get(ot3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(cz2Var.c);
                    hashSet.add(ot3Var);
                    cz2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                cz2Var.b.put(ot3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            v2f.p(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new rc3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (ot3Var != null && k() && this.h.h(ot3Var) == 1) {
            ot3Var.c(this.p);
        }
        wc3 wc3Var = (wc3) this.d.b;
        if (wc3Var.w != -9223372036854775807L) {
            wc3Var.E.remove(this);
            Handler handler = wc3Var.K;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // lt3
    public final int e() {
        p();
        return this.p;
    }

    @Override // lt3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.z(str, bArr);
    }

    @Override // lt3
    public final kt3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // lt3
    public final hu4 h() {
        p();
        return this.t;
    }

    public final void i(lv2 lv2Var) {
        Set set;
        cz2 cz2Var = this.h;
        synchronized (cz2Var.a) {
            set = cz2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            lv2Var.accept((ot3) it.next());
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
        String str3 = hic.a;
        boolean z2 = true;
        if (this.w == null) {
            o(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.h(this.v, this.w);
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
            Map b = bArr2 == null ? null : this.b.b(bArr2);
            if (b != null) {
                long j2 = -9223372036854775807L;
                try {
                    str2 = (String) b.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                if (str2 != null) {
                    j = Long.parseLong(str2);
                    Long valueOf = Long.valueOf(j);
                    str = (String) b.get("PlaybackDurationRemaining");
                    if (str != null) {
                        j2 = Long.parseLong(str);
                    }
                    pair = new Pair(valueOf, Long.valueOf(j2));
                }
                j = -9223372036854775807L;
                Long valueOf2 = Long.valueOf(j);
                str = (String) b.get("PlaybackDurationRemaining");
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
            amd.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new r16());
            return;
        }
        this.p = (byte) 4;
        cz2 cz2Var = this.h;
        synchronized (cz2Var.a) {
            set = cz2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((ot3) it.next()).b();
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
            i2 = hic.A(hic.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !hqe.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof ggc) {
                        i2 = 6001;
                    } else if (th instanceof uc3) {
                        i2 = 6003;
                    } else if (th instanceof r16) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            zf8.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new kt3(i2, th);
        amd.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            cz2 cz2Var = this.h;
            synchronized (cz2Var.a) {
                set = cz2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((ot3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            yt3.f("Unexpected Throwable subclass", th);
            return;
        } else if (!hqe.c(th) && !hqe.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || hqe.b(th)) {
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
            byte[] g = this.b.g();
            this.v = g;
            this.b.v(g, this.j);
            this.t = this.b.f(this.v);
            this.p = (byte) 3;
            cz2 cz2Var = this.h;
            synchronized (cz2Var.a) {
                set = cz2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((ot3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.N(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (hqe.b(e)) {
                l(1, e);
                return false;
            }
            this.c.N(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (hqe.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new gj4((byte) 10);
                List list = this.a;
                if (list != null) {
                    ks5.q(list);
                }
            }
            d84 t = this.b.t(bArr, this.a, i, this.g);
            this.x = t;
            rc3 rc3Var = this.s;
            String str = hic.a;
            t.getClass();
            rc3Var.getClass();
            rc3Var.obtainMessage(2, new sc3(ke6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), t)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            amd.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
