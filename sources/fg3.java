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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class fg3 implements dy3 {
    public final List a;
    public final gd4 b;
    public final la7 c;
    public final wvd d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final a23 h;
    public final jxe i;
    public final jw8 j;
    public final tq4 k;
    public final UUID l;
    public final Looper m;
    public final c1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public dg3 s;
    public t05 t;
    public cy3 u;
    public byte[] v;
    public byte[] w;
    public ed4 x;
    public sp4 y;
    public fd4 z;

    public fg3(UUID uuid, gd4 gd4Var, la7 la7Var, wvd wvdVar, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, tq4 tq4Var, Looper looper, jxe jxeVar, jw8 jw8Var) {
        this.l = uuid;
        this.c = la7Var;
        this.d = wvdVar;
        this.b = gd4Var;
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
        this.k = tq4Var;
        this.h = new a23();
        this.i = jxeVar;
        this.j = jw8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new c1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // dy3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // dy3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // dy3
    public final void c(gy3 gy3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            b2e.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            c1 c1Var = this.n;
            String str = swc.a;
            c1Var.removeCallbacksAndMessages(null);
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
                this.b.p(bArr);
                this.v = null;
            }
        }
        if (gy3Var != null) {
            this.h.g(gy3Var);
            if (this.h.c(gy3Var) == 0) {
                gy3Var.e();
            }
        }
        wvd wvdVar = this.d;
        int i3 = this.q;
        jg3 jg3Var = (jg3) wvdVar.b;
        if (i3 == 1 && jg3Var.I > 0 && jg3Var.w != -9223372036854775807L) {
            jg3Var.H.add(this);
            Handler handler = jg3Var.N;
            handler.getClass();
            handler.postAtTime(new hg3(this, (byte) 1), this, SystemClock.uptimeMillis() + jg3Var.w);
        } else if (i3 == 0) {
            jg3Var.x.remove(this);
            if (jg3Var.K == this) {
                jg3Var.K = null;
            }
            if (jg3Var.L == this) {
                jg3Var.L = null;
            }
            la7 la7Var = jg3Var.n;
            HashSet hashSet = (HashSet) la7Var.b;
            hashSet.remove(this);
            if (((fg3) la7Var.c) == this) {
                la7Var.c = null;
                if (!hashSet.isEmpty()) {
                    fg3 fg3Var = (fg3) hashSet.iterator().next();
                    la7Var.c = fg3Var;
                    fd4 c = fg3Var.b.c();
                    fg3Var.z = c;
                    dg3 dg3Var = fg3Var.s;
                    String str2 = swc.a;
                    c.getClass();
                    dg3Var.getClass();
                    dg3Var.obtainMessage(1, new eg3(on6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), c)).sendToTarget();
                }
            }
            if (jg3Var.w != -9223372036854775807L) {
                Handler handler2 = jg3Var.N;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                jg3Var.H.remove(this);
            }
        }
        jg3Var.i();
    }

    @Override // dy3
    public final void d(gy3 gy3Var) {
        p();
        if (this.q < 0) {
            b2e.d("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (gy3Var != null) {
            a23 a23Var = this.h;
            synchronized (a23Var.a) {
                ArrayList arrayList = new ArrayList(a23Var.d);
                arrayList.add(gy3Var);
                a23Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) a23Var.b.get(gy3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(a23Var.c);
                    hashSet.add(gy3Var);
                    a23Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                a23Var.b.put(gy3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            tjf.q(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new dg3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (gy3Var != null && k() && this.h.c(gy3Var) == 1) {
            gy3Var.c(this.p);
        }
        jg3 jg3Var = (jg3) this.d.b;
        if (jg3Var.w != -9223372036854775807L) {
            jg3Var.H.remove(this);
            Handler handler = jg3Var.N;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // dy3
    public final int e() {
        p();
        return this.p;
    }

    @Override // dy3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.J(str, bArr);
    }

    @Override // dy3
    public final cy3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // dy3
    public final t05 h() {
        p();
        return this.t;
    }

    public final void i(ly2 ly2Var) {
        Set set;
        a23 a23Var = this.h;
        synchronized (a23Var.a) {
            set = a23Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ly2Var.accept((gy3) it.next());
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
        String str3 = swc.a;
        boolean z2 = true;
        if (this.w == null) {
            o(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.n(this.v, this.w);
            } catch (Exception | NoSuchMethodError e) {
                l(1, e);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (p81.e.equals(this.l)) {
            p();
            byte[] bArr2 = this.v;
            Pair pair = null;
            Map a = bArr2 == null ? null : this.b.a(bArr2);
            if (a != null) {
                long j2 = -9223372036854775807L;
                try {
                    str2 = (String) a.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                if (str2 != null) {
                    j = Long.parseLong(str2);
                    Long valueOf = Long.valueOf(j);
                    str = (String) a.get("PlaybackDurationRemaining");
                    if (str != null) {
                        j2 = Long.parseLong(str);
                    }
                    pair = new Pair(valueOf, Long.valueOf(j2));
                }
                j = -9223372036854775807L;
                Long valueOf2 = Long.valueOf(j);
                str = (String) a.get("PlaybackDurationRemaining");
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
            b2e.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new sa6());
            return;
        }
        this.p = (byte) 4;
        a23 a23Var = this.h;
        synchronized (a23Var.a) {
            set = a23Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((gy3) it.next()).b();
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
            i2 = swc.C(swc.D(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !z6f.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof huc) {
                        i2 = 6001;
                    } else if (th instanceof gg3) {
                        i2 = 6003;
                    } else if (th instanceof sa6) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            qe8.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new cy3(i2, th);
        b2e.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            a23 a23Var = this.h;
            synchronized (a23Var.a) {
                set = a23Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((gy3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            fv3.f("Unexpected Throwable subclass", th);
            return;
        } else if (!z6f.c(th) && !z6f.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || z6f.b(th)) {
            this.c.L(this);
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
            byte[] l = this.b.l();
            this.v = l;
            this.b.C(l, this.j);
            this.t = this.b.g(this.v);
            this.p = (byte) 3;
            a23 a23Var = this.h;
            synchronized (a23Var.a) {
                set = a23Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((gy3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.L(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (z6f.b(e)) {
                l(1, e);
                return false;
            }
            this.c.L(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (z6f.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new sp4((byte) 13);
                List list = this.a;
                if (list != null) {
                    x06.q(list);
                }
            }
            ed4 x = this.b.x(bArr, this.a, i, this.g);
            this.x = x;
            dg3 dg3Var = this.s;
            String str = swc.a;
            x.getClass();
            dg3Var.getClass();
            dg3Var.obtainMessage(2, new eg3(on6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), x)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            b2e.h("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
