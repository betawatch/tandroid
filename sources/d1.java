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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(kx6 kx6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = kx6Var;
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
                        zb3Var.b.r(((rv6) obj2).a);
                        ni2Var.c = null;
                        HashSet hashSet = (HashSet) ni2Var.b;
                        or5 q = or5.q(hashSet);
                        hashSet.clear();
                        mr5 listIterator = q.listIterator(0);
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
                    li4 li4Var = zb3Var3.y;
                    li4Var.getClass();
                    tk2Var = new tk2((byte) 21);
                    ((lr5) li4Var.b).f();
                    zb3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    zb3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] n = zb3Var3.b.n(zb3Var3.v, ((rv6) obj2).a);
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
        h07 h07Var;
        g07 g07Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((g07) this.b).b) {
                h07Var = (h07) ((g07) this.b).d.get();
                g07Var = (g07) this.b;
                d1Var = (d1) g07Var.f;
            }
            if (h07Var == null || g07Var != h07Var.b() || d1Var == null) {
                return;
            }
            h07Var.e((v17) message.obj);
            ((g07) this.b).a(h07Var, d1Var);
            h07Var.e(null);
        }
    }

    private final void c(Message message) {
        j07 j07Var;
        g07 g07Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((g07) this.b).b) {
                j07Var = (j07) ((g07) this.b).d.get();
                g07Var = (g07) this.b;
                d1Var = (d1) g07Var.f;
            }
            if (j07Var == null || g07Var != j07Var.b() || d1Var == null) {
                return;
            }
            j07Var.d((u17) message.obj);
            ((g07) this.b).b(j07Var, d1Var);
            j07Var.d(null);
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
                    ((woc) this.b).run();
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
                                String str = mhc.a;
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
                fx4 fx4Var = (fx4) this.b;
                ex4 ex4Var = fx4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    ex4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    fx4Var.f.removeMessages(3);
                    fx4Var.j = false;
                    fx4Var.k = true;
                    ex4Var.onLongPress(fx4Var.n);
                    return;
                }
                if (i5 != 3) {
                    rmb.f(message, "Unknown message ");
                    return;
                }
                dx4 dx4Var = fx4Var.h;
                if (dx4Var != null) {
                    if (fx4Var.i) {
                        fx4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) dx4Var).f1(fx4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                gx4 gx4Var = (gx4) this.b;
                hx4 hx4Var = gx4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    hx4Var.onShowPress(gx4Var.m);
                    return;
                }
                if (i6 == 2) {
                    gx4Var.e.removeMessages(3);
                    gx4Var.i = false;
                    gx4Var.j = true;
                    hx4Var.onLongPress(gx4Var.m);
                    return;
                }
                if (i6 != 3) {
                    rmb.f(message, "Unknown message ");
                    return;
                }
                hx4 hx4Var2 = gx4Var.g;
                if (hx4Var2 != null) {
                    if (gx4Var.h) {
                        gx4Var.i = true;
                        return;
                    } else {
                        hx4Var2.onSingleTapConfirmed(gx4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((kx6) this.b).j;
                wd9 wd9Var = (wd9) sparseArray.get(i8);
                if (wd9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    wd9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        wd9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                sx6 sx6Var = (sx6) this.b;
                d1 d1Var = sx6Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    sx6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (sx6Var.r.isEmpty()) {
                        sx6Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && sx6Var.r.isEmpty()) {
                    sx6Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    sx6Var.f.h(sx6Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    oy6 oy6Var = (oy6) this.b;
                    List list = (List) message.obj;
                    oy6Var.G = SystemClock.uptimeMillis();
                    oy6Var.s.clear();
                    oy6Var.s.addAll(list);
                    oy6Var.w.D();
                    return;
                }
                return;
            case 9:
                zy6 zy6Var = (zy6) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    zy6Var.n();
                    return;
                } else {
                    if (i10 != 2 || zy6Var.N == null) {
                        return;
                    }
                    zy6Var.N = null;
                    zy6Var.o();
                    return;
                }
            case 10:
                ez6 ez6Var = (ez6) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        ez6Var.b = false;
                        ez6Var.f((jy6) ez6Var.h);
                        return;
                    }
                    return;
                }
                ez6Var.c = false;
                th4 th4Var = (th4) ez6Var.f;
                if (th4Var != null) {
                    eq4 eq4Var = (eq4) ez6Var.n;
                    p25 p25Var = (p25) th4Var.b;
                    lz6 d = p25Var.d(ez6Var);
                    if (d != null) {
                        p25Var.m(d, eq4Var);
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
                a07 a07Var = (a07) message.obj;
                u07 u07Var = (u07) this.b;
                if (u07Var.Y(a07Var)) {
                    zz6 zz6Var = a07Var.e;
                    zz6Var.getClass();
                    zz6Var.e();
                    u07Var.j0(a07Var);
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
