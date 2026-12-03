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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(ey6 ey6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = ey6Var;
    }

    private final void a(Message message) {
        hl2 hl2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            tc3 tc3Var = (tc3) this.b;
            bj2 bj2Var = tc3Var.c;
            if (obj == tc3Var.z) {
                if (tc3Var.p == 2 || tc3Var.k()) {
                    tc3Var.z = null;
                    if (obj2 instanceof Exception) {
                        bj2Var.L((Exception) obj2, false);
                        return;
                    }
                    try {
                        tc3Var.b.r(((mw6) obj2).a);
                        bj2Var.c = null;
                        HashSet hashSet = (HashSet) bj2Var.b;
                        ks5 q = ks5.q(hashSet);
                        hashSet.clear();
                        is5 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            tc3 tc3Var2 = (tc3) listIterator.next();
                            if (tc3Var2.n()) {
                                tc3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        bj2Var.L(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            tc3 tc3Var3 = (tc3) this.b;
            if (obj == tc3Var3.x && tc3Var3.k()) {
                tc3Var3.x = null;
                synchronized (tc3Var3.o) {
                    gj4 gj4Var = tc3Var3.y;
                    gj4Var.getClass();
                    hl2Var = new hl2((byte) 21);
                    ((hs5) gj4Var.b).f();
                    tc3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    tc3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] o = tc3Var3.b.o(tc3Var3.v, ((mw6) obj2).a);
                    if (tc3Var3.w != null && o != null && o.length != 0) {
                        tc3Var3.w = o;
                    }
                    tc3Var3.p = (byte) 4;
                    tc3Var3.i(new ev2(hl2Var, (byte) 19));
                } catch (Exception | NoSuchMethodError e2) {
                    tc3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        c17 c17Var;
        b17 b17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((b17) this.b).b) {
                c17Var = (c17) ((b17) this.b).d.get();
                b17Var = (b17) this.b;
                d1Var = (d1) b17Var.f;
            }
            if (c17Var == null || b17Var != c17Var.b() || d1Var == null) {
                return;
            }
            c17Var.e((q27) message.obj);
            ((b17) this.b).a(c17Var, d1Var);
            c17Var.e(null);
        }
    }

    private final void c(Message message) {
        e17 e17Var;
        b17 b17Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((b17) this.b).b) {
                e17Var = (e17) ((b17) this.b).d.get();
                b17Var = (b17) this.b;
                d1Var = (d1) b17Var.f;
            }
            if (e17Var == null || b17Var != e17Var.b() || d1Var == null) {
                return;
            }
            e17Var.d((p27) message.obj);
            ((b17) this.b).b(e17Var, d1Var);
            e17Var.d(null);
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
                    ArrayList arrayList = ((wc3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        tc3 tc3Var = (tc3) obj;
                        tc3Var.p();
                        if (Arrays.equals(tc3Var.v, bArr)) {
                            if (message.what == 2 && tc3Var.p == 4) {
                                String str = hic.a;
                                tc3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                by4 by4Var = (by4) this.b;
                ay4 ay4Var = by4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    ay4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    by4Var.f.removeMessages(3);
                    by4Var.j = false;
                    by4Var.k = true;
                    ay4Var.onLongPress(by4Var.n);
                    return;
                }
                if (i5 != 3) {
                    knb.f(message, "Unknown message ");
                    return;
                }
                zx4 zx4Var = by4Var.h;
                if (zx4Var != null) {
                    if (by4Var.i) {
                        by4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) zx4Var).f1(by4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                cy4 cy4Var = (cy4) this.b;
                dy4 dy4Var = cy4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    dy4Var.onShowPress(cy4Var.m);
                    return;
                }
                if (i6 == 2) {
                    cy4Var.e.removeMessages(3);
                    cy4Var.i = false;
                    cy4Var.j = true;
                    dy4Var.onLongPress(cy4Var.m);
                    return;
                }
                if (i6 != 3) {
                    knb.f(message, "Unknown message ");
                    return;
                }
                dy4 dy4Var2 = cy4Var.g;
                if (dy4Var2 != null) {
                    if (cy4Var.h) {
                        cy4Var.i = true;
                        return;
                    } else {
                        dy4Var2.onSingleTapConfirmed(cy4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((ey6) this.b).j;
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
                my6 my6Var = (my6) this.b;
                d1 d1Var = my6Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    my6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (my6Var.r.isEmpty()) {
                        my6Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && my6Var.r.isEmpty()) {
                    my6Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    my6Var.f.h(my6Var.h);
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
                do4 do4Var = (do4) yz6Var.f;
                if (do4Var != null) {
                    zq4 zq4Var = (zq4) yz6Var.n;
                    l35 l35Var = (l35) do4Var.b;
                    f07 d = l35Var.d(yz6Var);
                    if (d != null) {
                        l35Var.m(d, zq4Var);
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
                p17 p17Var = (p17) this.b;
                if (p17Var.Y(u07Var)) {
                    t07 t07Var = u07Var.e;
                    t07Var.getClass();
                    t07Var.e();
                    p17Var.k0(u07Var);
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
