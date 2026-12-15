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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(i07 i07Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = i07Var;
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
                        od3Var.b.s(((qy6) obj2).a);
                        vj2Var.c = null;
                        HashSet hashSet = (HashSet) vj2Var.b;
                        wu5 q = wu5.q(hashSet);
                        hashSet.clear();
                        uu5 listIterator = q.listIterator(0);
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
                    vl4 vl4Var = od3Var3.y;
                    vl4Var.getClass();
                    bm2Var = new bm2((byte) 21);
                    ((tu5) vl4Var.b).f();
                    od3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    od3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] r = od3Var3.b.r(od3Var3.v, ((qy6) obj2).a);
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
        f37 f37Var;
        e37 e37Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((e37) this.b).b) {
                f37Var = (f37) ((e37) this.b).d.get();
                e37Var = (e37) this.b;
                d1Var = (d1) e37Var.f;
            }
            if (f37Var == null || e37Var != f37Var.b() || d1Var == null) {
                return;
            }
            f37Var.e((t47) message.obj);
            ((e37) this.b).a(f37Var, d1Var);
            f37Var.e(null);
        }
    }

    private final void c(Message message) {
        h37 h37Var;
        e37 e37Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((e37) this.b).b) {
                h37Var = (h37) ((e37) this.b).d.get();
                e37Var = (e37) this.b;
                d1Var = (d1) e37Var.f;
            }
            if (h37Var == null || e37Var != h37Var.b() || d1Var == null) {
                return;
            }
            h37Var.d((s47) message.obj);
            ((e37) this.b).b(h37Var, d1Var);
            h37Var.d(null);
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
                    ((qtc) this.b).run();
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
                                String str = gmc.a;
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
                fz4 fz4Var = (fz4) this.b;
                ez4 ez4Var = fz4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    ez4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    fz4Var.f.removeMessages(3);
                    fz4Var.j = false;
                    fz4Var.k = true;
                    ez4Var.onLongPress(fz4Var.n);
                    return;
                }
                if (i5 != 3) {
                    gfc.f(message, "Unknown message ");
                    return;
                }
                dz4 dz4Var = fz4Var.h;
                if (dz4Var != null) {
                    if (fz4Var.i) {
                        fz4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) dz4Var).f1(fz4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                gz4 gz4Var = (gz4) this.b;
                hz4 hz4Var = gz4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    hz4Var.onShowPress(gz4Var.m);
                    return;
                }
                if (i6 == 2) {
                    gz4Var.e.removeMessages(3);
                    gz4Var.i = false;
                    gz4Var.j = true;
                    hz4Var.onLongPress(gz4Var.m);
                    return;
                }
                if (i6 != 3) {
                    gfc.f(message, "Unknown message ");
                    return;
                }
                hz4 hz4Var2 = gz4Var.g;
                if (hz4Var2 != null) {
                    if (gz4Var.h) {
                        gz4Var.i = true;
                        return;
                    } else {
                        hz4Var2.onSingleTapConfirmed(gz4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((i07) this.b).j;
                yh9 yh9Var = (yh9) sparseArray.get(i8);
                if (yh9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    yh9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        yh9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                q07 q07Var = (q07) this.b;
                d1 d1Var = q07Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    q07Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (q07Var.r.isEmpty()) {
                        q07Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && q07Var.r.isEmpty()) {
                    q07Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    q07Var.f.h(q07Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    m17 m17Var = (m17) this.b;
                    List list = (List) message.obj;
                    m17Var.G = SystemClock.uptimeMillis();
                    m17Var.s.clear();
                    m17Var.s.addAll(list);
                    m17Var.w.D();
                    return;
                }
                return;
            case 9:
                x17 x17Var = (x17) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    x17Var.n();
                    return;
                } else {
                    if (i10 != 2 || x17Var.N == null) {
                        return;
                    }
                    x17Var.N = null;
                    x17Var.o();
                    return;
                }
            case 10:
                c27 c27Var = (c27) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        c27Var.b = false;
                        c27Var.f((h17) c27Var.h);
                        return;
                    }
                    return;
                }
                c27Var.c = false;
                ul4 ul4Var = (ul4) c27Var.f;
                if (ul4Var != null) {
                    as4 as4Var = (as4) c27Var.n;
                    t55 t55Var = (t55) ul4Var.b;
                    i27 d = t55Var.d(c27Var);
                    if (d != null) {
                        t55Var.m(d, as4Var);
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
                x27 x27Var = (x27) message.obj;
                s37 s37Var = (s37) this.b;
                if (s37Var.X(x27Var)) {
                    w27 w27Var = x27Var.e;
                    w27Var.getClass();
                    w27Var.e();
                    s37Var.g0(x27Var);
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
