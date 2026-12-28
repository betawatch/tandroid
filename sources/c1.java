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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class c1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(n07 n07Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = n07Var;
    }

    private final void a(Message message) {
        gn7 gn7Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            cd3 cd3Var = (cd3) this.b;
            fj2 fj2Var = cd3Var.c;
            if (obj == cd3Var.z) {
                if (cd3Var.p == 2 || cd3Var.k()) {
                    cd3Var.z = null;
                    if (obj2 instanceof Exception) {
                        fj2Var.c0((Exception) obj2, false);
                        return;
                    }
                    try {
                        cd3Var.b.q0(((wy6) obj2).a);
                        fj2Var.c = null;
                        HashSet hashSet = (HashSet) fj2Var.b;
                        dv5 q = dv5.q(hashSet);
                        hashSet.clear();
                        xr4 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            cd3 cd3Var2 = (cd3) listIterator.next();
                            if (cd3Var2.n()) {
                                cd3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        fj2Var.c0(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            cd3 cd3Var3 = (cd3) this.b;
            if (obj == cd3Var3.x && cd3Var3.k()) {
                cd3Var3.x = null;
                synchronized (cd3Var3.o) {
                    ae3 ae3Var = cd3Var3.y;
                    ae3Var.getClass();
                    gn7Var = new gn7();
                    ((bv5) ae3Var.b).g();
                    cd3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    cd3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] a0 = cd3Var3.b.a0(cd3Var3.v, ((wy6) obj2).a);
                    if (cd3Var3.w != null && a0 != null && a0.length != 0) {
                        cd3Var3.w = a0;
                    }
                    cd3Var3.p = (byte) 4;
                    cd3Var3.i(new zn2(gn7Var, (byte) 20));
                } catch (Exception | NoSuchMethodError e2) {
                    cd3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        j37 j37Var;
        i37 i37Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((i37) this.b).b) {
                j37Var = (j37) ((i37) this.b).d.get();
                i37Var = (i37) this.b;
                c1Var = (c1) i37Var.f;
            }
            if (j37Var == null || i37Var != j37Var.b() || c1Var == null) {
                return;
            }
            j37Var.e((x47) message.obj);
            ((i37) this.b).a(j37Var, c1Var);
            j37Var.e(null);
        }
    }

    private final void c(Message message) {
        l37 l37Var;
        i37 i37Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((i37) this.b).b) {
                l37Var = (l37) ((i37) this.b).d.get();
                i37Var = (i37) this.b;
                c1Var = (c1) i37Var.f;
            }
            if (l37Var == null || i37Var != l37Var.b() || c1Var == null) {
                return;
            }
            l37Var.d((w47) message.obj);
            ((i37) this.b).b(l37Var, c1Var);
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
                    ((ogf) this.b).run();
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
        ez ezVar;
        ez ezVar2 = null;
        ezVar2 = null;
        ezVar2 = null;
        ezVar2 = null;
        ezVar2 = null;
        ezVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((d1) this.b).h = message.arg1;
                    ((d1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                fz fzVar = (fz) this.b;
                int i = message.what;
                if (i == 1) {
                    ezVar = (ez) message.obj;
                    try {
                        fzVar.a.queueInputBuffer(ezVar.a, 0, ezVar.b, ezVar.d, ezVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = fzVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            fzVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = fzVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                fzVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = fzVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (ezVar2 == null) {
                            fz.b(ezVar2);
                            return;
                        }
                        return;
                    }
                    ezVar = (ez) message.obj;
                    int i2 = ezVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = ezVar.c;
                    long j = ezVar.d;
                    int i3 = ezVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            fzVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (fz.n) {
                                fzVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = fzVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                ezVar2 = ezVar;
                if (ezVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((gd3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        cd3 cd3Var = (cd3) obj;
                        cd3Var.p();
                        if (Arrays.equals(cd3Var.v, bArr)) {
                            if (message.what == 2 && cd3Var.p == 4) {
                                String str = t7f.a;
                                cd3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                j05 j05Var = (j05) this.b;
                i05 i05Var = j05Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    i05Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    j05Var.f.removeMessages(3);
                    j05Var.j = false;
                    j05Var.k = true;
                    i05Var.onLongPress(j05Var.n);
                    return;
                }
                if (i5 != 3) {
                    wte.h(message, "Unknown message ");
                    return;
                }
                h05 h05Var = j05Var.h;
                if (h05Var != null) {
                    if (j05Var.i) {
                        j05Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) h05Var).g1(j05Var.n);
                        return;
                    }
                }
                return;
            case 5:
                k05 k05Var = (k05) this.b;
                l05 l05Var = k05Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    l05Var.onShowPress(k05Var.m);
                    return;
                }
                if (i6 == 2) {
                    k05Var.e.removeMessages(3);
                    k05Var.i = false;
                    k05Var.j = true;
                    l05Var.onLongPress(k05Var.m);
                    return;
                }
                if (i6 != 3) {
                    wte.h(message, "Unknown message ");
                    return;
                }
                l05 l05Var2 = k05Var.g;
                if (l05Var2 != null) {
                    if (k05Var.h) {
                        k05Var.i = true;
                        return;
                    } else {
                        l05Var2.onSingleTapConfirmed(k05Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((n07) this.b).j;
                hh9 hh9Var = (hh9) sparseArray.get(i8);
                if (hh9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    hh9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        hh9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                v07 v07Var = (v07) this.b;
                c1 c1Var = v07Var.Q;
                int i9 = message.what;
                if (i9 == 1) {
                    v07Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (v07Var.r.isEmpty()) {
                        v07Var.i(2);
                        c1Var.removeMessages(2);
                        c1Var.removeMessages(3);
                        c1Var.sendMessageDelayed(c1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && v07Var.r.isEmpty()) {
                    v07Var.i(3);
                    c1Var.removeMessages(2);
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    v07Var.f.h(v07Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    q17 q17Var = (q17) this.b;
                    List list = (List) message.obj;
                    q17Var.J = SystemClock.uptimeMillis();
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
                    if (i10 != 2 || b27Var.Q == null) {
                        return;
                    }
                    b27Var.Q = null;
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
                mk4 mk4Var = (mk4) g27Var.f;
                if (mk4Var != null) {
                    ys4 ys4Var = (ys4) g27Var.n;
                    m75 m75Var = (m75) mk4Var.a;
                    n27 d = m75Var.d(g27Var);
                    if (d != null) {
                        m75Var.m(d, ys4Var);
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
                c37 c37Var = (c37) message.obj;
                bl2 bl2Var = (bl2) this.b;
                if (bl2Var.B(c37Var)) {
                    b37 b37Var = c37Var.e;
                    b37Var.getClass();
                    b37Var.e();
                    bl2Var.H(c37Var);
                    return;
                }
                return;
            default:
                super.handleMessage(message);
                return;
        }
    }

    public /* synthetic */ c1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1(Object obj, Looper looper, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c1(Looper looper, Object obj, byte b) {
        super(looper);
        this.a = b;
        this.b = obj;
    }
}
