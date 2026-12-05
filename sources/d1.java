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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(py6 py6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = py6Var;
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
                        sc3Var.b.p(((ww6) obj2).a);
                        aj2Var.c = null;
                        HashSet hashSet = (HashSet) aj2Var.b;
                        rs5 q = rs5.q(hashSet);
                        hashSet.clear();
                        ps5 listIterator = q.listIterator(0);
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
                    qj4 qj4Var = sc3Var3.y;
                    qj4Var.getClass();
                    gl2Var = new gl2((byte) 21);
                    ((os5) qj4Var.b).f();
                    sc3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    sc3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] n = sc3Var3.b.n(sc3Var3.v, ((ww6) obj2).a);
                    if (sc3Var3.w != null && n != null && n.length != 0) {
                        sc3Var3.w = n;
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
        m17 m17Var;
        l17 l17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((l17) this.b).b) {
                m17Var = (m17) ((l17) this.b).d.get();
                l17Var = (l17) this.b;
                d1Var = (d1) l17Var.f;
            }
            if (m17Var == null || l17Var != m17Var.b() || d1Var == null) {
                return;
            }
            m17Var.e((a37) message.obj);
            ((l17) this.b).a(m17Var, d1Var);
            m17Var.e(null);
        }
    }

    private final void c(Message message) {
        o17 o17Var;
        l17 l17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((l17) this.b).b) {
                o17Var = (o17) ((l17) this.b).d.get();
                l17Var = (l17) this.b;
                d1Var = (d1) l17Var.f;
            }
            if (o17Var == null || l17Var != o17Var.b() || d1Var == null) {
                return;
            }
            o17Var.d((z27) message.obj);
            ((l17) this.b).b(o17Var, d1Var);
            o17Var.d(null);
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
                    ((grc) this.b).run();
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
        gy gyVar;
        gy gyVar2 = null;
        gyVar2 = null;
        gyVar2 = null;
        gyVar2 = null;
        gyVar2 = null;
        gyVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((e1) this.b).h = message.arg1;
                    ((e1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                hy hyVar = (hy) this.b;
                int i = message.what;
                if (i == 1) {
                    gyVar = (gy) message.obj;
                    try {
                        hyVar.a.queueInputBuffer(gyVar.a, 0, gyVar.b, gyVar.d, gyVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = hyVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            hyVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = hyVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                hyVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = hyVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (gyVar2 == null) {
                            hy.e(gyVar2);
                            return;
                        }
                        return;
                    }
                    gyVar = (gy) message.obj;
                    int i2 = gyVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = gyVar.c;
                    long j = gyVar.d;
                    int i3 = gyVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            hyVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (hy.n) {
                                hyVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = hyVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                gyVar2 = gyVar;
                if (gyVar2 == null) {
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
                                String str = wjc.a;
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
                jy4 jy4Var = (jy4) this.b;
                iy4 iy4Var = jy4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    iy4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    jy4Var.f.removeMessages(3);
                    jy4Var.j = false;
                    jy4Var.k = true;
                    iy4Var.onLongPress(jy4Var.n);
                    return;
                }
                if (i5 != 3) {
                    ucc.e(message, "Unknown message ");
                    return;
                }
                hy4 hy4Var = jy4Var.h;
                if (hy4Var != null) {
                    if (jy4Var.i) {
                        jy4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) hy4Var).f1(jy4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                ky4 ky4Var = (ky4) this.b;
                ly4 ly4Var = ky4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    ly4Var.onShowPress(ky4Var.m);
                    return;
                }
                if (i6 == 2) {
                    ky4Var.e.removeMessages(3);
                    ky4Var.i = false;
                    ky4Var.j = true;
                    ly4Var.onLongPress(ky4Var.m);
                    return;
                }
                if (i6 != 3) {
                    ucc.e(message, "Unknown message ");
                    return;
                }
                ly4 ly4Var2 = ky4Var.g;
                if (ly4Var2 != null) {
                    if (ky4Var.h) {
                        ky4Var.i = true;
                        return;
                    } else {
                        ly4Var2.onSingleTapConfirmed(ky4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((py6) this.b).j;
                rf9 rf9Var = (rf9) sparseArray.get(i8);
                if (rf9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    rf9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        rf9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                xy6 xy6Var = (xy6) this.b;
                d1 d1Var = xy6Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    xy6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (xy6Var.r.isEmpty()) {
                        xy6Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && xy6Var.r.isEmpty()) {
                    xy6Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    xy6Var.f.h(xy6Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    tz6 tz6Var = (tz6) this.b;
                    List list = (List) message.obj;
                    tz6Var.G = SystemClock.uptimeMillis();
                    tz6Var.s.clear();
                    tz6Var.s.addAll(list);
                    tz6Var.w.D();
                    return;
                }
                return;
            case 9:
                e07 e07Var = (e07) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    e07Var.n();
                    return;
                } else {
                    if (i10 != 2 || e07Var.N == null) {
                        return;
                    }
                    e07Var.N = null;
                    e07Var.o();
                    return;
                }
            case 10:
                j07 j07Var = (j07) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        j07Var.b = false;
                        j07Var.f((oz6) j07Var.h);
                        return;
                    }
                    return;
                }
                j07Var.c = false;
                yi4 yi4Var = (yi4) j07Var.f;
                if (yi4Var != null) {
                    hr4 hr4Var = (hr4) j07Var.n;
                    t35 t35Var = (t35) yi4Var.b;
                    q07 d = t35Var.d(j07Var);
                    if (d != null) {
                        t35Var.m(d, hr4Var);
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
                f17 f17Var = (f17) message.obj;
                z17 z17Var = (z17) this.b;
                if (z17Var.Y(f17Var)) {
                    e17 e17Var = f17Var.e;
                    e17Var.getClass();
                    e17Var.e();
                    z17Var.k0(f17Var);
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
