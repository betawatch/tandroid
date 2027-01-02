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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ja3 implements zr3 {
    public final List a;
    public final u54 b;
    public final yg2 c;
    public final yhg d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final nw2 h;
    public final kfi i;
    public final yi8 j;
    public final mi4 k;
    public final UUID l;
    public final Looper m;
    public final c1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public ha3 s;
    public gs4 t;
    public yr3 u;
    public byte[] v;
    public byte[] w;
    public s54 x;
    public ya3 y;
    public t54 z;

    public ja3(UUID uuid, u54 u54Var, yg2 yg2Var, yhg yhgVar, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, mi4 mi4Var, Looper looper, kfi kfiVar, yi8 yi8Var) {
        this.l = uuid;
        this.c = yg2Var;
        this.d = yhgVar;
        this.b = u54Var;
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
        this.k = mi4Var;
        this.h = new nw2();
        this.i = kfiVar;
        this.j = yi8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new c1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // zr3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // zr3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // zr3
    public final void c(cs3 cs3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            dog.d("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            c1 c1Var = this.n;
            String str = ojf.a;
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
                this.b.J(bArr);
                this.v = null;
            }
        }
        if (cs3Var != null) {
            this.h.g(cs3Var);
            if (this.h.c(cs3Var) == 0) {
                cs3Var.e();
            }
        }
        yhg yhgVar = this.d;
        int i3 = this.q;
        na3 na3Var = (na3) yhgVar.b;
        if (i3 == 1 && na3Var.I > 0 && na3Var.w != -9223372036854775807L) {
            na3Var.H.add(this);
            Handler handler = na3Var.N;
            handler.getClass();
            handler.postAtTime(new la3(this, (byte) 1), this, SystemClock.uptimeMillis() + na3Var.w);
        } else if (i3 == 0) {
            na3Var.x.remove(this);
            if (na3Var.K == this) {
                na3Var.K = null;
            }
            if (na3Var.L == this) {
                na3Var.L = null;
            }
            yg2 yg2Var = na3Var.n;
            HashSet hashSet = (HashSet) yg2Var.b;
            hashSet.remove(this);
            if (((ja3) yg2Var.c) == this) {
                yg2Var.c = null;
                if (!hashSet.isEmpty()) {
                    ja3 ja3Var = (ja3) hashSet.iterator().next();
                    yg2Var.c = ja3Var;
                    t54 f = ja3Var.b.f();
                    ja3Var.z = f;
                    ha3 ha3Var = ja3Var.s;
                    String str2 = ojf.a;
                    f.getClass();
                    ha3Var.getClass();
                    ha3Var.obtainMessage(1, new ia3(sb6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), f)).sendToTarget();
                }
            }
            if (na3Var.w != -9223372036854775807L) {
                Handler handler2 = na3Var.N;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                na3Var.H.remove(this);
            }
        }
        na3Var.j();
    }

    @Override // zr3
    public final void d(cs3 cs3Var) {
        p();
        if (this.q < 0) {
            dog.d("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (cs3Var != null) {
            nw2 nw2Var = this.h;
            synchronized (nw2Var.a) {
                ArrayList arrayList = new ArrayList(nw2Var.d);
                arrayList.add(cs3Var);
                nw2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) nw2Var.b.get(cs3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(nw2Var.c);
                    hashSet.add(cs3Var);
                    nw2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                nw2Var.b.put(cs3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            d7i.q(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new ha3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (cs3Var != null && k() && this.h.c(cs3Var) == 1) {
            cs3Var.c(this.p);
        }
        na3 na3Var = (na3) this.d.b;
        if (na3Var.w != -9223372036854775807L) {
            na3Var.H.remove(this);
            Handler handler = na3Var.N;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // zr3
    public final int e() {
        p();
        return this.p;
    }

    @Override // zr3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.o0(str, bArr);
    }

    @Override // zr3
    public final yr3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // zr3
    public final gs4 h() {
        p();
        return this.t;
    }

    public final void i(ct2 ct2Var) {
        Set set;
        nw2 nw2Var = this.h;
        synchronized (nw2Var.a) {
            set = nw2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ct2Var.accept((cs3) it.next());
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
        String str3 = ojf.a;
        boolean z2 = true;
        if (this.w == null) {
            o(1, z, bArr);
            return;
        }
        if (this.p != 4) {
            try {
                this.b.H(this.v, this.w);
            } catch (Exception | NoSuchMethodError e) {
                l(1, e);
                z2 = false;
            }
            if (!z2) {
                return;
            }
        }
        if (q61.e.equals(this.l)) {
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
            dog.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new ez5());
            return;
        }
        this.p = (byte) 4;
        nw2 nw2Var = this.h;
        synchronized (nw2Var.a) {
            set = nw2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((cs3) it.next()).b();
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
            i2 = ojf.C(ojf.D(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !lvh.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof ghf) {
                        i2 = 6001;
                    } else if (th instanceof ka3) {
                        i2 = 6003;
                    } else if (th instanceof ez5) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            r28.d();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new yr3(i2, th);
        dog.e("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            nw2 nw2Var = this.h;
            synchronized (nw2Var.a) {
                set = nw2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((cs3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            cp3.e("Unexpected Throwable subclass", th);
            return;
        } else if (!lvh.c(th) && !lvh.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || lvh.b(th)) {
            this.c.X(this);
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
            byte[] x = this.b.x();
            this.v = x;
            this.b.b0(x, this.j);
            this.t = this.b.w(this.v);
            this.p = (byte) 3;
            nw2 nw2Var = this.h;
            synchronized (nw2Var.a) {
                set = nw2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((cs3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.X(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (lvh.b(e)) {
                l(1, e);
                return false;
            }
            this.c.X(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (lvh.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new ya3((byte) 19);
                List list = this.a;
                if (list != null) {
                    xp5.q(list);
                }
            }
            s54 Y = this.b.Y(bArr, this.a, i, this.g);
            this.x = Y;
            ha3 ha3Var = this.s;
            String str = ojf.a;
            Y.getClass();
            ha3Var.getClass();
            ha3Var.obtainMessage(2, new ia3(sb6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), Y)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            dog.h("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
