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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class c1 extends Handler {
    public final /* synthetic */ byte a;
    public final Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(r77 r77Var) {
        super(Looper.getMainLooper());
        this.a = (byte) 6;
        this.b = r77Var;
    }

    private final void a(Message message) {
        o7g o7gVar;
        Pair pair = (Pair) message.obj;
        Object obj = pair.first;
        Object obj2 = pair.second;
        int i = message.what;
        if (i == 1) {
            hg3 hg3Var = (hg3) this.b;
            ab7 ab7Var = hg3Var.c;
            if (obj == hg3Var.z) {
                if (hg3Var.p == 2 || hg3Var.k()) {
                    hg3Var.z = null;
                    if (obj2 instanceof Exception) {
                        ab7Var.I((Exception) obj2, false);
                        return;
                    }
                    try {
                        hg3Var.b.t(((b67) obj2).a);
                        ab7Var.c = null;
                        HashSet hashSet = (HashSet) ab7Var.b;
                        b16 q = b16.q(hashSet);
                        hashSet.clear();
                        bw4 listIterator = q.listIterator(0);
                        while (listIterator.hasNext()) {
                            hg3 hg3Var2 = (hg3) listIterator.next();
                            if (hg3Var2.n()) {
                                hg3Var2.j(true);
                            }
                        }
                        return;
                    } catch (Exception e) {
                        ab7Var.I(e, true);
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i == 2) {
            hg3 hg3Var3 = (hg3) this.b;
            if (obj == hg3Var3.x && hg3Var3.k()) {
                hg3Var3.x = null;
                synchronized (hg3Var3.o) {
                    up4 up4Var = hg3Var3.y;
                    up4Var.getClass();
                    o7gVar = new o7g((byte) 21);
                    ((z06) up4Var.b).g();
                    hg3Var3.y = null;
                }
                if ((obj2 instanceof Exception) || (obj2 instanceof NoSuchMethodError)) {
                    hg3Var3.m((Throwable) obj2, false);
                    return;
                }
                try {
                    byte[] r = hg3Var3.b.r(hg3Var3.v, ((b67) obj2).a);
                    if (hg3Var3.w != null && r != null && r.length != 0) {
                        hg3Var3.w = r;
                    }
                    hg3Var3.p = (byte) 4;
                    hg3Var3.i(new wq2(o7gVar, (byte) 20));
                } catch (Exception | NoSuchMethodError e2) {
                    hg3Var3.m(e2, true);
                }
            }
        }
    }

    private final void b(Message message) {
        oa7 oa7Var;
        na7 na7Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((na7) this.b).b) {
                oa7Var = (oa7) ((na7) this.b).d.get();
                na7Var = (na7) this.b;
                c1Var = (c1) na7Var.f;
            }
            if (oa7Var == null || na7Var != oa7Var.b() || c1Var == null) {
                return;
            }
            oa7Var.e((cc7) message.obj);
            ((na7) this.b).a(oa7Var, c1Var);
            oa7Var.e(null);
        }
    }

    private final void c(Message message) {
        qa7 qa7Var;
        na7 na7Var;
        c1 c1Var;
        if (message.what == 1) {
            synchronized (((na7) this.b).b) {
                qa7Var = (qa7) ((na7) this.b).d.get();
                na7Var = (na7) this.b;
                c1Var = (c1) na7Var.f;
            }
            if (qa7Var == null || na7Var != qa7Var.b() || c1Var == null) {
                return;
            }
            qa7Var.d((bc7) message.obj);
            ((na7) this.b).b(qa7Var, c1Var);
            qa7Var.d(null);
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
                    ((t6d) this.b).run();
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
        vz vzVar;
        vz vzVar2 = null;
        vzVar2 = null;
        vzVar2 = null;
        vzVar2 = null;
        vzVar2 = null;
        vzVar2 = null;
        switch (this.a) {
            case 0:
                if (message.what == 1) {
                    ((d1) this.b).h = message.arg1;
                    ((d1) this.b).i = false;
                    return;
                }
                return;
            case 1:
                wz wzVar = (wz) this.b;
                int i = message.what;
                if (i == 1) {
                    vzVar = (vz) message.obj;
                    try {
                        wzVar.a.queueInputBuffer(vzVar.a, 0, vzVar.b, vzVar.d, vzVar.e);
                    } catch (RuntimeException e) {
                        AtomicReference atomicReference = wzVar.d;
                        while (!atomicReference.compareAndSet(null, e) && atomicReference.get() == null) {
                        }
                    }
                } else {
                    if (i != 2) {
                        if (i == 3) {
                            wzVar.e.e();
                        } else if (i != 4) {
                            AtomicReference atomicReference2 = wzVar.d;
                            IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(i));
                            while (!atomicReference2.compareAndSet(null, illegalStateException) && atomicReference2.get() == null) {
                            }
                        } else {
                            try {
                                wzVar.a.setParameters((Bundle) message.obj);
                            } catch (RuntimeException e2) {
                                AtomicReference atomicReference3 = wzVar.d;
                                while (!atomicReference3.compareAndSet(null, e2) && atomicReference3.get() == null) {
                                }
                            }
                        }
                        if (vzVar2 == null) {
                            wz.b(vzVar2);
                            return;
                        }
                        return;
                    }
                    vzVar = (vz) message.obj;
                    int i2 = vzVar.a;
                    MediaCodec.CryptoInfo cryptoInfo = vzVar.c;
                    long j = vzVar.d;
                    int i3 = vzVar.e;
                    try {
                        if (Build.VERSION.SDK_INT >= 31) {
                            wzVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                        } else {
                            synchronized (wz.n) {
                                wzVar.a.queueSecureInputBuffer(i2, 0, cryptoInfo, j, i3);
                            }
                        }
                    } catch (RuntimeException e3) {
                        AtomicReference atomicReference4 = wzVar.d;
                        while (!atomicReference4.compareAndSet(null, e3) && atomicReference4.get() == null) {
                        }
                    }
                }
                vzVar2 = vzVar;
                if (vzVar2 == null) {
                }
            case 2:
                a(message);
                return;
            case 3:
                byte[] bArr = (byte[]) message.obj;
                if (bArr != null) {
                    ArrayList arrayList = ((lg3) this.b).x;
                    int size = arrayList.size();
                    int i4 = 0;
                    while (i4 < size) {
                        Object obj = arrayList.get(i4);
                        i4++;
                        hg3 hg3Var = (hg3) obj;
                        hg3Var.p();
                        if (Arrays.equals(hg3Var.v, bArr)) {
                            if (message.what == 2 && hg3Var.p == 4) {
                                String str = ayc.a;
                                hg3Var.j(false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 4:
                p45 p45Var = (p45) this.b;
                o45 o45Var = p45Var.g;
                int i5 = message.what;
                if (i5 == 1) {
                    o45Var.getClass();
                    return;
                }
                if (i5 == 2) {
                    p45Var.f.removeMessages(3);
                    p45Var.j = false;
                    p45Var.k = true;
                    o45Var.onLongPress(p45Var.n);
                    return;
                }
                if (i5 != 3) {
                    w5c.g(message, "Unknown message ");
                    return;
                }
                n45 n45Var = p45Var.h;
                if (n45Var != null) {
                    if (p45Var.i) {
                        p45Var.j = true;
                        return;
                    } else {
                        ((PhotoViewer) n45Var).g1(p45Var.n);
                        return;
                    }
                }
                return;
            case 5:
                q45 q45Var = (q45) this.b;
                r45 r45Var = q45Var.f;
                int i6 = message.what;
                if (i6 == 1) {
                    r45Var.onShowPress(q45Var.m);
                    return;
                }
                if (i6 == 2) {
                    q45Var.e.removeMessages(3);
                    q45Var.i = false;
                    q45Var.j = true;
                    r45Var.onLongPress(q45Var.m);
                    return;
                }
                if (i6 != 3) {
                    w5c.g(message, "Unknown message ");
                    return;
                }
                r45 r45Var2 = q45Var.g;
                if (r45Var2 != null) {
                    if (q45Var.h) {
                        q45Var.i = true;
                        return;
                    } else {
                        r45Var2.onSingleTapConfirmed(q45Var.m);
                        return;
                    }
                }
                return;
            case 6:
                int i7 = message.what;
                int i8 = message.arg1;
                Object obj2 = message.obj;
                Bundle peekData = message.peekData();
                SparseArray sparseArray = ((r77) this.b).j;
                sq9 sq9Var = (sq9) sparseArray.get(i8);
                if (sq9Var == null) {
                    Log.w("MR2Provider", "Pending callback not found for control request.");
                    return;
                }
                sparseArray.remove(i8);
                if (i7 == 3) {
                    sq9Var.b((Bundle) obj2);
                    return;
                } else {
                    if (i7 == 4) {
                        sq9.a(peekData != null ? peekData.getString("error") : null, (Bundle) obj2);
                        return;
                    }
                    return;
                }
            case 7:
                z77 z77Var = (z77) this.b;
                c1 c1Var = z77Var.Q;
                int i9 = message.what;
                if (i9 == 1) {
                    z77Var.e((List) message.obj);
                    return;
                }
                if (i9 == 2) {
                    if (z77Var.r.isEmpty()) {
                        z77Var.i(2);
                        c1Var.removeMessages(2);
                        c1Var.removeMessages(3);
                        c1Var.sendMessageDelayed(c1Var.obtainMessage(3), 15000L);
                        return;
                    }
                    return;
                }
                if (i9 == 3 && z77Var.r.isEmpty()) {
                    z77Var.i(3);
                    c1Var.removeMessages(2);
                    c1Var.removeMessages(3);
                    c1Var.removeMessages(1);
                    z77Var.f.h(z77Var.h);
                    return;
                }
                return;
            case 8:
                if (message.what == 1) {
                    v87 v87Var = (v87) this.b;
                    List list = (List) message.obj;
                    v87Var.J = SystemClock.uptimeMillis();
                    v87Var.s.clear();
                    v87Var.s.addAll(list);
                    v87Var.w.D();
                    return;
                }
                return;
            case 9:
                g97 g97Var = (g97) this.b;
                int i10 = message.what;
                if (i10 == 1) {
                    g97Var.n();
                    return;
                } else {
                    if (i10 != 2 || g97Var.Q == null) {
                        return;
                    }
                    g97Var.Q = null;
                    g97Var.o();
                    return;
                }
            case 10:
                l97 l97Var = (l97) this.b;
                int i11 = message.what;
                if (i11 != 1) {
                    if (i11 == 2) {
                        l97Var.b = false;
                        l97Var.f((q87) l97Var.h);
                        return;
                    }
                    return;
                }
                l97Var.c = false;
                lo4 lo4Var = (lo4) l97Var.f;
                if (lo4Var != null) {
                    dx4 dx4Var = (dx4) l97Var.n;
                    vb5 vb5Var = (vb5) lo4Var.b;
                    s97 d = vb5Var.d(l97Var);
                    if (d != null) {
                        vb5Var.m(d, dx4Var);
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
                ha7 ha7Var = (ha7) message.obj;
                bb7 bb7Var = (bb7) this.b;
                if (bb7Var.c0(ha7Var)) {
                    ga7 ga7Var = ha7Var.e;
                    ga7Var.getClass();
                    ga7Var.e();
                    bb7Var.n0(ha7Var);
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
