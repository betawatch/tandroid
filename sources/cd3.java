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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cd3 implements ut3 {
    public final List a;
    public final m84 b;
    public final jj2 c;
    public final fid d;
    public final boolean e;
    public final boolean f;
    public final HashMap g;
    public final lz2 h;
    public final egf i;
    public final jo8 j;
    public final hl4 k;
    public final UUID l;
    public final Looper m;
    public final d1 n;
    public final Object o;
    public byte p;
    public int q;
    public HandlerThread r;
    public ad3 s;
    public yu4 t;
    public tt3 u;
    public byte[] v;
    public byte[] w;
    public k84 x;
    public so4 y;
    public l84 z;

    public cd3(UUID uuid, m84 m84Var, jj2 jj2Var, fid fidVar, List list, boolean z, boolean z2, byte[] bArr, HashMap hashMap, hl4 hl4Var, Looper looper, egf egfVar, jo8 jo8Var) {
        this.l = uuid;
        this.c = jj2Var;
        this.d = fidVar;
        this.b = m84Var;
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
        this.k = hl4Var;
        this.h = new lz2();
        this.i = egfVar;
        this.j = jo8Var;
        this.p = (byte) 2;
        this.m = looper;
        this.n = new d1(this, looper, (byte) 2);
        this.o = new Object();
    }

    @Override // ut3
    public final UUID a() {
        p();
        return this.l;
    }

    @Override // ut3
    public final boolean b() {
        p();
        return this.e;
    }

    @Override // ut3
    public final void c(xt3 xt3Var) {
        p();
        int i = this.q;
        if (i <= 0) {
            ood.c("DefaultDrmSession", "release() called on a session that's already fully released.");
            return;
        }
        int i2 = i - 1;
        this.q = i2;
        if (i2 == 0) {
            this.p = (byte) 0;
            d1 d1Var = this.n;
            String str = wkc.a;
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
                this.b.m(bArr);
                this.v = null;
            }
        }
        if (xt3Var != null) {
            this.h.i(xt3Var);
            if (this.h.h(xt3Var) == 0) {
                xt3Var.e();
            }
        }
        fid fidVar = this.d;
        int i3 = this.q;
        gd3 gd3Var = (gd3) fidVar.b;
        if (i3 == 1 && gd3Var.F > 0 && gd3Var.w != -9223372036854775807L) {
            gd3Var.E.add(this);
            Handler handler = gd3Var.K;
            handler.getClass();
            handler.postAtTime(new ed3(this, (byte) 1), this, SystemClock.uptimeMillis() + gd3Var.w);
        } else if (i3 == 0) {
            gd3Var.x.remove(this);
            if (gd3Var.H == this) {
                gd3Var.H = null;
            }
            if (gd3Var.I == this) {
                gd3Var.I = null;
            }
            jj2 jj2Var = gd3Var.n;
            HashSet hashSet = (HashSet) jj2Var.b;
            hashSet.remove(this);
            if (((cd3) jj2Var.c) == this) {
                jj2Var.c = null;
                if (!hashSet.isEmpty()) {
                    cd3 cd3Var = (cd3) hashSet.iterator().next();
                    jj2Var.c = cd3Var;
                    l84 e = cd3Var.b.e();
                    cd3Var.z = e;
                    ad3 ad3Var = cd3Var.s;
                    String str2 = wkc.a;
                    e.getClass();
                    ad3Var.getClass();
                    ad3Var.obtainMessage(1, new bd3(eg6.h.getAndIncrement(), true, SystemClock.elapsedRealtime(), e)).sendToTarget();
                }
            }
            if (gd3Var.w != -9223372036854775807L) {
                Handler handler2 = gd3Var.K;
                handler2.getClass();
                handler2.removeCallbacksAndMessages(this);
                gd3Var.E.remove(this);
            }
        }
        gd3Var.j();
    }

    @Override // ut3
    public final void d(xt3 xt3Var) {
        p();
        if (this.q < 0) {
            ood.c("DefaultDrmSession", "Session reference count less than zero: " + this.q);
            this.q = 0;
        }
        if (xt3Var != null) {
            lz2 lz2Var = this.h;
            synchronized (lz2Var.a) {
                ArrayList arrayList = new ArrayList(lz2Var.d);
                arrayList.add(xt3Var);
                lz2Var.d = DesugarCollections.unmodifiableList(arrayList);
                Integer num = (Integer) lz2Var.b.get(xt3Var);
                if (num == null) {
                    HashSet hashSet = new HashSet(lz2Var.c);
                    hashSet.add(xt3Var);
                    lz2Var.c = DesugarCollections.unmodifiableSet(hashSet);
                }
                lz2Var.b.put(xt3Var, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
            }
        }
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            p5f.p(this.p == 2);
            HandlerThread handlerThread = new HandlerThread("ExoPlayer:DrmRequestHandler");
            this.r = handlerThread;
            handlerThread.start();
            this.s = new ad3(this, this.r.getLooper());
            if (n()) {
                j(true);
            }
        } else if (xt3Var != null && k() && this.h.h(xt3Var) == 1) {
            xt3Var.c(this.p);
        }
        gd3 gd3Var = (gd3) this.d.b;
        if (gd3Var.w != -9223372036854775807L) {
            gd3Var.E.remove(this);
            Handler handler = gd3Var.K;
            handler.getClass();
            handler.removeCallbacksAndMessages(this);
        }
    }

    @Override // ut3
    public final int e() {
        p();
        return this.p;
    }

    @Override // ut3
    public final boolean f(String str) {
        p();
        byte[] bArr = this.v;
        bArr.getClass();
        return this.b.x(str, bArr);
    }

    @Override // ut3
    public final tt3 g() {
        p();
        if (this.p == 1) {
            return this.u;
        }
        return null;
    }

    @Override // ut3
    public final yu4 h() {
        p();
        return this.t;
    }

    public final void i(uv2 uv2Var) {
        Set set;
        lz2 lz2Var = this.h;
        synchronized (lz2Var.a) {
            set = lz2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            uv2Var.accept((xt3) it.next());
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
        String str3 = wkc.a;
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
            ood.b("DefaultDrmSession", "Offline license has expired or will expire soon. Remaining seconds: " + min);
            o(2, z, bArr);
            return;
        }
        if (min <= 0) {
            l(2, new k36());
            return;
        }
        this.p = (byte) 4;
        lz2 lz2Var = this.h;
        synchronized (lz2Var.a) {
            set = lz2Var.c;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((xt3) it.next()).b();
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
            i2 = wkc.A(wkc.B(((MediaDrm.MediaDrmStateException) th).getDiagnosticInfo()));
        } else {
            if (!(th instanceof MediaDrmResetException)) {
                if (!(th instanceof NotProvisionedException) && !vse.b(th)) {
                    if (th instanceof DeniedByServerException) {
                        i2 = 6007;
                    } else if (th instanceof wic) {
                        i2 = 6001;
                    } else if (th instanceof dd3) {
                        i2 = 6003;
                    } else if (th instanceof k36) {
                        i2 = 6008;
                    } else if (i != 1) {
                        if (i == 2) {
                            i2 = 6004;
                        } else if (i != 3) {
                            mc8.i();
                            return;
                        }
                    }
                }
                i2 = 6002;
            }
            i2 = 6006;
        }
        this.u = new tt3(i2, th);
        ood.d("DefaultDrmSession", "DRM session error", th);
        if (th instanceof Exception) {
            lz2 lz2Var = this.h;
            synchronized (lz2Var.a) {
                set = lz2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((xt3) it.next()).d((Exception) th);
            }
        } else if (!(th instanceof Error)) {
            hu3.e("Unexpected Throwable subclass", th);
            return;
        } else if (!vse.c(th) && !vse.b(th)) {
            throw ((Error) th);
        }
        if (this.p != 4) {
            this.p = (byte) 1;
        }
    }

    public final void m(Throwable th, boolean z) {
        if ((th instanceof NotProvisionedException) || vse.b(th)) {
            this.c.H(this);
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
            byte[] i = this.b.i();
            this.v = i;
            this.b.u(i, this.j);
            this.t = this.b.g(this.v);
            this.p = (byte) 3;
            lz2 lz2Var = this.h;
            synchronized (lz2Var.a) {
                set = lz2Var.c;
            }
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((xt3) it.next()).c(3);
            }
            this.v.getClass();
            return true;
        } catch (NotProvisionedException unused) {
            this.c.H(this);
            return false;
        } catch (Exception e) {
            e = e;
            if (vse.b(e)) {
                l(1, e);
                return false;
            }
            this.c.H(this);
            return false;
        } catch (NoSuchMethodError e2) {
            e = e2;
            if (vse.b(e)) {
            }
        }
    }

    public final void o(int i, boolean z, byte[] bArr) {
        try {
            synchronized (this.o) {
                this.y = new so4((byte) 10);
                List list = this.a;
                if (list != null) {
                    cu5.q(list);
                }
            }
            k84 s = this.b.s(bArr, this.a, i, this.g);
            this.x = s;
            ad3 ad3Var = this.s;
            String str = wkc.a;
            s.getClass();
            ad3Var.getClass();
            ad3Var.obtainMessage(2, new bd3(eg6.h.getAndIncrement(), z, SystemClock.elapsedRealtime(), s)).sendToTarget();
        } catch (Exception | NoSuchMethodError e) {
            m(e, true);
        }
    }

    public final void p() {
        Thread currentThread = Thread.currentThread();
        Looper looper = this.m;
        if (currentThread != looper.getThread()) {
            ood.g("DefaultDrmSession", "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: " + Thread.currentThread().getName() + "\nExpected thread: " + looper.getThread().getName(), new IllegalStateException());
        }
    }
}
