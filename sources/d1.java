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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(cy6 cy6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = cy6Var;
    }

    private final void a(Message message) {
        gl2 gl2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            sc3 sc3Var = (sc3) this.b;
            aj2 aj2Var = sc3Var.c;
            if (obj == sc3Var.z) {
                if (sc3Var.p == 2 || sc3Var.k()) {
                    sc3Var.z = null;
                    if (obj2 instanceof Exception) {
                        aj2Var.L((Exception) obj2, false);
                        return;
                    }
                    try {
                        sc3Var.b.r(((kw6) obj2).a);
                        aj2Var.c = null;
                        HashSet hashSet = (HashSet) aj2Var.b;
                        is5 q = is5.q(hashSet);
                        hashSet.clear();
                        gs5 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            sc3 sc3Var2 = (sc3) listIterator.next();
                            if (sc3Var2.n()) {
                                sc3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        aj2Var.L(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            sc3 sc3Var3 = (sc3) this.b;
            if (obj == sc3Var3.x && sc3Var3.k()) {
                sc3Var3.x = null;
                synchronized (sc3Var3.o) {
                    fj4 fj4Var = sc3Var3.y;
                    fj4Var.getClass();
                    gl2Var = new gl2((byte) 21);
                    ((fs5) fj4Var.b).f();
                    sc3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    sc3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] o = sc3Var3.b.o(sc3Var3.v, ((kw6) obj2).a);
                    if (sc3Var3.w != null && o != null && o.length != 0) {
                        sc3Var3.w = o;
                    }
                    sc3Var3.p = (byte) 4;
                    sc3Var3.i(new dv2(gl2Var, (byte) 19));
                } catch (Exception | NoSuchMethodError e2) {
                    sc3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        a17 a17Var;
        z07 z07Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((z07) this.b).b) {
                a17Var = (a17) ((z07) this.b).d.get();
                z07Var = (z07) this.b;
                d1Var = (d1) z07Var.f;
            }
            if (a17Var == null || z07Var != a17Var.b() || d1Var == null) {
                return;
            }
            a17Var.e((o27) message.obj);
            ((z07) this.b).a(a17Var, d1Var);
            a17Var.e(null);
        }
    }

    private final void c(Message message) {
        c17 c17Var;
        z07 z07Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((z07) this.b).b) {
                c17Var = (c17) ((z07) this.b).d.get();
                z07Var = (z07) this.b;
                d1Var = (d1) z07Var.f;
            }
            if (c17Var == null || z07Var != c17Var.b() || d1Var == null) {
                return;
            }
            c17Var.d((n27) message.obj);
            ((z07) this.b).b(c17Var, d1Var);
            c17Var.d(null);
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
                    ((qpc) this.b).run();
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
        fy fyVar;
        fy fyVar2 = null;
        fyVar2 = null;
        fyVar2 = null;
        fyVar2 = null;
        fyVar2 = null;
        fyVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((e1) this.b).h = message.arg1;
                    ((e1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                gy gyVar = (gy) this.b;
                int i = message.what;
                if (i == 1) {
                    fyVar = (fy) message.obj;
                    try {
                        gyVar.a.queueInputBuffer(fyVar.a, 0, fyVar.b, fyVar.d, fyVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = gyVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            gyVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = gyVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                gyVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = gyVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (fyVar2 == null) {
                            gy.e(fyVar2);
                            return;
                        }
                        return;
                    }
                    fyVar = (fy) message.obj;
                    int i2 = fyVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = fyVar.c;
                    long j = fyVar.d;
                    int i3 = fyVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            gyVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (gy.n) {
                                gyVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = gyVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                fyVar2 = fyVar;
                if (fyVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((vc3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        sc3 sc3Var = (sc3) obj;
                        sc3Var.p();
                        if (Arrays.equals(sc3Var.v, bArr)) {
                            if (message.what == 2 && sc3Var.p == 4) {
                                String str = gic.a;
                                sc3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                zx4 zx4Var = (zx4) this.b;
                yx4 yx4Var = zx4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    yx4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    zx4Var.f.removeMessages(3);
                    zx4Var.j = false;
                    zx4Var.k = true;
                    yx4Var.onLongPress(zx4Var.n);
                    return;
                }
                if (i5 != 3) {
                    jnb.f(message, "Unknown message ");
                    return;
                }
                xx4 xx4Var = zx4Var.h;
                if (xx4Var != null) {
                    if (zx4Var.i) {
                        zx4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) xx4Var).f1(zx4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                ay4 ay4Var = (ay4) this.b;
                by4 by4Var = ay4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    by4Var.onShowPress(ay4Var.m);
                    return;
                }
                if (i6 == 2) {
                    ay4Var.e.removeMessages(3);
                    ay4Var.i = false;
                    ay4Var.j = true;
                    by4Var.onLongPress(ay4Var.m);
                    return;
                }
                if (i6 != 3) {
                    jnb.f(message, "Unknown message ");
                    return;
                }
                by4 by4Var2 = ay4Var.g;
                if (by4Var2 != null) {
                    if (ay4Var.h) {
                        ay4Var.i = true;
                        return;
                    } else {
                        by4Var2.onSingleTapConfirmed(ay4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((cy6) this.b).j;
                le9 le9Var = (le9) sparseArray.get(i8);
                if (le9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    le9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        le9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                ky6 ky6Var = (ky6) this.b;
                d1 d1Var = ky6Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    ky6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (ky6Var.r.isEmpty()) {
                        ky6Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && ky6Var.r.isEmpty()) {
                    ky6Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    ky6Var.f.h(ky6Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    hz6 hz6Var = (hz6) this.b;
                    List list = (List) message.obj;
                    hz6Var.G = SystemClock.uptimeMillis();
                    hz6Var.s.clear();
                    hz6Var.s.addAll(list);
                    hz6Var.w.D();
                    return;
                }
                return;
            case 9:
                sz6 sz6Var = (sz6) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    sz6Var.n();
                    return;
                } else {
                    if (i10 != 2 || sz6Var.N == null) {
                        return;
                    }
                    sz6Var.N = null;
                    sz6Var.o();
                    return;
                }
            case 10:
                xz6 xz6Var = (xz6) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        xz6Var.b = false;
                        xz6Var.f((cz6) xz6Var.h);
                        return;
                    }
                    return;
                }
                xz6Var.c = false;
                bo4 bo4Var = (bo4) xz6Var.f;
                if (bo4Var != null) {
                    xq4 xq4Var = (xq4) xz6Var.n;
                    j35 j35Var = (j35) bo4Var.b;
                    e07 d = j35Var.d(xz6Var);
                    if (d != null) {
                        j35Var.m(d, xq4Var);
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
                t07 t07Var = (t07) message.obj;
                n17 n17Var = (n17) this.b;
                if (n17Var.Y(t07Var)) {
                    s07 s07Var = t07Var.e;
                    s07Var.getClass();
                    s07Var.e();
                    n17Var.k0(t07Var);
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
