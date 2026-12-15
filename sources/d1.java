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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(o07 o07Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = o07Var;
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
                        od3Var.b.s(((wy6) obj2).a);
                        vj2Var.c = null;
                        HashSet hashSet = (HashSet) vj2Var.b;
                        bv5 q = bv5.q(hashSet);
                        hashSet.clear();
                        zu5 listIterator = q.listIterator(0);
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
                    ((yu5) yl4Var.b).f();
                    od3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    od3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] r = od3Var3.b.r(od3Var3.v, ((wy6) obj2).a);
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
        l37 l37Var;
        k37 k37Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((k37) this.b).b) {
                l37Var = (l37) ((k37) this.b).d.get();
                k37Var = (k37) this.b;
                d1Var = (d1) k37Var.f;
            }
            if (l37Var == null || k37Var != l37Var.b() || d1Var == null) {
                return;
            }
            l37Var.e((z47) message.obj);
            ((k37) this.b).a(l37Var, d1Var);
            l37Var.e(null);
        }
    }

    private final void c(Message message) {
        n37 n37Var;
        k37 k37Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((k37) this.b).b) {
                n37Var = (n37) ((k37) this.b).d.get();
                k37Var = (k37) this.b;
                d1Var = (d1) k37Var.f;
            }
            if (n37Var == null || k37Var != n37Var.b() || d1Var == null) {
                return;
            }
            n37Var.d((y47) message.obj);
            ((k37) this.b).b(n37Var, d1Var);
            n37Var.d(null);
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
                    ((cuc) this.b).run();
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
                                String str = smc.a;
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
                kz4 kz4Var = (kz4) this.b;
                jz4 jz4Var = kz4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    jz4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    kz4Var.f.removeMessages(3);
                    kz4Var.j = false;
                    kz4Var.k = true;
                    jz4Var.onLongPress(kz4Var.n);
                    return;
                }
                if (i5 != 3) {
                    rfc.f(message, "Unknown message ");
                    return;
                }
                iz4 iz4Var = kz4Var.h;
                if (iz4Var != null) {
                    if (kz4Var.i) {
                        kz4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) iz4Var).f1(kz4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                lz4 lz4Var = (lz4) this.b;
                mz4 mz4Var = lz4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    mz4Var.onShowPress(lz4Var.m);
                    return;
                }
                if (i6 == 2) {
                    lz4Var.e.removeMessages(3);
                    lz4Var.i = false;
                    lz4Var.j = true;
                    mz4Var.onLongPress(lz4Var.m);
                    return;
                }
                if (i6 != 3) {
                    rfc.f(message, "Unknown message ");
                    return;
                }
                mz4 mz4Var2 = lz4Var.g;
                if (mz4Var2 != null) {
                    if (lz4Var.h) {
                        lz4Var.i = true;
                        return;
                    } else {
                        mz4Var2.onSingleTapConfirmed(lz4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((o07) this.b).j;
                ei9 ei9Var = (ei9) sparseArray.get(i8);
                if (ei9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    ei9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        ei9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                w07 w07Var = (w07) this.b;
                d1 d1Var = w07Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    w07Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (w07Var.r.isEmpty()) {
                        w07Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && w07Var.r.isEmpty()) {
                    w07Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    w07Var.f.h(w07Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    s17 s17Var = (s17) this.b;
                    List list = (List) message.obj;
                    s17Var.G = SystemClock.uptimeMillis();
                    s17Var.s.clear();
                    s17Var.s.addAll(list);
                    s17Var.w.D();
                    return;
                }
                return;
            case 9:
                d27 d27Var = (d27) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    d27Var.n();
                    return;
                } else {
                    if (i10 != 2 || d27Var.N == null) {
                        return;
                    }
                    d27Var.N = null;
                    d27Var.o();
                    return;
                }
            case 10:
                i27 i27Var = (i27) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        i27Var.b = false;
                        i27Var.f((n17) i27Var.h);
                        return;
                    }
                    return;
                }
                i27Var.c = false;
                xl4 xl4Var = (xl4) i27Var.f;
                if (xl4Var != null) {
                    ds4 ds4Var = (ds4) i27Var.n;
                    y55 y55Var = (y55) xl4Var.b;
                    o27 d = y55Var.d(i27Var);
                    if (d != null) {
                        y55Var.m(d, ds4Var);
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
                d37 d37Var = (d37) message.obj;
                y37 y37Var = (y37) this.b;
                if (y37Var.X(d37Var)) {
                    c37 c37Var = d37Var.e;
                    c37Var.getClass();
                    c37Var.e();
                    y37Var.g0(d37Var);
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
