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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(m07 m07Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = m07Var;
    }

    private final void a(Message message) {
        bm2 bm2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            od3 od3Var = (od3) this.b;
            vj2 vj2Var = od3Var.c;
            if (obj == od3Var.z) {
                if (od3Var.p == 2 || od3Var.k()) {
                    od3Var.z = null;
                    if (obj2 instanceof Exception) {
                        vj2Var.J((Exception) obj2, false);
                        return;
                    }
                    try {
                        od3Var.b.s(((uy6) obj2).a);
                        vj2Var.c = null;
                        HashSet hashSet = (HashSet) vj2Var.b;
                        zu5 q = zu5.q(hashSet);
                        hashSet.clear();
                        xu5 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            od3 od3Var2 = (od3) listIterator.next();
                            if (od3Var2.n()) {
                                od3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        vj2Var.J(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            od3 od3Var3 = (od3) this.b;
            if (obj == od3Var3.x && od3Var3.k()) {
                od3Var3.x = null;
                synchronized (od3Var3.o) {
                    yl4 yl4Var = od3Var3.y;
                    yl4Var.getClass();
                    bm2Var = new bm2((byte) 21);
                    ((wu5) yl4Var.b).f();
                    od3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    od3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] r = od3Var3.b.r(od3Var3.v, ((uy6) obj2).a);
                    if (od3Var3.w != null && r != null && r.length != 0) {
                        od3Var3.w = r;
                    }
                    od3Var3.p = (byte) 4;
                    od3Var3.i(new ow2(bm2Var, (byte) 18));
                } catch (Exception | NoSuchMethodError e2) {
                    od3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        j37 j37Var;
        i37 i37Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((i37) this.b).b) {
                j37Var = (j37) ((i37) this.b).d.get();
                i37Var = (i37) this.b;
                d1Var = (d1) i37Var.f;
            }
            if (j37Var == null || i37Var != j37Var.b() || d1Var == null) {
                return;
            }
            j37Var.e((x47) message.obj);
            ((i37) this.b).a(j37Var, d1Var);
            j37Var.e(null);
        }
    }

    private final void c(Message message) {
        l37 l37Var;
        i37 i37Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((i37) this.b).b) {
                l37Var = (l37) ((i37) this.b).d.get();
                i37Var = (i37) this.b;
                d1Var = (d1) i37Var.f;
            }
            if (l37Var == null || i37Var != l37Var.b() || d1Var == null) {
                return;
            }
            l37Var.d((w47) message.obj);
            ((i37) this.b).b(l37Var, d1Var);
            l37Var.d(null);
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
                    ((auc) this.b).run();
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
                    ArrayList arrayList = ((sd3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        od3 od3Var = (od3) obj;
                        od3Var.p();
                        if (Arrays.equals(od3Var.v, bArr)) {
                            if (message.what == 2 && od3Var.p == 4) {
                                String str = pmc.a;
                                od3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                iz4 iz4Var = (iz4) this.b;
                hz4 hz4Var = iz4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    hz4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    iz4Var.f.removeMessages(3);
                    iz4Var.j = false;
                    iz4Var.k = true;
                    hz4Var.onLongPress(iz4Var.n);
                    return;
                }
                if (i5 != 3) {
                    pfc.f(message, "Unknown message ");
                    return;
                }
                gz4 gz4Var = iz4Var.h;
                if (gz4Var != null) {
                    if (iz4Var.i) {
                        iz4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) gz4Var).f1(iz4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                jz4 jz4Var = (jz4) this.b;
                kz4 kz4Var = jz4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    kz4Var.onShowPress(jz4Var.m);
                    return;
                }
                if (i6 == 2) {
                    jz4Var.e.removeMessages(3);
                    jz4Var.i = false;
                    jz4Var.j = true;
                    kz4Var.onLongPress(jz4Var.m);
                    return;
                }
                if (i6 != 3) {
                    pfc.f(message, "Unknown message ");
                    return;
                }
                kz4 kz4Var2 = jz4Var.g;
                if (kz4Var2 != null) {
                    if (jz4Var.h) {
                        jz4Var.i = true;
                        return;
                    } else {
                        kz4Var2.onSingleTapConfirmed(jz4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((m07) this.b).j;
                ci9 ci9Var = (ci9) sparseArray.get(i8);
                if (ci9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    ci9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        ci9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                u07 u07Var = (u07) this.b;
                d1 d1Var = u07Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    u07Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (u07Var.r.isEmpty()) {
                        u07Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && u07Var.r.isEmpty()) {
                    u07Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    u07Var.f.h(u07Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    q17 q17Var = (q17) this.b;
                    List list = (List) message.obj;
                    q17Var.G = SystemClock.uptimeMillis();
                    q17Var.s.clear();
                    q17Var.s.addAll(list);
                    q17Var.w.D();
                    return;
                }
                return;
            case 9:
                b27 b27Var = (b27) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    b27Var.n();
                    return;
                } else {
                    if (i10 != 2 || b27Var.N == null) {
                        return;
                    }
                    b27Var.N = null;
                    b27Var.o();
                    return;
                }
            case 10:
                g27 g27Var = (g27) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        g27Var.b = false;
                        g27Var.f((l17) g27Var.h);
                        return;
                    }
                    return;
                }
                g27Var.c = false;
                xl4 xl4Var = (xl4) g27Var.f;
                if (xl4Var != null) {
                    ds4 ds4Var = (ds4) g27Var.n;
                    w55 w55Var = (w55) xl4Var.b;
                    m27 d = w55Var.d(g27Var);
                    if (d != null) {
                        w55Var.m(d, ds4Var);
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
                b37 b37Var = (b37) message.obj;
                w37 w37Var = (w37) this.b;
                if (w37Var.X(b37Var)) {
                    a37 a37Var = b37Var.e;
                    a37Var.getClass();
                    a37Var.e();
                    w37Var.g0(b37Var);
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
