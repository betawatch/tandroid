// default package

import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.PhotoViewer;
import org.webrtc.Logging;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(q17 q17Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = q17Var;
    }

    private final void a(Message message) {
        bm2 bm2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            jd3 jd3Var = (jd3) this.b;
            a57 a57Var = jd3Var.c;
            if (obj == jd3Var.z) {
                if (jd3Var.p == 2 || jd3Var.k()) {
                    jd3Var.z = null;
                    if (obj2 instanceof Exception) {
                        a57Var.L((Exception) obj2, false);
                        return;
                    }
                    try {
                        jd3Var.b.t(((yz6) obj2).a);
                        a57Var.c = null;
                        HashSet hashSet = (HashSet) a57Var.b;
                        lv5 q = lv5.q(hashSet);
                        hashSet.clear();
                        jv5 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            jd3 jd3Var2 = (jd3) listIterator.next();
                            if (jd3Var2.n()) {
                                jd3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        a57Var.L(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            jd3 jd3Var3 = (jd3) this.b;
            if (obj == jd3Var3.x && jd3Var3.k()) {
                jd3Var3.x = null;
                synchronized (jd3Var3.o) {
                    gm3 gm3Var = jd3Var3.y;
                    gm3Var.getClass();
                    bm2Var = new bm2((byte) 21);
                    ((iv5) gm3Var.b).f();
                    jd3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    jd3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] o = jd3Var3.b.o(jd3Var3.v, ((yz6) obj2).a);
                    if (jd3Var3.w != null && o != null && o.length != 0) {
                        jd3Var3.w = o;
                    }
                    jd3Var3.p = (byte) 4;
                    jd3Var3.i(new uv2(bm2Var, (byte) 19));
                } catch (Exception | NoSuchMethodError e2) {
                    jd3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        o47 o47Var;
        n47 n47Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((n47) this.b).b) {
                o47Var = (o47) ((n47) this.b).d.get();
                n47Var = (n47) this.b;
                d1Var = (d1) n47Var.f;
            }
            if (o47Var == null || n47Var != o47Var.b() || d1Var == null) {
                return;
            }
            o47Var.e((b67) message.obj);
            ((n47) this.b).a(o47Var, d1Var);
            o47Var.e(null);
        }
    }

    private final void c(Message message) {
        q47 q47Var;
        n47 n47Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((n47) this.b).b) {
                q47Var = (q47) ((n47) this.b).d.get();
                n47Var = (n47) this.b;
                d1Var = (d1) n47Var.f;
            }
            if (q47Var == null || n47Var != q47Var.b() || d1Var == null) {
                return;
            }
            q47Var.d((a67) message.obj);
            ((n47) this.b).b(q47Var, d1Var);
            q47Var.d(null);
        }
    }

    @Override // android.os.Handler
    public final void dispatchMessage(Message message) {
        switch (this.a) {
            case 14:
                try {
                    super.dispatchMessage(message);
                    return;
                } catch (Exception e) {
                    Logging.e("VoIPEglRenderer", "Exception on VoIPEglRenderer thread", e);
                    ((ixc) this.b).run();
                    throw e;
                }
            default:
                super.dispatchMessage(message);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:149:? A[RETURN, SYNTHETIC] */
    @Override // android.os.Handler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void handleMessage(Message message) {
        qy qyVar;
        qy qyVar2 = null;
        qyVar2 = null;
        qyVar2 = null;
        qyVar2 = null;
        qyVar2 = null;
        qyVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((e1) this.b).h = message.arg1;
                    ((e1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                ry ryVar = (ry) this.b;
                int i = message.what;
                if (i == 1) {
                    qyVar = (qy) message.obj;
                    try {
                        ryVar.a.queueInputBuffer(qyVar.a, 0, qyVar.b, qyVar.d, qyVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = ryVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            ryVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = ryVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                ryVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = ryVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (qyVar2 == null) {
                            ry.b(qyVar2);
                            return;
                        }
                        return;
                    }
                    qyVar = (qy) message.obj;
                    int i2 = qyVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = qyVar.c;
                    long j = qyVar.d;
                    int i3 = qyVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            ryVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (ry.n) {
                                ryVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = ryVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                qyVar2 = qyVar;
                if (qyVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((md3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        jd3 jd3Var = (jd3) obj;
                        jd3Var.p();
                        if (Arrays.equals(jd3Var.v, bArr)) {
                            if (message.what == 2 && jd3Var.p == 4) {
                                String str = spc.a;
                                jd3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                oz4 oz4Var = (oz4) this.b;
                nz4 nz4Var = oz4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    nz4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    oz4Var.f.removeMessages(3);
                    oz4Var.j = false;
                    oz4Var.k = true;
                    nz4Var.onLongPress(oz4Var.n);
                    return;
                }
                if (i5 != 3) {
                    gic.f(message, "Unknown message ");
                    return;
                }
                mz4 mz4Var = oz4Var.h;
                if (mz4Var != null) {
                    if (oz4Var.i) {
                        oz4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) mz4Var).g1(oz4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                pz4 pz4Var = (pz4) this.b;
                qz4 qz4Var = pz4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    qz4Var.onShowPress(pz4Var.m);
                    return;
                }
                if (i6 == 2) {
                    pz4Var.e.removeMessages(3);
                    pz4Var.i = false;
                    pz4Var.j = true;
                    qz4Var.onLongPress(pz4Var.m);
                    return;
                }
                if (i6 != 3) {
                    gic.f(message, "Unknown message ");
                    return;
                }
                qz4 qz4Var2 = pz4Var.g;
                if (qz4Var2 != null) {
                    if (pz4Var.h) {
                        pz4Var.i = true;
                        return;
                    } else {
                        qz4Var2.onSingleTapConfirmed(pz4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((q17) this.b).j;
                zj9 zj9Var = (zj9) sparseArray.get(i8);
                if (zj9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    zj9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        zj9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                z17 z17Var = (z17) this.b;
                d1 d1Var = z17Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    z17Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (z17Var.r.isEmpty()) {
                        z17Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && z17Var.r.isEmpty()) {
                    z17Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    z17Var.f.h(z17Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    v27 v27Var = (v27) this.b;
                    List list = (List) message.obj;
                    v27Var.G = SystemClock.uptimeMillis();
                    v27Var.s.clear();
                    v27Var.s.addAll(list);
                    v27Var.w.D();
                    return;
                }
                return;
            case 9:
                g37 g37Var = (g37) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    g37Var.n();
                    return;
                } else {
                    if (i10 != 2 || g37Var.N == null) {
                        return;
                    }
                    g37Var.N = null;
                    g37Var.o();
                    return;
                }
            case 10:
                l37 l37Var = (l37) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        l37Var.b = false;
                        l37Var.f((q27) l37Var.h);
                        return;
                    }
                    return;
                }
                l37Var.c = false;
                pr4 pr4Var = (pr4) l37Var.f;
                if (pr4Var != null) {
                    ds4 ds4Var = (ds4) l37Var.n;
                    h65 h65Var = (h65) pr4Var.b;
                    r37 d = h65Var.d(l37Var);
                    if (d != null) {
                        h65Var.m(d, ds4Var);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                c(message);
                return;
            case 12:
                b(message);
                return;
            case 13:
                g47 g47Var = (g47) message.obj;
                b57 b57Var = (b57) this.b;
                if (b57Var.Z(g47Var)) {
                    f47 f47Var = g47Var.e;
                    f47Var.getClass();
                    f47Var.e();
                    b57Var.i0(g47Var);
                    return;
                }
                return;
            default:
                super.handleMessage(message);
                return;
        }
    }

    public /* synthetic */ d1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d1(Object obj, Looper looper, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d1(Looper looper, Object obj, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }
}
