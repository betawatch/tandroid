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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ob3 implements jt3 {
    public final List a;
    public final m74 b;
    public final e17 c;
    public final tm6 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final mx2 h;
    public final rfi i;
    public final sl8 j;
    public final gk4 k;
    public final UUID l;
    public final Looper m;
    public final c1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public mb3 s;
    public au4 t;
    public it3 u;
    public byte[] v;
    public byte[] w;
    public k74 x;
    public lh3 y;
    public l74 z;

    public ob3(UUID uuid, m74 m74Var, e17 e17Var, tm6 tm6Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, gk4 gk4Var, Looper looper, rfi rfiVar, sl8 sl8Var) {
        this.l = uuid;
        this.c = e17Var;
        this.d = tm6Var;
        this.b = m74Var;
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
        this.k = gk4Var;
        this.h = new mx2();
        this.i = rfiVar;
        this.j = sl8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new c1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // jt3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // jt3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // jt3
    public final void c(mt3 mt3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            log.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            c1 c1Var = this.n;
            String str = pjf.a;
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
                this.b.T(bArr);
                this.v = null;
            }
        }
        if (mt3Var != null) {
            this.h.g(mt3Var);
            if (this.h.c(mt3Var) == 0) {
                mt3Var.e();
            }
        }
        tm6 tm6Var = this.d;
        int i3 = this.q;
        sb3 sb3Var = (sb3) tm6Var.b;
        if (i3 == 1 && sb3Var.I > 0 && sb3Var.w != -9223372036854775807L) {
            sb3Var.H.add(this);
            Handler handler = sb3Var.N;
            handler.getClass();
            handler.postAtTime(new qb3(this, (byte) 1), this, SystemClock.uptimeMillis() + sb3Var.w);
        } else if (i3 == 0) {
            sb3Var.x.remove(this);
            if (sb3Var.K == this) {
                sb3Var.K = null;
            }
            if (sb3Var.L == this) {
                sb3Var.L = null;
            }
            e17 e17Var = sb3Var.n;
            HashSet hashSet = (HashSet) e17Var.b;
            hashSet.remove(this);
            if (((ob3) e17Var.c) == this) {
                e17Var.c = null;
                if (!hashSet.isEmpty()) {
                    ob3 ob3Var = (ob3) hashSet.iterator().next();
                    e17Var.c = ob3Var;
                    l74 e = ob3Var.b.e();
                    ob3Var.z = e;
                    mb3 mb3Var = ob3Var.s;
                    String str2 = pjf.a;
                    e.getClass();
                    mb3Var.getClass();
                    mb3Var.obtainMessage(1, new nb3(ud6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e)).sendToTarget();
                }
            }
            if (sb3Var.w != -9223372036854775807L) {
                Handler handler2 = sb3Var.N;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                sb3Var.H.remove(this);
            }
        }
        sb3Var.i();
    }

    @Override // jt3
    public final void d(mt3 mt3Var) {
        p();
        if (this.q < 0) {
            log.d("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (mt3Var != null) {
            mx2 mx2Var = this.h;
            synchronized (mx2Var.a) {
                ArrayList arrayList = new ArrayList(mx2Var.d);
                arrayList.add(mt3Var);
                mx2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) mx2Var.b.get(mt3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(mx2Var.c);
                    hashSet.add(mt3Var);
                    mx2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                mx2Var.b.put(mt3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            a7i.q(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new mb3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (mt3Var != null && k() && this.h.c(mt3Var) == 1) {
            mt3Var.c(this.p);
        }
        sb3 sb3Var = (sb3) this.d.b;
        if (sb3Var.w != -9223372036854775807L) {
            sb3Var.H.remove(this);
            Handler handler = sb3Var.N;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // jt3
    public final int e() {
        p();
        return this.p;
    }

    @Override // jt3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.V0(str, bArr);
    }

    @Override // jt3
    public final it3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // jt3
    public final au4 h() {
        p();
        return this.t;
    }

    public final void i(zt2 zt2Var) {
        Set set;
        mx2 mx2Var = this.h;
        synchronized (mx2Var.a) {
            set = mx2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zt2Var.accept((mt3) it.next());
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
        String str3 = pjf.a;
        boolean z2 = true;
        if (this.w == null) {
            o(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.L(this.v, this.w);
            } catch (Exception | NoSuchMethodError e) {
                l(1, e);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (w61.e.equals(this.l)) {
            p();
            byte[] bArr2 = this.v;
            Pair pair = null;
            Map d = bArr2 == null ? null : this.b.d(bArr2);
            if (d != null) {
                long j2 = -9223372036854775807L;
                try {
                    str2 = (String) d.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                if (str2 != null) {
                    j = Long.parseLong(str2);
                    Long valueOf = Long.valueOf(j);
                    str = (String) d.get("PlaybackDurationRemaining");
                    if (str != null) {
                        j2 = Long.parseLong(str);
                    }
                    pair = new Pair(valueOf, Long.valueOf(j2));
                }
                j = -9223372036854775807L;
                Long valueOf2 = Long.valueOf(j);
                str = (String) d.get("PlaybackDurationRemaining");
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
            log.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new g16());
            return;
        }
        this.p = (byte) 4;
        mx2 mx2Var = this.h;
        synchronized (mx2Var.a) {
            set = mx2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((mt3) it.next()).b();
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
            i2 = pjf.C(pjf.D(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !ivh.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof hhf) {
                        i2 = 6001;
                    } else if (th instanceof pb3) {
                        i2 = 6003;
                    } else if (th instanceof g16) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            h58.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new it3(i2, th);
        log.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            mx2 mx2Var = this.h;
            synchronized (mx2Var.a) {
                set = mx2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((mt3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            lq3.e("Unexpected Throwable subclass", th);
            return;
        } else if (!ivh.c(th) && !ivh.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || ivh.b(th)) {
            this.c.z(this);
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
            byte[] v = this.b.v();
            this.v = v;
            this.b.K0(v, this.j);
            this.t = this.b.r(this.v);
            this.p = (byte) 3;
            mx2 mx2Var = this.h;
            synchronized (mx2Var.a) {
                set = mx2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((mt3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.z(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (ivh.b(e)) {
                l(1, e);
                return false;
            }
            this.c.z(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (ivh.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new lh3((byte) 16);
                List list = this.a;
                if (list != null) {
                    vr5.q(list);
                }
            }
            k74 A0 = this.b.A0(bArr, this.a, i, this.g);
            this.x = A0;
            mb3 mb3Var = this.s;
            String str = pjf.a;
            A0.getClass();
            mb3Var.getClass();
            mb3Var.obtainMessage(2, new nb3(ud6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), A0)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            log.h("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
