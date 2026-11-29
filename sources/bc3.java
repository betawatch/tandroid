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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bc3 implements rs3 {
    public final List a;
    public final h74 b;
    public final si2 c;
    public final rk6 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final ky2 h;
    public final iaf i;
    public final ti8 j;
    public final bj4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public zb3 s;
    public qs4 t;
    public qs3 u;
    public byte[] v;
    public byte[] w;
    public f74 x;
    public tk3 y;
    public g74 z;

    public bc3(UUID uuid, h74 h74Var, si2 si2Var, rk6 rk6Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, bj4 bj4Var, Looper looper, iaf iafVar, ti8 ti8Var) {
        this.l = uuid;
        this.c = si2Var;
        this.d = rk6Var;
        this.b = h74Var;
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
        this.k = bj4Var;
        this.h = new ky2();
        this.i = iafVar;
        this.j = ti8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new d1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // rs3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // rs3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // rs3
    public final void c(us3 us3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            rid.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = ifc.a;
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
        if (us3Var != null) {
            this.h.i(us3Var);
            if (this.h.h(us3Var) == 0) {
                us3Var.e();
            }
        }
        rk6 rk6Var = this.d;
        int i3 = this.q;
        ec3 ec3Var = (ec3) rk6Var.b;
        if (i3 == 1 && ec3Var.F > 0 && ec3Var.w != -9223372036854775807L) {
            ec3Var.E.add(this);
            Handler handler = ec3Var.K;
            handler.getClass();
            handler.postAtTime(new rd2(this, (byte) 29), this, SystemClock.uptimeMillis() + ec3Var.w);
        } else if (i3 == 0) {
            ec3Var.x.remove(this);
            if (ec3Var.H == this) {
                ec3Var.H = null;
            }
            if (ec3Var.I == this) {
                ec3Var.I = null;
            }
            si2 si2Var = ec3Var.n;
            HashSet hashSet = (HashSet) si2Var.b;
            hashSet.remove(this);
            if (((bc3) si2Var.c) == this) {
                si2Var.c = null;
                if (!hashSet.isEmpty()) {
                    bc3 bc3Var = (bc3) hashSet.iterator().next();
                    si2Var.c = bc3Var;
                    g74 d = bc3Var.b.d();
                    bc3Var.z = d;
                    zb3 zb3Var = bc3Var.s;
                    String str2 = ifc.a;
                    d.getClass();
                    zb3Var.getClass();
                    zb3Var.obtainMessage(1, new ac3(ic6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d)).sendToTarget();
                }
            }
            if (ec3Var.w != -9223372036854775807L) {
                Handler handler2 = ec3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                ec3Var.E.remove(this);
            }
        }
        ec3Var.i();
    }

    @Override // rs3
    public final void d(us3 us3Var) {
        p();
        if (this.q < 0) {
            rid.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (us3Var != null) {
            ky2 ky2Var = this.h;
            synchronized (ky2Var.a) {
                ArrayList arrayList = new ArrayList(ky2Var.d);
                arrayList.add(us3Var);
                ky2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) ky2Var.b.get(us3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(ky2Var.c);
                    hashSet.add(us3Var);
                    ky2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                ky2Var.b.put(us3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            kze.p(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new zb3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (us3Var != null && k() && this.h.h(us3Var) == 1) {
            us3Var.c(this.p);
        }
        ec3 ec3Var = (ec3) this.d.b;
        if (ec3Var.w != -9223372036854775807L) {
            ec3Var.E.remove(this);
            Handler handler = ec3Var.K;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // rs3
    public final int e() {
        p();
        return this.p;
    }

    @Override // rs3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.x(str, bArr);
    }

    @Override // rs3
    public final qs3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // rs3
    public final qs4 h() {
        p();
        return this.t;
    }

    public final void i(tu2 tu2Var) {
        Set set;
        ky2 ky2Var = this.h;
        synchronized (ky2Var.a) {
            set = ky2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            tu2Var.accept((us3) it.next());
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
        String str3 = ifc.a;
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
        if (o61.e.equals(this.l)) {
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
            rid.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new qz5());
            return;
        }
        this.p = (byte) 4;
        ky2 ky2Var = this.h;
        synchronized (ky2Var.a) {
            set = ky2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((us3) it.next()).b();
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
            i2 = ifc.A(ifc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !vme.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof idc) {
                        i2 = 6001;
                    } else if (th instanceof cc3) {
                        i2 = 6003;
                    } else if (th instanceof qz5) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            vr8.c();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new qs3(i2, th);
        rid.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            ky2 ky2Var = this.h;
            synchronized (ky2Var.a) {
                set = ky2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((us3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            et3.f("Unexpected Throwable subclass", th);
            return;
        } else if (!vme.c(th) && !vme.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || vme.b(th)) {
            this.c.Q(this);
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
            this.b.w(h, this.j);
            this.t = this.b.g(this.v);
            this.p = (byte) 3;
            ky2 ky2Var = this.h;
            synchronized (ky2Var.a) {
                set = ky2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((us3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.Q(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (vme.b(e)) {
                l(1, e);
                return false;
            }
            this.c.Q(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (vme.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new tk3((byte) 13);
                List list = this.a;
                if (list != null) {
                    kq5.q(list);
                }
            }
            f74 t = this.b.t(bArr, this.a, i, this.g);
            this.x = t;
            zb3 zb3Var = this.s;
            String str = ifc.a;
            t.getClass();
            zb3Var.getClass();
            zb3Var.obtainMessage(2, new ac3(ic6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), t)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            rid.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
