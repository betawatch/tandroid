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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(nw6 nw6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = nw6Var;
    }

    private final void a(Message message) {
        ak2 ak2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            fb3 fb3Var = (fb3) this.b;
            vz6 vz6Var = fb3Var.c;
            if (obj == fb3Var.z) {
                if (fb3Var.p == 2 || fb3Var.k()) {
                    fb3Var.z = null;
                    if (obj2 instanceof Exception) {
                        vz6Var.E((Exception) obj2, false);
                        return;
                    }
                    try {
                        fb3Var.b.o(((uu6) obj2).a);
                        vz6Var.c = null;
                        HashSet hashSet = (HashSet) vz6Var.b;
                        sq5 q = sq5.q(hashSet);
                        hashSet.clear();
                        qq5 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            fb3 fb3Var2 = (fb3) listIterator.next();
                            if (fb3Var2.n()) {
                                fb3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        vz6Var.E(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            fb3 fb3Var3 = (fb3) this.b;
            if (obj == fb3Var3.x && fb3Var3.k()) {
                fb3Var3.x = null;
                synchronized (fb3Var3.o) {
                    yj3 yj3Var = fb3Var3.y;
                    yj3Var.getClass();
                    ak2Var = new ak2((byte) 21);
                    ((pq5) yj3Var.b).f();
                    fb3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    fb3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] l = fb3Var3.b.l(fb3Var3.v, ((uu6) obj2).a);
                    if (fb3Var3.w != null && l != null && l.length != 0) {
                        fb3Var3.w = l;
                    }
                    fb3Var3.p = (byte) 4;
                    fb3Var3.i(new hu2(ak2Var, (byte) 18));
                } catch (Exception | NoSuchMethodError e2) {
                    fb3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        jz6 jz6Var;
        iz6 iz6Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((iz6) this.b).b) {
                jz6Var = (jz6) ((iz6) this.b).d.get();
                iz6Var = (iz6) this.b;
                d1Var = (d1) iz6Var.f;
            }
            if (jz6Var == null || iz6Var != jz6Var.b() || d1Var == null) {
                return;
            }
            jz6Var.e((x07) message.obj);
            ((iz6) this.b).a(jz6Var, d1Var);
            jz6Var.e(null);
        }
    }

    private final void c(Message message) {
        lz6 lz6Var;
        iz6 iz6Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((iz6) this.b).b) {
                lz6Var = (lz6) ((iz6) this.b).d.get();
                iz6Var = (iz6) this.b;
                d1Var = (d1) iz6Var.f;
            }
            if (lz6Var == null || iz6Var != lz6Var.b() || d1Var == null) {
                return;
            }
            lz6Var.d((w07) message.obj);
            ((iz6) this.b).b(lz6Var, d1Var);
            lz6Var.d(null);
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
                    ((pnc) this.b).run();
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
        sx sxVar;
        sx sxVar2 = null;
        sxVar2 = null;
        sxVar2 = null;
        sxVar2 = null;
        sxVar2 = null;
        sxVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((e1) this.b).h = message.arg1;
                    ((e1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                tx txVar = (tx) this.b;
                int i = message.what;
                if (i == 1) {
                    sxVar = (sx) message.obj;
                    try {
                        txVar.a.queueInputBuffer(sxVar.a, 0, sxVar.b, sxVar.d, sxVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = txVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            txVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = txVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                txVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = txVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (sxVar2 == null) {
                            tx.e(sxVar2);
                            return;
                        }
                        return;
                    }
                    sxVar = (sx) message.obj;
                    int i2 = sxVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = sxVar.c;
                    long j = sxVar.d;
                    int i3 = sxVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            txVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (tx.n) {
                                txVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = txVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                sxVar2 = sxVar;
                if (sxVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((ib3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        fb3 fb3Var = (fb3) obj;
                        fb3Var.p();
                        if (Arrays.equals(fb3Var.v, bArr)) {
                            if (message.what == 2 && fb3Var.p == 4) {
                                String str = egc.a;
                                fb3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                jw4 jw4Var = (jw4) this.b;
                iw4 iw4Var = jw4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    iw4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    jw4Var.f.removeMessages(3);
                    jw4Var.j = false;
                    jw4Var.k = true;
                    iw4Var.onLongPress(jw4Var.n);
                    return;
                }
                if (i5 != 3) {
                    llb.f(message, "Unknown message ");
                    return;
                }
                hw4 hw4Var = jw4Var.h;
                if (hw4Var != null) {
                    if (jw4Var.i) {
                        jw4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) hw4Var).f1(jw4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                kw4 kw4Var = (kw4) this.b;
                lw4 lw4Var = kw4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    lw4Var.onShowPress(kw4Var.m);
                    return;
                }
                if (i6 == 2) {
                    kw4Var.e.removeMessages(3);
                    kw4Var.i = false;
                    kw4Var.j = true;
                    lw4Var.onLongPress(kw4Var.m);
                    return;
                }
                if (i6 != 3) {
                    llb.f(message, "Unknown message ");
                    return;
                }
                lw4 lw4Var2 = kw4Var.g;
                if (lw4Var2 != null) {
                    if (kw4Var.h) {
                        kw4Var.i = true;
                        return;
                    } else {
                        lw4Var2.onSingleTapConfirmed(kw4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((nw6) this.b).j;
                rc9 rc9Var = (rc9) sparseArray.get(i8);
                if (rc9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    rc9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        rc9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                vw6 vw6Var = (vw6) this.b;
                d1 d1Var = vw6Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    vw6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (vw6Var.r.isEmpty()) {
                        vw6Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && vw6Var.r.isEmpty()) {
                    vw6Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    vw6Var.f.h(vw6Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    rx6 rx6Var = (rx6) this.b;
                    List list = (List) message.obj;
                    rx6Var.G = SystemClock.uptimeMillis();
                    rx6Var.s.clear();
                    rx6Var.s.addAll(list);
                    rx6Var.w.D();
                    return;
                }
                return;
            case 9:
                cy6 cy6Var = (cy6) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    cy6Var.n();
                    return;
                } else {
                    if (i10 != 2 || cy6Var.N == null) {
                        return;
                    }
                    cy6Var.N = null;
                    cy6Var.o();
                    return;
                }
            case 10:
                hy6 hy6Var = (hy6) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        hy6Var.b = false;
                        hy6Var.f((mx6) hy6Var.h);
                        return;
                    }
                    return;
                }
                hy6Var.c = false;
                yj3 yj3Var = (yj3) hy6Var.f;
                if (yj3Var != null) {
                    ip4 ip4Var = (ip4) hy6Var.n;
                    s15 s15Var = (s15) yj3Var.b;
                    ny6 d = s15Var.d(hy6Var);
                    if (d != null) {
                        s15Var.m(d, ip4Var);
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
                cz6 cz6Var = (cz6) message.obj;
                wz6 wz6Var = (wz6) this.b;
                if (wz6Var.W(cz6Var)) {
                    bz6 bz6Var = cz6Var.e;
                    bz6Var.getClass();
                    bz6Var.e();
                    wz6Var.g0(cz6Var);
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
