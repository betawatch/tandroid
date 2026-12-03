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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(dy6 dy6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = dy6Var;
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
                        sc3Var.b.r(((lw6) obj2).a);
                        aj2Var.c = null;
                        HashSet hashSet = (HashSet) aj2Var.b;
                        js5 q = js5.q(hashSet);
                        hashSet.clear();
                        hs5 listIterator = q.listIterator(0);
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
                    gj4 gj4Var = sc3Var3.y;
                    gj4Var.getClass();
                    gl2Var = new gl2((byte) 21);
                    ((gs5) gj4Var.b).f();
                    sc3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    sc3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] o = sc3Var3.b.o(sc3Var3.v, ((lw6) obj2).a);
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
        b17 b17Var;
        a17 a17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((a17) this.b).b) {
                b17Var = (b17) ((a17) this.b).d.get();
                a17Var = (a17) this.b;
                d1Var = (d1) a17Var.f;
            }
            if (b17Var == null || a17Var != b17Var.b() || d1Var == null) {
                return;
            }
            b17Var.e((p27) message.obj);
            ((a17) this.b).a(b17Var, d1Var);
            b17Var.e(null);
        }
    }

    private final void c(Message message) {
        d17 d17Var;
        a17 a17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((a17) this.b).b) {
                d17Var = (d17) ((a17) this.b).d.get();
                a17Var = (a17) this.b;
                d1Var = (d1) a17Var.f;
            }
            if (d17Var == null || a17Var != d17Var.b() || d1Var == null) {
                return;
            }
            d17Var.d((o27) message.obj);
            ((a17) this.b).b(d17Var, d1Var);
            d17Var.d(null);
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
                    ((rpc) this.b).run();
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
                                String str = hic.a;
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
                ay4 ay4Var = (ay4) this.b;
                zx4 zx4Var = ay4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    zx4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    ay4Var.f.removeMessages(3);
                    ay4Var.j = false;
                    ay4Var.k = true;
                    zx4Var.onLongPress(ay4Var.n);
                    return;
                }
                if (i5 != 3) {
                    knb.f(message, "Unknown message ");
                    return;
                }
                yx4 yx4Var = ay4Var.h;
                if (yx4Var != null) {
                    if (ay4Var.i) {
                        ay4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) yx4Var).f1(ay4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                by4 by4Var = (by4) this.b;
                cy4 cy4Var = by4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    cy4Var.onShowPress(by4Var.m);
                    return;
                }
                if (i6 == 2) {
                    by4Var.e.removeMessages(3);
                    by4Var.i = false;
                    by4Var.j = true;
                    cy4Var.onLongPress(by4Var.m);
                    return;
                }
                if (i6 != 3) {
                    knb.f(message, "Unknown message ");
                    return;
                }
                cy4 cy4Var2 = by4Var.g;
                if (cy4Var2 != null) {
                    if (by4Var.h) {
                        by4Var.i = true;
                        return;
                    } else {
                        cy4Var2.onSingleTapConfirmed(by4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((dy6) this.b).j;
                me9 me9Var = (me9) sparseArray.get(i8);
                if (me9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    me9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        me9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                ly6 ly6Var = (ly6) this.b;
                d1 d1Var = ly6Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    ly6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (ly6Var.r.isEmpty()) {
                        ly6Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && ly6Var.r.isEmpty()) {
                    ly6Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    ly6Var.f.h(ly6Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    iz6 iz6Var = (iz6) this.b;
                    List list = (List) message.obj;
                    iz6Var.G = SystemClock.uptimeMillis();
                    iz6Var.s.clear();
                    iz6Var.s.addAll(list);
                    iz6Var.w.D();
                    return;
                }
                return;
            case 9:
                tz6 tz6Var = (tz6) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    tz6Var.n();
                    return;
                } else {
                    if (i10 != 2 || tz6Var.N == null) {
                        return;
                    }
                    tz6Var.N = null;
                    tz6Var.o();
                    return;
                }
            case 10:
                yz6 yz6Var = (yz6) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        yz6Var.b = false;
                        yz6Var.f((dz6) yz6Var.h);
                        return;
                    }
                    return;
                }
                yz6Var.c = false;
                co4 co4Var = (co4) yz6Var.f;
                if (co4Var != null) {
                    yq4 yq4Var = (yq4) yz6Var.n;
                    k35 k35Var = (k35) co4Var.b;
                    f07 d = k35Var.d(yz6Var);
                    if (d != null) {
                        k35Var.m(d, yq4Var);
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
                u07 u07Var = (u07) message.obj;
                o17 o17Var = (o17) this.b;
                if (o17Var.Y(u07Var)) {
                    t07 t07Var = u07Var.e;
                    t07Var.getClass();
                    t07Var.e();
                    o17Var.k0(u07Var);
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
