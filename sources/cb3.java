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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class cb3 implements tr3 {
    public final List a;
    public final m64 b;
    public final uy6 c;
    public final wj6 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final nx2 h;
    public final w9f i;
    public final ki8 j;
    public final si4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public ab3 s;
    public ls4 t;
    public sr3 u;
    public byte[] v;
    public byte[] w;
    public k64 x;
    public ui4 y;
    public l64 z;

    public cb3(UUID uuid, m64 m64Var, uy6 uy6Var, wj6 wj6Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, si4 si4Var, Looper looper, w9f w9fVar, ki8 ki8Var) {
        this.l = uuid;
        this.c = uy6Var;
        this.d = wj6Var;
        this.b = m64Var;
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
        this.k = si4Var;
        this.h = new nx2();
        this.i = w9fVar;
        this.j = ki8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new d1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // tr3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // tr3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // tr3
    public final void c(wr3 wr3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            bid.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = xec.a;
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
        if (wr3Var != null) {
            this.h.i(wr3Var);
            if (this.h.h(wr3Var) == 0) {
                wr3Var.e();
            }
        }
        wj6 wj6Var = this.d;
        int i3 = this.q;
        fb3 fb3Var = (fb3) wj6Var.b;
        if (i3 == 1 && fb3Var.F > 0 && fb3Var.w != -9223372036854775807L) {
            fb3Var.E.add(this);
            Handler handler = fb3Var.K;
            handler.getClass();
            handler.postAtTime(new ee2(this, (byte) 27), this, SystemClock.uptimeMillis() + fb3Var.w);
        } else if (i3 == 0) {
            fb3Var.x.remove(this);
            if (fb3Var.H == this) {
                fb3Var.H = null;
            }
            if (fb3Var.I == this) {
                fb3Var.I = null;
            }
            uy6 uy6Var = fb3Var.n;
            HashSet hashSet = (HashSet) uy6Var.b;
            hashSet.remove(this);
            if (((cb3) uy6Var.c) == this) {
                uy6Var.c = null;
                if (!hashSet.isEmpty()) {
                    cb3 cb3Var = (cb3) hashSet.iterator().next();
                    uy6Var.c = cb3Var;
                    l64 d = cb3Var.b.d();
                    cb3Var.z = d;
                    ab3 ab3Var = cb3Var.s;
                    String str2 = xec.a;
                    d.getClass();
                    ab3Var.getClass();
                    ab3Var.obtainMessage(1, new bb3(nb6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d)).sendToTarget();
                }
            }
            if (fb3Var.w != -9223372036854775807L) {
                Handler handler2 = fb3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                fb3Var.E.remove(this);
            }
        }
        fb3Var.i();
    }

    @Override // tr3
    public final void d(wr3 wr3Var) {
        p();
        if (this.q < 0) {
            bid.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (wr3Var != null) {
            nx2 nx2Var = this.h;
            synchronized (nx2Var.a) {
                ArrayList arrayList = new ArrayList(nx2Var.d);
                arrayList.add(wr3Var);
                nx2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) nx2Var.b.get(wr3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(nx2Var.c);
                    hashSet.add(wr3Var);
                    nx2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                nx2Var.b.put(wr3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            yye.p(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new ab3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (wr3Var != null && k() && this.h.h(wr3Var) == 1) {
            wr3Var.c(this.p);
        }
        fb3 fb3Var = (fb3) this.d.b;
        if (fb3Var.w != -9223372036854775807L) {
            fb3Var.E.remove(this);
            Handler handler = fb3Var.K;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // tr3
    public final int e() {
        p();
        return this.p;
    }

    @Override // tr3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.z(str, bArr);
    }

    @Override // tr3
    public final sr3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // tr3
    public final ls4 h() {
        p();
        return this.t;
    }

    public final void i(xt2 xt2Var) {
        Set set;
        nx2 nx2Var = this.h;
        synchronized (nx2Var.a) {
            set = nx2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            xt2Var.accept((wr3) it.next());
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
        String str3 = xec.a;
        boolean z2 = true;
        if (this.w == null) {
            o(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.i(this.v, this.w);
            } catch (Exception | NoSuchMethodError e) {
                l(1, e);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (p51.e.equals(this.l)) {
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
            bid.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new vy5());
            return;
        }
        this.p = (byte) 4;
        nx2 nx2Var = this.h;
        synchronized (nx2Var.a) {
            set = nx2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((wr3) it.next()).b();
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
            i2 = xec.A(xec.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !fme.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof xcc) {
                        i2 = 6001;
                    } else if (th instanceof db3) {
                        i2 = 6003;
                    } else if (th instanceof vy5) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            q09.c();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new sr3(i2, th);
        bid.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            nx2 nx2Var = this.h;
            synchronized (nx2Var.a) {
                set = nx2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((wr3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            bv3.f("Unexpected Throwable subclass", th);
            return;
        } else if (!fme.c(th) && !fme.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || fme.b(th)) {
            this.c.J(this);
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
            this.b.x(h, this.j);
            this.t = this.b.g(this.v);
            this.p = (byte) 3;
            nx2 nx2Var = this.h;
            synchronized (nx2Var.a) {
                set = nx2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((wr3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.J(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (fme.b(e)) {
                l(1, e);
                return false;
            }
            this.c.J(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (fme.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new ui4((byte) 9);
                List list = this.a;
                if (list != null) {
                    op5.q(list);
                }
            }
            k64 u = this.b.u(bArr, this.a, i, this.g);
            this.x = u;
            ab3 ab3Var = this.s;
            String str = xec.a;
            u.getClass();
            ab3Var.getClass();
            ab3Var.obtainMessage(2, new bb3(nb6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), u)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            bid.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
