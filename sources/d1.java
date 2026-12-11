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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class d1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(nz6 nz6Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = nz6Var;
    }

    private final void a(Message message) {
        pl2 pl2Var;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            ad3 ad3Var = (ad3) this.b;
            jj2 jj2Var = ad3Var.c;
            if (obj == ad3Var.z) {
                if (ad3Var.p == 2 || ad3Var.k()) {
                    ad3Var.z = null;
                    if (obj2 instanceof Exception) {
                        jj2Var.K((Exception) obj2, false);
                        return;
                    }
                    try {
                        ad3Var.b.p(((vx6) obj2).a);
                        jj2Var.c = null;
                        HashSet hashSet = (HashSet) jj2Var.b;
                        bu5 q = bu5.q(hashSet);
                        hashSet.clear();
                        zt5 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            ad3 ad3Var2 = (ad3) listIterator.next();
                            if (ad3Var2.n()) {
                                ad3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        jj2Var.K(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            ad3 ad3Var3 = (ad3) this.b;
            if (obj == ad3Var3.x && ad3Var3.k()) {
                ad3Var3.x = null;
                synchronized (ad3Var3.o) {
                    fj4 fj4Var = ad3Var3.y;
                    fj4Var.getClass();
                    pl2Var = new pl2((byte) 21);
                    ((yt5) fj4Var.b).f();
                    ad3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    ad3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] n = ad3Var3.b.n(ad3Var3.v, ((vx6) obj2).a);
                    if (ad3Var3.w != null && n != null && n.length != 0) {
                        ad3Var3.w = n;
                    }
                    ad3Var3.p = (byte) 4;
                    ad3Var3.i(new lv2(pl2Var, (byte) 19));
                } catch (Exception | NoSuchMethodError e2) {
                    ad3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        k27 k27Var;
        j27 j27Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((j27) this.b).b) {
                k27Var = (k27) ((j27) this.b).d.get();
                j27Var = (j27) this.b;
                d1Var = (d1) j27Var.f;
            }
            if (k27Var == null || j27Var != k27Var.b() || d1Var == null) {
                return;
            }
            k27Var.e((y37) message.obj);
            ((j27) this.b).a(k27Var, d1Var);
            k27Var.e(null);
        }
    }

    private final void c(Message message) {
        m27 m27Var;
        j27 j27Var;
        d1 d1Var;
        if (message.what == 1) {
            synchronized (((j27) this.b).b) {
                m27Var = (m27) ((j27) this.b).d.get();
                j27Var = (j27) this.b;
                d1Var = (d1) j27Var.f;
            }
            if (m27Var == null || j27Var != m27Var.b() || d1Var == null) {
                return;
            }
            m27Var.d((x37) message.obj);
            ((j27) this.b).b(m27Var, d1Var);
            m27Var.d(null);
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
                    ((xrc) this.b).run();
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
        py pyVar;
        py pyVar2 = null;
        pyVar2 = null;
        pyVar2 = null;
        pyVar2 = null;
        pyVar2 = null;
        pyVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((e1) this.b).h = message.arg1;
                    ((e1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                qy qyVar = (qy) this.b;
                int i = message.what;
                if (i == 1) {
                    pyVar = (py) message.obj;
                    try {
                        qyVar.a.queueInputBuffer(pyVar.a, 0, pyVar.b, pyVar.d, pyVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = qyVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            qyVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = qyVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                qyVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = qyVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (pyVar2 == null) {
                            qy.e(pyVar2);
                            return;
                        }
                        return;
                    }
                    pyVar = (py) message.obj;
                    int i2 = pyVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = pyVar.c;
                    long j = pyVar.d;
                    int i3 = pyVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            qyVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (qy.n) {
                                qyVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = qyVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                pyVar2 = pyVar;
                if (pyVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((ed3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        ad3 ad3Var = (ad3) obj;
                        ad3Var.p();
                        if (Arrays.equals(ad3Var.v, bArr)) {
                            if (message.what == 2 && ad3Var.p == 4) {
                                String str = nkc.a;
                                ad3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                ry4 ry4Var = (ry4) this.b;
                qy4 qy4Var = ry4Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    qy4Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    ry4Var.f.removeMessages(3);
                    ry4Var.j = false;
                    ry4Var.k = true;
                    qy4Var.onLongPress(ry4Var.n);
                    return;
                }
                if (i5 != 3) {
                    odc.e(message, "Unknown message ");
                    return;
                }
                py4 py4Var = ry4Var.h;
                if (py4Var != null) {
                    if (ry4Var.i) {
                        ry4Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) py4Var).f1(ry4Var.n);
                        return;
                    }
                }
                return;
            case 5:
                sy4 sy4Var = (sy4) this.b;
                ty4 ty4Var = sy4Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    ty4Var.onShowPress(sy4Var.m);
                    return;
                }
                if (i6 == 2) {
                    sy4Var.e.removeMessages(3);
                    sy4Var.i = false;
                    sy4Var.j = true;
                    ty4Var.onLongPress(sy4Var.m);
                    return;
                }
                if (i6 != 3) {
                    odc.e(message, "Unknown message ");
                    return;
                }
                ty4 ty4Var2 = sy4Var.g;
                if (ty4Var2 != null) {
                    if (sy4Var.h) {
                        sy4Var.i = true;
                        return;
                    } else {
                        ty4Var2.onSingleTapConfirmed(sy4Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((nz6) this.b).j;
                wg9 wg9Var = (wg9) sparseArray.get(i8);
                if (wg9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    wg9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        wg9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                vz6 vz6Var = (vz6) this.b;
                d1 d1Var = vz6Var.N;
                int i9 = message.what;
                if (i9 == 1) {
                    vz6Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (vz6Var.r.isEmpty()) {
                        vz6Var.i(2);
                        d1Var.removeMessages(2);
                        d1Var.removeMessages(3);
                        d1Var.sendMessageDelayed(d1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && vz6Var.r.isEmpty()) {
                    vz6Var.i(3);
                    d1Var.removeMessages(2);
                    d1Var.removeMessages(3);
                    d1Var.removeMessages(1);
                    vz6Var.f.h(vz6Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    s07 s07Var = (s07) this.b;
                    List list = (List) message.obj;
                    s07Var.G = SystemClock.uptimeMillis();
                    s07Var.s.clear();
                    s07Var.s.addAll(list);
                    s07Var.w.D();
                    return;
                }
                return;
            case 9:
                d17 d17Var = (d17) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    d17Var.n();
                    return;
                } else {
                    if (i10 != 2 || d17Var.N == null) {
                        return;
                    }
                    d17Var.N = null;
                    d17Var.o();
                    return;
                }
            case 10:
                i17 i17Var = (i17) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        i17Var.b = false;
                        i17Var.f((n07) i17Var.h);
                        return;
                    }
                    return;
                }
                i17Var.c = false;
                dd3 dd3Var = (dd3) i17Var.f;
                if (dd3Var != null) {
                    nr4 nr4Var = (nr4) i17Var.n;
                    e55 e55Var = (e55) dd3Var.b;
                    o17 d = e55Var.d(i17Var);
                    if (d != null) {
                        e55Var.m(d, nr4Var);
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
                d27 d27Var = (d27) message.obj;
                x27 x27Var = (x27) this.b;
                if (x27Var.X(d27Var)) {
                    c27 c27Var = d27Var.e;
                    c27Var.getClass();
                    c27Var.e();
                    x27Var.i0(d27Var);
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
