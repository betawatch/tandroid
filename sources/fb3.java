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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fb3 implements wr3 {
    public final List a;
    public final o64 b;
    public final vz6 c;
    public final al6 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final px2 h;
    public final obf i;
    public final sj8 j;
    public final zi4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public db3 s;
    public qs4 t;
    public vr3 u;
    public byte[] v;
    public byte[] w;
    public m64 x;
    public yj3 y;
    public n64 z;

    public fb3(UUID uuid, o64 o64Var, vz6 vz6Var, al6 al6Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, zi4 zi4Var, Looper looper, obf obfVar, sj8 sj8Var) {
        this.l = uuid;
        this.c = vz6Var;
        this.d = al6Var;
        this.b = o64Var;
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
        this.k = zi4Var;
        this.h = new px2();
        this.i = obfVar;
        this.j = sj8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new d1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // wr3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // wr3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // wr3
    public final void c(zr3 zr3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            xjd.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = egc.a;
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
        if (zr3Var != null) {
            this.h.i(zr3Var);
            if (this.h.h(zr3Var) == 0) {
                zr3Var.e();
            }
        }
        al6 al6Var = this.d;
        int i3 = this.q;
        ib3 ib3Var = (ib3) al6Var.b;
        if (i3 == 1 && ib3Var.F > 0 && ib3Var.w != -9223372036854775807L) {
            ib3Var.E.add(this);
            Handler handler = ib3Var.K;
            handler.getClass();
            handler.postAtTime(new fe2(this, (byte) 27), this, SystemClock.uptimeMillis() + ib3Var.w);
        } else if (i3 == 0) {
            ib3Var.x.remove(this);
            if (ib3Var.H == this) {
                ib3Var.H = null;
            }
            if (ib3Var.I == this) {
                ib3Var.I = null;
            }
            vz6 vz6Var = ib3Var.n;
            HashSet hashSet = (HashSet) vz6Var.b;
            hashSet.remove(this);
            if (((fb3) vz6Var.c) == this) {
                vz6Var.c = null;
                if (!hashSet.isEmpty()) {
                    fb3 fb3Var = (fb3) hashSet.iterator().next();
                    vz6Var.c = fb3Var;
                    n64 d = fb3Var.b.d();
                    fb3Var.z = d;
                    db3 db3Var = fb3Var.s;
                    String str2 = egc.a;
                    d.getClass();
                    db3Var.getClass();
                    db3Var.obtainMessage(1, new eb3(rc6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), d)).sendToTarget();
                }
            }
            if (ib3Var.w != -9223372036854775807L) {
                Handler handler2 = ib3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                ib3Var.E.remove(this);
            }
        }
        ib3Var.i();
    }

    @Override // wr3
    public final void d(zr3 zr3Var) {
        p();
        if (this.q < 0) {
            xjd.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (zr3Var != null) {
            px2 px2Var = this.h;
            synchronized (px2Var.a) {
                ArrayList arrayList = new ArrayList(px2Var.d);
                arrayList.add(zr3Var);
                px2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) px2Var.b.get(zr3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(px2Var.c);
                    hashSet.add(zr3Var);
                    px2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                px2Var.b.put(zr3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            u0f.p(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new db3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (zr3Var != null && k() && this.h.h(zr3Var) == 1) {
            zr3Var.c(this.p);
        }
        ib3 ib3Var = (ib3) this.d.b;
        if (ib3Var.w != -9223372036854775807L) {
            ib3Var.E.remove(this);
            Handler handler = ib3Var.K;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // wr3
    public final int e() {
        p();
        return this.p;
    }

    @Override // wr3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.w(str, bArr);
    }

    @Override // wr3
    public final vr3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // wr3
    public final qs4 h() {
        p();
        return this.t;
    }

    public final void i(xt2 xt2Var) {
        Set set;
        px2 px2Var = this.h;
        synchronized (px2Var.a) {
            set = px2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            xt2Var.accept((zr3) it.next());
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
        String str3 = egc.a;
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
            xjd.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new yz5());
            return;
        }
        this.p = (byte) 4;
        px2 px2Var = this.h;
        synchronized (px2Var.a) {
            set = px2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((zr3) it.next()).b();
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
            i2 = egc.A(egc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !coe.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof eec) {
                        i2 = 6001;
                    } else if (th instanceof gb3) {
                        i2 = 6003;
                    } else if (th instanceof yz5) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            vd8.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new vr3(i2, th);
        xjd.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            px2 px2Var = this.h;
            synchronized (px2Var.a) {
                set = px2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zr3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            js3.f("Unexpected Throwable subclass", th);
            return;
        } else if (!coe.c(th) && !coe.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || coe.b(th)) {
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
            this.b.u(h, this.j);
            this.t = this.b.g(this.v);
            this.p = (byte) 3;
            px2 px2Var = this.h;
            synchronized (px2Var.a) {
                set = px2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((zr3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.J(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (coe.b(e)) {
                l(1, e);
                return false;
            }
            this.c.J(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (coe.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new yj3((byte) 13);
                List list = this.a;
                if (list != null) {
                    sq5.q(list);
                }
            }
            m64 s = this.b.s(bArr, this.a, i, this.g);
            this.x = s;
            db3 db3Var = this.s;
            String str = egc.a;
            s.getClass();
            db3Var.getClass();
            db3Var.obtainMessage(2, new eb3(rc6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), s)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            xjd.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
