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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class jd3 implements ku3 {
    public final List a;
    public final z84 b;
    public final a57 c;
    public final cq6 d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final sz2 h;
    public final klf i;
    public final vq8 j;
    public final sl4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public hd3 s;
    public uv4 t;
    public ju3 u;
    public byte[] v;
    public byte[] w;
    public x84 x;
    public gm3 y;
    public y84 z;

    public jd3(UUID uuid, z84 z84Var, a57 a57Var, cq6 cq6Var, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, sl4 sl4Var, Looper looper, klf klfVar, vq8 vq8Var) {
        this.l = uuid;
        this.c = a57Var;
        this.d = cq6Var;
        this.b = z84Var;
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
        this.k = sl4Var;
        this.h = new sz2();
        this.i = klfVar;
        this.j = vq8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new d1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // ku3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // ku3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // ku3
    public final void c(nu3 nu3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            rtd.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = spc.a;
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
                this.b.l(bArr);
                this.v = null;
            }
        }
        if (nu3Var != null) {
            this.h.i(nu3Var);
            if (this.h.c(nu3Var) == 0) {
                nu3Var.e();
            }
        }
        cq6 cq6Var = this.d;
        int i3 = this.q;
        md3 md3Var = (md3) cq6Var.b;
        if (i3 == 1 && md3Var.F > 0 && md3Var.w != -9223372036854775807L) {
            md3Var.E.add(this);
            Handler handler = md3Var.K;
            handler.getClass();
            handler.postAtTime(new pe2(this, (byte) 29), this, SystemClock.uptimeMillis() + md3Var.w);
        } else if (i3 == 0) {
            md3Var.x.remove(this);
            if (md3Var.H == this) {
                md3Var.H = null;
            }
            if (md3Var.I == this) {
                md3Var.I = null;
            }
            a57 a57Var = md3Var.n;
            HashSet hashSet = (HashSet) a57Var.b;
            hashSet.remove(this);
            if (((jd3) a57Var.c) == this) {
                a57Var.c = null;
                if (!hashSet.isEmpty()) {
                    jd3 jd3Var = (jd3) hashSet.iterator().next();
                    a57Var.c = jd3Var;
                    y84 f = jd3Var.b.f();
                    jd3Var.z = f;
                    hd3 hd3Var = jd3Var.s;
                    String str2 = spc.a;
                    f.getClass();
                    hd3Var.getClass();
                    hd3Var.obtainMessage(1, new id3(qh6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), f)).sendToTarget();
                }
            }
            if (md3Var.w != -9223372036854775807L) {
                Handler handler2 = md3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                md3Var.E.remove(this);
            }
        }
        md3Var.i();
    }

    @Override // ku3
    public final void d(nu3 nu3Var) {
        p();
        if (this.q < 0) {
            rtd.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (nu3Var != null) {
            sz2 sz2Var = this.h;
            synchronized (sz2Var.a) {
                ArrayList arrayList = new ArrayList(sz2Var.d);
                arrayList.add(nu3Var);
                sz2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) sz2Var.b.get(nu3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(sz2Var.c);
                    hashSet.add(nu3Var);
                    sz2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                sz2Var.b.put(nu3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            uaf.p(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new hd3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (nu3Var != null && k() && this.h.c(nu3Var) == 1) {
            nu3Var.c(this.p);
        }
        md3 md3Var = (md3) this.d.b;
        if (md3Var.w != -9223372036854775807L) {
            md3Var.E.remove(this);
            Handler handler = md3Var.K;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // ku3
    public final int e() {
        p();
        return this.p;
    }

    @Override // ku3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.z(str, bArr);
    }

    @Override // ku3
    public final ju3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // ku3
    public final uv4 h() {
        p();
        return this.t;
    }

    public final void i(cw2 cw2Var) {
        Set set;
        sz2 sz2Var = this.h;
        synchronized (sz2Var.a) {
            set = sz2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            cw2Var.accept((nu3) it.next());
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
        String str3 = spc.a;
        boolean z2 = true;
        if (this.w == null) {
            o(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.k(this.v, this.w);
            } catch (Exception | NoSuchMethodError e) {
                l(1, e);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (x61.e.equals(this.l)) {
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
            rtd.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new u46());
            return;
        }
        this.p = (byte) 4;
        sz2 sz2Var = this.h;
        synchronized (sz2Var.a) {
            set = sz2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((nu3) it.next()).b();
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
            i2 = spc.A(spc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !yxe.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof inc) {
                        i2 = 6001;
                    } else if (th instanceof kd3) {
                        i2 = 6003;
                    } else if (th instanceof u46) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            ze8.h();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new ju3(i2, th);
        rtd.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            sz2 sz2Var = this.h;
            synchronized (sz2Var.a) {
                set = sz2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((nu3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            xu3.f("Unexpected Throwable subclass", th);
            return;
        } else if (!yxe.c(th) && !yxe.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || yxe.b(th)) {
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
            byte[] j = this.b.j();
            this.v = j;
            this.b.x(j, this.j);
            this.t = this.b.i(this.v);
            this.p = (byte) 3;
            sz2 sz2Var = this.h;
            synchronized (sz2Var.a) {
                set = sz2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((nu3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.N(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (yxe.b(e)) {
                l(1, e);
                return false;
            }
            this.c.N(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (yxe.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new gm3((byte) 14);
                List list = this.a;
                if (list != null) {
                    lv5.q(list);
                }
            }
            x84 u = this.b.u(bArr, this.a, i, this.g);
            this.x = u;
            hd3 hd3Var = this.s;
            String str = spc.a;
            u.getClass();
            hd3Var.getClass();
            hd3Var.obtainMessage(2, new id3(qh6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), u)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            rtd.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
