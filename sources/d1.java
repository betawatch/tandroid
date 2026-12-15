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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(l07 l07Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = l07Var;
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
                        od3Var.b.s(((ty6) obj2).a);
                        vj2Var.c = null;
                        HashSet hashSet = (HashSet) vj2Var.b;
                        yu5 q = yu5.q(hashSet);
                        hashSet.clear();
                        wu5 listIterator = q.listIterator(0);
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
                    xl4 xl4Var = od3Var3.y;
                    xl4Var.getClass();
                    bm2Var = new bm2((byte) 21);
                    ((vu5) xl4Var.b).f();
                    od3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    od3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] r = od3Var3.b.r(od3Var3.v, ((ty6) obj2).a);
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
        i37 i37Var;
        h37 h37Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((h37) this.b).b) {
                i37Var = (i37) ((h37) this.b).d.get();
                h37Var = (h37) this.b;
                d1Var = (d1) h37Var.f;
            }
            if (i37Var == null || h37Var != i37Var.b() || d1Var == null) {
                return;
            }
            i37Var.e((w47) message.obj);
            ((h37) this.b).a(i37Var, d1Var);
            i37Var.e(null);
        }
    }

    private final void c(Message message) {
        k37 k37Var;
        h37 h37Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((h37) this.b).b) {
                k37Var = (k37) ((h37) this.b).d.get();
                h37Var = (h37) this.b;
                d1Var = (d1) h37Var.f;
            }
            if (k37Var == null || h37Var != k37Var.b() || d1Var == null) {
                return;
            }
            k37Var.d((v47) message.obj);
            ((h37) this.b).b(k37Var, d1Var);
            k37Var.d(null);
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
                    ((ytc) this.b).run();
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
                                String str = nmc.a;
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
                hz4 hz4Var = (hz4) this.b;
                gz4 gz4Var = hz4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    gz4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    hz4Var.f.removeMessages(3);
                    hz4Var.j = false;
                    hz4Var.k = true;
                    gz4Var.onLongPress(hz4Var.n);
                    return;
                }
                if (i5 != 3) {
                    nfc.f(message, "Unknown message ");
                    return;
                }
                fz4 fz4Var = hz4Var.h;
                if (fz4Var != null) {
                    if (hz4Var.i) {
                        hz4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) fz4Var).f1(hz4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                iz4 iz4Var = (iz4) this.b;
                jz4 jz4Var = iz4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    jz4Var.onShowPress(iz4Var.m);
                    return;
                }
                if (i6 == 2) {
                    iz4Var.e.removeMessages(3);
                    iz4Var.i = false;
                    iz4Var.j = true;
                    jz4Var.onLongPress(iz4Var.m);
                    return;
                }
                if (i6 != 3) {
                    nfc.f(message, "Unknown message ");
                    return;
                }
                jz4 jz4Var2 = iz4Var.g;
                if (jz4Var2 != null) {
                    if (iz4Var.h) {
                        iz4Var.i = true;
                        return;
                    } else {
                        jz4Var2.onSingleTapConfirmed(iz4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((l07) this.b).j;
                bi9 bi9Var = (bi9) sparseArray.get(i8);
                if (bi9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    bi9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        bi9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                t07 t07Var = (t07) this.b;
                d1 d1Var = t07Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    t07Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (t07Var.r.isEmpty()) {
                        t07Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && t07Var.r.isEmpty()) {
                    t07Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    t07Var.f.h(t07Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    p17 p17Var = (p17) this.b;
                    List list = (List) message.obj;
                    p17Var.G = SystemClock.uptimeMillis();
                    p17Var.s.clear();
                    p17Var.s.addAll(list);
                    p17Var.w.D();
                    return;
                }
                return;
            case 9:
                a27 a27Var = (a27) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    a27Var.n();
                    return;
                } else {
                    if (i10 != 2 || a27Var.N == null) {
                        return;
                    }
                    a27Var.N = null;
                    a27Var.o();
                    return;
                }
            case 10:
                f27 f27Var = (f27) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        f27Var.b = false;
                        f27Var.f((k17) f27Var.h);
                        return;
                    }
                    return;
                }
                f27Var.c = false;
                wl4 wl4Var = (wl4) f27Var.f;
                if (wl4Var != null) {
                    cs4 cs4Var = (cs4) f27Var.n;
                    v55 v55Var = (v55) wl4Var.b;
                    l27 d = v55Var.d(f27Var);
                    if (d != null) {
                        v55Var.m(d, cs4Var);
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
                a37 a37Var = (a37) message.obj;
                v37 v37Var = (v37) this.b;
                if (v37Var.X(a37Var)) {
                    z27 z27Var = a37Var.e;
                    z27Var.getClass();
                    z27Var.e();
                    v37Var.g0(a37Var);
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
