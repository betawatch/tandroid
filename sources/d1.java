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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(uy6 uy6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = uy6Var;
    }

    private final void a(Message message) {
        ll2 ll2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            xc3 xc3Var = (xc3) this.b;
            fj2 fj2Var = xc3Var.c;
            if (obj == xc3Var.z) {
                if (xc3Var.p == 2 || xc3Var.k()) {
                    xc3Var.z = null;
                    if (obj2 instanceof Exception) {
                        fj2Var.I((Exception) obj2, false);
                        return;
                    }
                    try {
                        xc3Var.b.q(((cx6) obj2).a);
                        fj2Var.c = null;
                        HashSet hashSet = (HashSet) fj2Var.b;
                        ys5 q = ys5.q(hashSet);
                        hashSet.clear();
                        ws5 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            xc3 xc3Var2 = (xc3) listIterator.next();
                            if (xc3Var2.n()) {
                                xc3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        fj2Var.I(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            xc3 xc3Var3 = (xc3) this.b;
            if (obj == xc3Var3.x && xc3Var3.k()) {
                xc3Var3.x = null;
                synchronized (xc3Var3.o) {
                    xu4 xu4Var = xc3Var3.y;
                    xu4Var.getClass();
                    ll2Var = new ll2((byte) 21);
                    ((vs5) xu4Var.b).f();
                    xc3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    xc3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] o = xc3Var3.b.o(xc3Var3.v, ((cx6) obj2).a);
                    if (xc3Var3.w != null && o != null && o.length != 0) {
                        xc3Var3.w = o;
                    }
                    xc3Var3.p = (byte) 4;
                    xc3Var3.i(new yv2(ll2Var, (byte) 18));
                } catch (Exception | NoSuchMethodError e2) {
                    xc3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        s17 s17Var;
        r17 r17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((r17) this.b).b) {
                s17Var = (s17) ((r17) this.b).d.get();
                r17Var = (r17) this.b;
                d1Var = (d1) r17Var.f;
            }
            if (s17Var == null || r17Var != s17Var.b() || d1Var == null) {
                return;
            }
            s17Var.e((g37) message.obj);
            ((r17) this.b).a(s17Var, d1Var);
            s17Var.e(null);
        }
    }

    private final void c(Message message) {
        u17 u17Var;
        r17 r17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((r17) this.b).b) {
                u17Var = (u17) ((r17) this.b).d.get();
                r17Var = (r17) this.b;
                d1Var = (d1) r17Var.f;
            }
            if (u17Var == null || r17Var != u17Var.b() || d1Var == null) {
                return;
            }
            u17Var.d((f37) message.obj);
            ((r17) this.b).b(u17Var, d1Var);
            u17Var.d(null);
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
                    ((orc) this.b).run();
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
        ly lyVar;
        ly lyVar2 = null;
        lyVar2 = null;
        lyVar2 = null;
        lyVar2 = null;
        lyVar2 = null;
        lyVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((e1) this.b).h = message.arg1;
                    ((e1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                my myVar = (my) this.b;
                int i = message.what;
                if (i == 1) {
                    lyVar = (ly) message.obj;
                    try {
                        myVar.a.queueInputBuffer(lyVar.a, 0, lyVar.b, lyVar.d, lyVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = myVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            myVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = myVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                myVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = myVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (lyVar2 == null) {
                            my.e(lyVar2);
                            return;
                        }
                        return;
                    }
                    lyVar = (ly) message.obj;
                    int i2 = lyVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = lyVar.c;
                    long j = lyVar.d;
                    int i3 = lyVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            myVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (my.n) {
                                myVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = myVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                lyVar2 = lyVar;
                if (lyVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((bd3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        xc3 xc3Var = (xc3) obj;
                        xc3Var.p();
                        if (Arrays.equals(xc3Var.v, bArr)) {
                            if (message.what == 2 && xc3Var.p == 4) {
                                String str = dkc.a;
                                xc3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                py4 py4Var = (py4) this.b;
                oy4 oy4Var = py4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    oy4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    py4Var.f.removeMessages(3);
                    py4Var.j = false;
                    py4Var.k = true;
                    oy4Var.onLongPress(py4Var.n);
                    return;
                }
                if (i5 != 3) {
                    lec.e(message, "Unknown message ");
                    return;
                }
                ny4 ny4Var = py4Var.h;
                if (ny4Var != null) {
                    if (py4Var.i) {
                        py4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) ny4Var).f1(py4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                qy4 qy4Var = (qy4) this.b;
                ry4 ry4Var = qy4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    ry4Var.onShowPress(qy4Var.m);
                    return;
                }
                if (i6 == 2) {
                    qy4Var.e.removeMessages(3);
                    qy4Var.i = false;
                    qy4Var.j = true;
                    ry4Var.onLongPress(qy4Var.m);
                    return;
                }
                if (i6 != 3) {
                    lec.e(message, "Unknown message ");
                    return;
                }
                ry4 ry4Var2 = qy4Var.g;
                if (ry4Var2 != null) {
                    if (qy4Var.h) {
                        qy4Var.i = true;
                        return;
                    } else {
                        ry4Var2.onSingleTapConfirmed(qy4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((uy6) this.b).j;
                bg9 bg9Var = (bg9) sparseArray.get(i8);
                if (bg9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    bg9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        bg9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                cz6 cz6Var = (cz6) this.b;
                d1 d1Var = cz6Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    cz6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (cz6Var.r.isEmpty()) {
                        cz6Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && cz6Var.r.isEmpty()) {
                    cz6Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    cz6Var.f.h(cz6Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    zz6 zz6Var = (zz6) this.b;
                    List list = (List) message.obj;
                    zz6Var.G = SystemClock.uptimeMillis();
                    zz6Var.s.clear();
                    zz6Var.s.addAll(list);
                    zz6Var.w.D();
                    return;
                }
                return;
            case 9:
                k07 k07Var = (k07) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    k07Var.n();
                    return;
                } else {
                    if (i10 != 2 || k07Var.N == null) {
                        return;
                    }
                    k07Var.N = null;
                    k07Var.o();
                    return;
                }
            case 10:
                p07 p07Var = (p07) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        p07Var.b = false;
                        p07Var.f((uz6) p07Var.h);
                        return;
                    }
                    return;
                }
                p07Var.c = false;
                kt4 kt4Var = (kt4) p07Var.f;
                if (kt4Var != null) {
                    jr4 jr4Var = (jr4) p07Var.n;
                    z35 z35Var = (z35) kt4Var.b;
                    w07 d = z35Var.d(p07Var);
                    if (d != null) {
                        z35Var.m(d, jr4Var);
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
                l17 l17Var = (l17) message.obj;
                f27 f27Var = (f27) this.b;
                if (f27Var.Y(l17Var)) {
                    k17 k17Var = l17Var.e;
                    k17Var.getClass();
                    k17Var.e();
                    f27Var.j0(l17Var);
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
