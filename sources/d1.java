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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(lx6 lx6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = lx6Var;
    }

    private final void a(Message message) {
        tk2 tk2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            zb3 zb3Var = (zb3) this.b;
            ni2 ni2Var = zb3Var.c;
            if (obj == zb3Var.z) {
                if (zb3Var.p == 2 || zb3Var.k()) {
                    zb3Var.z = null;
                    if (obj2 instanceof Exception) {
                        ni2Var.J((Exception) obj2, false);
                        return;
                    }
                    try {
                        zb3Var.b.r(((sv6) obj2).a);
                        ni2Var.c = null;
                        HashSet hashSet = (HashSet) ni2Var.b;
                        pr5 q = pr5.q(hashSet);
                        hashSet.clear();
                        nr5 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            zb3 zb3Var2 = (zb3) listIterator.next();
                            if (zb3Var2.n()) {
                                zb3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        ni2Var.J(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            zb3 zb3Var3 = (zb3) this.b;
            if (obj == zb3Var3.x && zb3Var3.k()) {
                zb3Var3.x = null;
                synchronized (zb3Var3.o) {
                    mi4 mi4Var = zb3Var3.y;
                    mi4Var.getClass();
                    tk2Var = new tk2((byte) 21);
                    ((mr5) mi4Var.b).f();
                    zb3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    zb3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] n = zb3Var3.b.n(zb3Var3.v, ((sv6) obj2).a);
                    if (zb3Var3.w != null && n != null && n.length != 0) {
                        zb3Var3.w = n;
                    }
                    zb3Var3.p = (byte) 4;
                    zb3Var3.i(new ku2(tk2Var, (byte) 19));
                } catch (Exception | NoSuchMethodError e2) {
                    zb3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        i07 i07Var;
        h07 h07Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((h07) this.b).b) {
                i07Var = (i07) ((h07) this.b).d.get();
                h07Var = (h07) this.b;
                d1Var = (d1) h07Var.f;
            }
            if (i07Var == null || h07Var != i07Var.b() || d1Var == null) {
                return;
            }
            i07Var.e((w17) message.obj);
            ((h07) this.b).a(i07Var, d1Var);
            i07Var.e(null);
        }
    }

    private final void c(Message message) {
        k07 k07Var;
        h07 h07Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((h07) this.b).b) {
                k07Var = (k07) ((h07) this.b).d.get();
                h07Var = (h07) this.b;
                d1Var = (d1) h07Var.f;
            }
            if (k07Var == null || h07Var != k07Var.b() || d1Var == null) {
                return;
            }
            k07Var.d((v17) message.obj);
            ((h07) this.b).b(k07Var, d1Var);
            k07Var.d(null);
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
                    ((toc) this.b).run();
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
        rx rxVar;
        rx rxVar2 = null;
        rxVar2 = null;
        rxVar2 = null;
        rxVar2 = null;
        rxVar2 = null;
        rxVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((e1) this.b).h = message.arg1;
                    ((e1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                sx sxVar = (sx) this.b;
                int i = message.what;
                if (i == 1) {
                    rxVar = (rx) message.obj;
                    try {
                        sxVar.a.queueInputBuffer(rxVar.a, 0, rxVar.b, rxVar.d, rxVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = sxVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            sxVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = sxVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                sxVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = sxVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (rxVar2 == null) {
                            sx.d(rxVar2);
                            return;
                        }
                        return;
                    }
                    rxVar = (rx) message.obj;
                    int i2 = rxVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = rxVar.c;
                    long j = rxVar.d;
                    int i3 = rxVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            sxVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (sx.n) {
                                sxVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = sxVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                rxVar2 = rxVar;
                if (rxVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((cc3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        zb3 zb3Var = (zb3) obj;
                        zb3Var.p();
                        if (Arrays.equals(zb3Var.v, bArr)) {
                            if (message.what == 2 && zb3Var.p == 4) {
                                String str = jhc.a;
                                zb3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                gx4 gx4Var = (gx4) this.b;
                fx4 fx4Var = gx4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    fx4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    gx4Var.f.removeMessages(3);
                    gx4Var.j = false;
                    gx4Var.k = true;
                    fx4Var.onLongPress(gx4Var.n);
                    return;
                }
                if (i5 != 3) {
                    qmb.f(message, "Unknown message ");
                    return;
                }
                ex4 ex4Var = gx4Var.h;
                if (ex4Var != null) {
                    if (gx4Var.i) {
                        gx4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) ex4Var).f1(gx4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                hx4 hx4Var = (hx4) this.b;
                ix4 ix4Var = hx4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    ix4Var.onShowPress(hx4Var.m);
                    return;
                }
                if (i6 == 2) {
                    hx4Var.e.removeMessages(3);
                    hx4Var.i = false;
                    hx4Var.j = true;
                    ix4Var.onLongPress(hx4Var.m);
                    return;
                }
                if (i6 != 3) {
                    qmb.f(message, "Unknown message ");
                    return;
                }
                ix4 ix4Var2 = hx4Var.g;
                if (ix4Var2 != null) {
                    if (hx4Var.h) {
                        hx4Var.i = true;
                        return;
                    } else {
                        ix4Var2.onSingleTapConfirmed(hx4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((lx6) this.b).j;
                vd9 vd9Var = (vd9) sparseArray.get(i8);
                if (vd9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    vd9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        vd9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                tx6 tx6Var = (tx6) this.b;
                d1 d1Var = tx6Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    tx6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (tx6Var.r.isEmpty()) {
                        tx6Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && tx6Var.r.isEmpty()) {
                    tx6Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    tx6Var.f.h(tx6Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    py6 py6Var = (py6) this.b;
                    List list = (List) message.obj;
                    py6Var.G = SystemClock.uptimeMillis();
                    py6Var.s.clear();
                    py6Var.s.addAll(list);
                    py6Var.w.D();
                    return;
                }
                return;
            case 9:
                az6 az6Var = (az6) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    az6Var.n();
                    return;
                } else {
                    if (i10 != 2 || az6Var.N == null) {
                        return;
                    }
                    az6Var.N = null;
                    az6Var.o();
                    return;
                }
            case 10:
                fz6 fz6Var = (fz6) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        fz6Var.b = false;
                        fz6Var.f((ky6) fz6Var.h);
                        return;
                    }
                    return;
                }
                fz6Var.c = false;
                uh4 uh4Var = (uh4) fz6Var.f;
                if (uh4Var != null) {
                    fq4 fq4Var = (fq4) fz6Var.n;
                    q25 q25Var = (q25) uh4Var.b;
                    mz6 d = q25Var.d(fz6Var);
                    if (d != null) {
                        q25Var.m(d, fq4Var);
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
                b07 b07Var = (b07) message.obj;
                v07 v07Var = (v07) this.b;
                if (v07Var.Y(b07Var)) {
                    a07 a07Var = b07Var.e;
                    a07Var.getClass();
                    a07Var.e();
                    v07Var.j0(b07Var);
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
