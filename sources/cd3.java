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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class cd3 implements yu3 {
    public final List a;
    public final m94 b;
    public final fj2 c;
    public final u6g d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final zy2 h;
    public final k4i i;
    public final uo8 j;
    public final sm4 k;
    public final UUID l;
    public final Looper m;
    public final c1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public ad3 s;
    public pw4 t;
    public xu3 u;
    public byte[] v;
    public byte[] w;
    public k94 x;
    public ae3 y;
    public l94 z;

    public cd3(UUID uuid, m94 m94Var, fj2 fj2Var, u6g u6gVar, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, sm4 sm4Var, Looper looper, k4i k4iVar, uo8 uo8Var) {
        this.l = uuid;
        this.c = fj2Var;
        this.d = u6gVar;
        this.b = m94Var;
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
        this.k = sm4Var;
        this.h = new zy2();
        this.i = k4iVar;
        this.j = uo8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new c1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // yu3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // yu3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // yu3
    public final void c(bv3 bv3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            cdg.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            c1 c1Var = this.n;
            String str = t7f.a;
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
                this.b.S(bArr);
                this.v = null;
            }
        }
        if (bv3Var != null) {
            this.h.g(bv3Var);
            if (this.h.c(bv3Var) == 0) {
                bv3Var.e();
            }
        }
        u6g u6gVar = this.d;
        int i3 = this.q;
        gd3 gd3Var = (gd3) u6gVar.a;
        if (i3 == 1 && gd3Var.I > 0 && gd3Var.w != -9223372036854775807L) {
            gd3Var.H.add(this);
            Handler handler = gd3Var.N;
            handler.getClass();
            handler.postAtTime(new ed3(this, (byte) 1), this, SystemClock.uptimeMillis() + gd3Var.w);
        } else if (i3 == 0) {
            gd3Var.x.remove(this);
            if (gd3Var.K == this) {
                gd3Var.K = null;
            }
            if (gd3Var.L == this) {
                gd3Var.L = null;
            }
            fj2 fj2Var = gd3Var.n;
            HashSet hashSet = (HashSet) fj2Var.b;
            hashSet.remove(this);
            if (((cd3) fj2Var.c) == this) {
                fj2Var.c = null;
                if (!hashSet.isEmpty()) {
                    cd3 cd3Var = (cd3) hashSet.iterator().next();
                    fj2Var.c = cd3Var;
                    l94 g = cd3Var.b.g();
                    cd3Var.z = g;
                    ad3 ad3Var = cd3Var.s;
                    String str2 = t7f.a;
                    g.getClass();
                    ad3Var.getClass();
                    ad3Var.obtainMessage(1, new bd3(eh6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), g)).sendToTarget();
                }
            }
            if (gd3Var.w != -9223372036854775807L) {
                Handler handler2 = gd3Var.N;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                gd3Var.H.remove(this);
            }
        }
        gd3Var.i();
    }

    @Override // yu3
    public final void d(bv3 bv3Var) {
        p();
        if (this.q < 0) {
            cdg.d("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (bv3Var != null) {
            zy2 zy2Var = this.h;
            synchronized (zy2Var.a) {
                ArrayList arrayList = new ArrayList(zy2Var.d);
                arrayList.add(bv3Var);
                zy2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) zy2Var.b.get(bv3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(zy2Var.c);
                    hashSet.add(bv3Var);
                    zy2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                zy2Var.b.put(bv3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            evh.q(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new ad3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (bv3Var != null && k() && this.h.c(bv3Var) == 1) {
            bv3Var.c(this.p);
        }
        gd3 gd3Var = (gd3) this.d.a;
        if (gd3Var.w != -9223372036854775807L) {
            gd3Var.H.remove(this);
            Handler handler = gd3Var.N;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // yu3
    public final int e() {
        p();
        return this.p;
    }

    @Override // yu3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.N0(str, bArr);
    }

    @Override // yu3
    public final xu3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // yu3
    public final pw4 h() {
        p();
        return this.t;
    }

    public final void i(nv2 nv2Var) {
        Set set;
        zy2 zy2Var = this.h;
        synchronized (zy2Var.a) {
            set = zy2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            nv2Var.accept((bv3) it.next());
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
        String str3 = t7f.a;
        boolean z2 = true;
        if (this.w == null) {
            o(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.G(this.v, this.w);
            } catch (Exception | NoSuchMethodError e) {
                l(1, e);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (h71.e.equals(this.l)) {
            p();
            byte[] bArr2 = this.v;
            Pair pair = null;
            Map e2 = bArr2 == null ? null : this.b.e(bArr2);
            if (e2 != null) {
                long j2 = -9223372036854775807L;
                try {
                    str2 = (String) e2.get("LicenseDurationRemaining");
                } catch (NumberFormatException unused) {
                }
                if (str2 != null) {
                    j = Long.parseLong(str2);
                    Long valueOf = Long.valueOf(j);
                    str = (String) e2.get("PlaybackDurationRemaining");
                    if (str != null) {
                        j2 = Long.parseLong(str);
                    }
                    pair = new Pair(valueOf, Long.valueOf(j2));
                }
                j = -9223372036854775807L;
                Long valueOf2 = Long.valueOf(j);
                str = (String) e2.get("PlaybackDurationRemaining");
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
            cdg.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new q46());
            return;
        }
        this.p = (byte) 4;
        zy2 zy2Var = this.h;
        synchronized (zy2Var.a) {
            set = zy2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((bv3) it.next()).b();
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
            i2 = t7f.C(t7f.D(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !oih.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof m5f) {
                        i2 = 6001;
                    } else if (th instanceof dd3) {
                        i2 = 6003;
                    } else if (th instanceof q46) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            q78.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new xu3(i2, th);
        cdg.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            zy2 zy2Var = this.h;
            synchronized (zy2Var.a) {
                set = zy2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((bv3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            as3.e("Unexpected Throwable subclass", th);
            return;
        } else if (!oih.c(th) && !oih.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || oih.b(th)) {
            this.c.f0(this);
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
            byte[] y = this.b.y();
            this.v = y;
            this.b.I0(y, this.j);
            this.t = this.b.x(this.v);
            this.p = (byte) 3;
            zy2 zy2Var = this.h;
            synchronized (zy2Var.a) {
                set = zy2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((bv3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.f0(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (oih.b(e)) {
                l(1, e);
                return false;
            }
            this.c.f0(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (oih.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new ae3((byte) 16);
                List list = this.a;
                if (list != null) {
                    dv5.q(list);
                }
            }
            k94 A0 = this.b.A0(bArr, this.a, i, this.g);
            this.x = A0;
            ad3 ad3Var = this.s;
            String str = t7f.a;
            A0.getClass();
            ad3Var.getClass();
            ad3Var.obtainMessage(2, new bd3(eh6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), A0)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            cdg.h("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
